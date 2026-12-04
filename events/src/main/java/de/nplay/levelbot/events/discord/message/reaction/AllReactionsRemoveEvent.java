package de.nplay.levelbot.events.discord.message.reaction;

import net.dv8tion.jda.api.events.message.react.MessageReactionRemoveAllEvent;

/// All reactions of all emoji types were removed by a moderator.
public final class AllReactionsRemoveEvent extends ReactionEvent<MessageReactionRemoveAllEvent> {

    public AllReactionsRemoveEvent(MessageReactionRemoveAllEvent event) {
        super(event);
    }
}
