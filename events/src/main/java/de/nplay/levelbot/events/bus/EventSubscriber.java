package de.nplay.levelbot.events.bus;

import de.nplay.levelbot.events.Event;
import de.nplay.levelbot.events.Handler;

public sealed interface EventSubscriber permits EventBus {
    <E extends Event> void subscribe(Class<E> type, Handler<? super E> handler);
}
