package de.nplay.levelbot.events.discord.message.reaction;

import de.nplay.levelbot.events.discord.message.RichMessageEvent;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.events.message.GenericMessageEvent;

@SuppressWarnings("preview")
public abstract sealed class ReactionEvent<T extends GenericMessageEvent>
        implements RichMessageEvent<T>
        permits ReactionAddEvent, SingleReactionRemoveEvent, ReactionTypeRemoveEvent, AllReactionsRemoveEvent {

    private final StableValue<Message> message;
    private final T event;

    public ReactionEvent(T event) {

        this.event = event;
        message = StableValue.of();
    }

    @Override
    public Message message() {
        return message.orElse(channel().retrieveMessageById(event.getMessageId()).complete());
    }

    @Override
    public T event() {
        return event;
    }
}
