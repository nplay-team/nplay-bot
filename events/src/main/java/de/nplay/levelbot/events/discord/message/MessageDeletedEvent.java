package de.nplay.levelbot.events.discord.message;

import de.nplay.levelbot.events.internal.Checks;
import net.dv8tion.jda.api.events.message.MessageDeleteEvent;

public record MessageDeletedEvent(MessageDeleteEvent event) implements MessageEvent<MessageDeleteEvent> {

    public MessageDeletedEvent {
        Checks.isGuild(event);
    }
}
