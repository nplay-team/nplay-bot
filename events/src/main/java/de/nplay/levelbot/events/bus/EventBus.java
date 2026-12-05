package de.nplay.levelbot.events.bus;

import de.nplay.levelbot.events.Event;
import de.nplay.levelbot.events.Handler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.*;

public final class EventBus implements EventSubscriber, EventPublisher {

    private static final Logger log = LoggerFactory.getLogger(EventBus.class);
    private static final int MAX_DEPTH = 10;
    private final Map<Class<? extends Event>, Set<Handler<Event>>> handlers;
    private final BlockingQueue<Event> eventQueue;
    private final Thread eventThread;
    private boolean alive;

    public EventBus() {
        handlers = new ConcurrentHashMap<>();
        eventQueue = new LinkedBlockingQueue<>();
        eventThread = Thread.ofVirtual()
                .name("EventThread")
                .uncaughtExceptionHandler((_, e) -> log.error("Exception in event thread:", e))
                .unstarted(this::checkForEvents);
    }

    public void start() {
        alive = true;
        eventThread.start();
    }

    /// Initiates shutdown of the event bus and waits until all remaining events of the event queue are processed or the
    /// timeout duration has passed. The [#publish(Event)] method will reject new events.
    ///
    /// @param duration the mill
    public void shutdown(long duration, TimeUnit unit) throws InterruptedException {
        eventThread.interrupt();
        eventThread.join(unit.toMillis(duration));
    }

    /// Immediately shutdowns the event bus. Will disregard any events in the event queue and [#publish(Event)] will
    /// reject new events.
    public void shutdownNow() {
        alive = false;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends Event> void subscribe(Class<T> type, Handler<? super T> handler) {
        handlers.computeIfAbsent(type, _ -> ConcurrentHashMap.newKeySet())
                .add((Handler<Event>) handler);
    }

    @Override
    public void publish(Event event) {
        if (eventThread.isInterrupted() || !alive) {
            throw new IllegalStateException("Event bus is shutting down, rejecting new events!");
        }
        eventQueue.offer(event);
    }

    private void checkForEvents() {
        try {
            while (alive) {
                if (eventThread.isInterrupted() && eventQueue.isEmpty()) {
                    break;
                }
                var event = eventQueue.take();
                dispatch(event, 0);
            }
        } catch (InterruptedException e) {
            log.error("Interrupted while waiting for events!", e);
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
}
