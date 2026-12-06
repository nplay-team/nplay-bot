package de.nplay.levelbot.events.bus;

import de.nplay.levelbot.events.Event;

@FunctionalInterface
public interface EventContext {

    void publish(Event followUp);

}
