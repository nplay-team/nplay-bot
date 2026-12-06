package de.nplay.levelbot.events;

import de.nplay.levelbot.events.bus.EventContext;

@FunctionalInterface
public interface Handler<T extends Event> {

    void accept(T event, EventContext ctx);

}
