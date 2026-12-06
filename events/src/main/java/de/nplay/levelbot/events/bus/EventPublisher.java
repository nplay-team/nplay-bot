package de.nplay.levelbot.events.bus;

import de.nplay.levelbot.events.Event;

import java.util.concurrent.TimeUnit;

public sealed interface EventPublisher permits EventBus {

    /// Publishes an [Event] to the event queue.
    ///
    /// @param event the event to publish
    /// @throws IllegalStateException if [EventBus#shutdown(long, TimeUnit)()] or [EventBus#shutdownNow()] has been called
    void publish(Event event);

}
