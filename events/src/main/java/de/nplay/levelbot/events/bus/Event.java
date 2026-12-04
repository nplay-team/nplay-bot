package de.nplay.levelbot.events.bus;

import de.nplay.levelbot.events.discord.DiscordEvent;

import static de.nplay.levelbot.events.bus.EventBus.EVENT_BUS;

public sealed interface Event permits DiscordEvent {

    default void publish(Event event) {
        EVENT_BUS.get().publish(event);
    }
}
