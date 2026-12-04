package de.nplay.levelbot.events.bus;

import de.nplay.levelbot.events.Event;

public sealed interface EventPublisher permits EventBus {
    void publish(Event event);
}
