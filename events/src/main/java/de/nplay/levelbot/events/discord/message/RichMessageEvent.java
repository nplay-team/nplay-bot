package de.nplay.levelbot.events.discord.message;

import de.nplay.levelbot.events.discord.message.reaction.ReactionEvent;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.Message;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.events.message.GenericMessageEvent;

import java.util.Objects;

public sealed interface RichMessageEvent<T extends GenericMessageEvent> extends MessageEvent<T> permits MessageReceiveEvent, ReactionEvent {

    Message message();

    default Member member() {
        return Objects.requireNonNull(message().getMember());
    }

    default User author() {
        return message().getAuthor();
    }
}
