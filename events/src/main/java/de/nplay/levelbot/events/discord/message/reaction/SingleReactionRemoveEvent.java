package de.nplay.levelbot.events.discord.message.reaction;

import net.dv8tion.jda.api.entities.MessageReaction;
import net.dv8tion.jda.api.events.message.react.MessageReactionRemoveEvent;

/// A single reaction was removed by the member that initially added the reaction
public final class SingleReactionRemoveEvent
        extends ReactionEvent<MessageReactionRemoveEvent>
        implements RichReactionEvent {

    public SingleReactionRemoveEvent(MessageReactionRemoveEvent event) {
        super(event);
    }

    @Override
    public MessageReaction reaction() {
        return event().getReaction();
    }
}
