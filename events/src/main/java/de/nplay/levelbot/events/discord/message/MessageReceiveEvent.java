package de.nplay.levelbot.events.discord.message;

import de.nplay.levelbot.events.internal.Checks;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

public record MessageReceiveEvent(MessageReceivedEvent event) implements RichMessageEvent<MessageReceivedEvent> {

    public MessageReceiveEvent {
        Checks.isGuild(event);
    }

    @Override
    public Message message() {
        return event().getMessage();
    }
}
