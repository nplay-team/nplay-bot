package de.nplay.levelbot.events.discord.message;

import de.nplay.levelbot.events.discord.DiscordEvent;
import de.nplay.levelbot.events.discord.GuildEvent;
import de.nplay.levelbot.events.discord.message.reaction.AllReactionsRemoveEvent;
import de.nplay.levelbot.events.discord.message.reaction.ReactionAddEvent;
import de.nplay.levelbot.events.discord.message.reaction.ReactionTypeRemoveEvent;
import de.nplay.levelbot.events.discord.message.reaction.SingleReactionRemoveEvent;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.entities.User;
import net.dv8tion.jda.api.entities.channel.ChannelType;
import net.dv8tion.jda.api.entities.channel.unions.GuildMessageChannelUnion;
import net.dv8tion.jda.api.events.message.GenericMessageEvent;
import net.dv8tion.jda.api.events.message.MessageDeleteEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.events.message.react.MessageReactionAddEvent;
import net.dv8tion.jda.api.events.message.react.MessageReactionRemoveAllEvent;
import net.dv8tion.jda.api.events.message.react.MessageReactionRemoveEmojiEvent;
import net.dv8tion.jda.api.events.message.react.MessageReactionRemoveEvent;

public sealed interface MessageEvent<T extends GenericMessageEvent>
        extends DiscordEvent<T>, GuildEvent
        permits MessageDeletedEvent, RichMessageEvent {

    @SuppressWarnings("unchecked")
    static <T extends GenericMessageEvent> MessageEvent<T> build(T genericEvent) {
        return (MessageEvent<T>) switch (genericEvent) {
            case MessageReceivedEvent event -> new MessageReceiveEvent(event);
            case MessageDeleteEvent event -> new MessageDeletedEvent(event);
            case MessageReactionAddEvent event -> new ReactionAddEvent(event);
            case MessageReactionRemoveEvent event -> new SingleReactionRemoveEvent(event);
            case MessageReactionRemoveEmojiEvent event -> new ReactionTypeRemoveEvent(event);
            case MessageReactionRemoveAllEvent event -> new AllReactionsRemoveEvent(event);
            default -> throw new IllegalStateException("Unexpected value: " + genericEvent);
        };
    }

    @Override
    default Guild guild() {
        return event().getGuild();
    }

    default ChannelType channelType() {
        return event().getChannelType();
    }

    default GuildMessageChannelUnion channel() {
        return event().getGuildChannel();
    }
}
