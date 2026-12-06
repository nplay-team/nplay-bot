package de.nplay.levelbot.events.discord.message.reaction;

import net.dv8tion.jda.api.entities.MessageReaction;
import net.dv8tion.jda.api.events.message.react.MessageReactionRemoveEmojiEvent;

/// All reactions of an emoji type were removed by a moderator.
public final class ReactionTypeRemoveEvent
        extends ReactionEvent<MessageReactionRemoveEmojiEvent>
        implements RichReactionEvent {

    public ReactionTypeRemoveEvent(MessageReactionRemoveEmojiEvent event) {
        super(event);
    }

    @Override
    public MessageReaction reaction() {
        return event().getReaction();
    }
}
