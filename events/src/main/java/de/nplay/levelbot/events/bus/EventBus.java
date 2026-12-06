package de.nplay.levelbot.events.bus;

import de.nplay.levelbot.events.Event;
import de.nplay.levelbot.events.Handler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public final class EventBus implements EventSubscriber, EventPublisher {

    private static final Logger log = LoggerFactory.getLogger(EventBus.class);
    private static final int MAX_DEPTH = 10;
    private final Map<Class<? extends Event>, Set<Handler<Event>>> handlers;
    private final BlockingQueue<Event> eventQueue;
    private final Thread eventThread;
    // we use this a private monitor object so other threads cannot lock the event bus instance
    private final Object lock;
    private volatile State state;

    public EventBus() {
        handlers = new ConcurrentHashMap<>();
        eventQueue = new LinkedBlockingQueue<>();
        lock = new Object();
        eventThread = Thread.ofVirtual()
                .name("EventThread")
                .uncaughtExceptionHandler((_, e) -> log.error("Exception in event thread:", e))
                .unstarted(this::checkForEvents);
        state = State.UNSTARTED;
    }

    public void start() {
        synchronized (lock) {
            if (state != State.UNSTARTED) {
                throw new IllegalStateException("Event bus cannot be started in state: %s!".formatted(state));
            }
            state = State.RUNNING;
            eventThread.start();
        }
    }

    /// Initiates shutdown of the event bus and waits until all remaining events of the event queue are processed or the
    /// timeout duration has passed. The [#publish(Event)] method will reject new events.
    ///
    /// @param duration the mill
    /// @return `true` if the event bus terminated within the timeout, false if the timeout expired but events might
    /// still be processed
    /// @throws InterruptedException if interrupted while waiting
    public boolean shutdown(long duration, TimeUnit unit) throws InterruptedException {
        synchronized (lock) {
            if (state != State.RUNNING) {
                throw new IllegalStateException("Event bus cannot be shutdown in state: %s!".formatted(state));
            }
            state = State.SHUTTING_DOWN;
        }
        eventThread.interrupt();
        unit.timedJoin(eventThread, duration);
        return !eventThread.isAlive();
    }

    /// Immediately shutdowns the event bus. Will disregard any events in the event queue and [#publish(Event)] will
    /// reject new events.
    public void shutdownNow() {
        synchronized (lock) {
            if (state != State.RUNNING && state != State.SHUTTING_DOWN) {
                throw new IllegalStateException("Event bus cannot be shutdown in state: %s!".formatted(state));
            }
            state = State.TERMINATED;
        }
        eventQueue.clear();
        eventThread.interrupt();
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends Event> void subscribe(Class<T> type, Handler<? super T> handler) {
        handlers.computeIfAbsent(type, _ -> ConcurrentHashMap.newKeySet())
                .add((Handler<Event>) handler);
    }

    @Override
    public void publish(Event event) {
        synchronized (lock) {
            if (state != State.RUNNING) {
                throw new IllegalStateException("Rejecting events in state: %s!".formatted(state));
            }
            eventQueue.offer(event);
        }
    }

    private void checkForEvents() {
        try {
            while (state == State.RUNNING || !eventQueue.isEmpty()) {
                try {
                    Event event = eventQueue.take();
                    // before we disptach, make sure that the event bus wasn't terminated inbetween
                    if (state == State.TERMINATED) {
                        break;
                    }
                    dispatch(event, 0);
                } catch (InterruptedException _) {
                    if (state == State.TERMINATED) {
                        break;
                    }
                }
            }
        } finally {
            synchronized (lock) {
                state = State.TERMINATED;
            }
        }

    }

    private void dispatch(Event event, int depth) {
        if (depth > MAX_DEPTH) {
            throw new RuntimeException("Max event depth exceeded!");
        }
        EventContext context = followUp -> dispatch(followUp, depth + 1);
        for (var handler : handlers.getOrDefault(event.getClass(), Set.of())) {
            try {
                handler.accept(event, context);
            } catch (Exception e) {
                log.error("Event handler for '{}' failed with exception:", event.getClass().getName(), e);
            }
        }
    }

    private enum State {
        UNSTARTED,
        RUNNING,
        SHUTTING_DOWN,
        TERMINATED
    }
}
