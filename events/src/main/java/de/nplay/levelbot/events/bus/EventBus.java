package de.nplay.levelbot.events.bus;

import de.nplay.levelbot.events.Event;
import de.nplay.levelbot.events.Handler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class EventBus implements EventSubscriber, EventPublisher {
    private static final int MAX_DEPTH = 10;
    private static final Logger log = LoggerFactory.getLogger(EventBus.class);

    Map<Class<? extends Event>, Set<Handler<Event>>> handlers = new ConcurrentHashMap<>();

    @Override
    @SuppressWarnings("unchecked")
    public <E extends Event> void subscribe(Class<E> type, Handler<? super E> handler) {
        handlers.computeIfAbsent(type, _ -> ConcurrentHashMap.newKeySet())
                .add((Handler<Event>) handler);
    }

    @Override
    public void publish(Event event) {
        dispatch(event, 0);
    }

    private void dispatch(Event event, int depth) {
        if (depth > MAX_DEPTH) {
            log.warn("Max event depth exceeded, dropping {}", event);
            return;
        }
        EventContext ctx = followUp -> dispatch(followUp, depth + 1);
        for (var handler : handlers.getOrDefault(event.getClass(), Set.of())) {
            try {
                handler.accept(event, ctx);
            } catch (Exception ex) {
                log.error("Handler failed on {}", event, ex);
            }
        }
    }
}
