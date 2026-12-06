package de.nplay.levelbot.events.discord.message.reaction;

import net.dv8tion.jda.api.entities.MessageReaction;
import net.dv8tion.jda.api.entities.emoji.EmojiUnion;

public sealed interface RichReactionEvent permits ReactionAddEvent, SingleReactionRemoveEvent, ReactionTypeRemoveEvent {

    MessageReaction reaction();

    default EmojiUnion emoji() {
        return reaction().getEmoji();
    }
}
