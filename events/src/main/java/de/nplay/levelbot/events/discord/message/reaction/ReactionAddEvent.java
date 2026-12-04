package de.nplay.levelbot.events.discord.message.reaction;

import net.dv8tion.jda.api.entities.MessageReaction;
import net.dv8tion.jda.api.events.message.react.MessageReactionAddEvent;

/// A single emoji reaction was added to a guild message by a member
public final class ReactionAddEvent extends ReactionEvent<MessageReactionAddEvent> implements RichReactionEvent {

    public ReactionAddEvent(MessageReactionAddEvent event) {
        super(event);
    }

    @Override
    public MessageReaction reaction() {
        return event().getReaction();
    }
}
