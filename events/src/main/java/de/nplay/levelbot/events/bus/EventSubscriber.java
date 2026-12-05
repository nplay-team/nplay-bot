package de.nplay.levelbot.events.bus;

import de.nplay.levelbot.events.Event;
import de.nplay.levelbot.events.Handler;

public sealed interface EventSubscriber permits EventBus {

    <T extends Event> void subscribe(Class<T> type, Handler<? super T> handler);

}
