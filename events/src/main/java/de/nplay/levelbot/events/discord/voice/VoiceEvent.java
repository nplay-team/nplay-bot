package de.nplay.levelbot.events.discord.voice;

import de.nplay.levelbot.events.discord.DiscordEvent;
import de.nplay.levelbot.events.discord.GuildEvent;
import net.dv8tion.jda.api.entities.Guild;
import net.dv8tion.jda.api.entities.Member;
import net.dv8tion.jda.api.events.guild.voice.GuildVoiceUpdateEvent;

public sealed interface VoiceEvent
        extends DiscordEvent<GuildVoiceUpdateEvent>, GuildEvent
        permits VoiceJoinEvent, VoiceLeaveEvent, VoiceMoveEvent {

    static VoiceEvent build(GuildVoiceUpdateEvent event) {
        var joinedChannel = event.getChannelJoined();
        var leftChannel = event.getChannelLeft();

        if (joinedChannel != null && leftChannel != null) {
            return new VoiceMoveEvent(event);
        }
        if (joinedChannel != null) {
            return new VoiceJoinEvent(event);
        }
        if (leftChannel != null) {
            return new VoiceLeaveEvent(event);
        }

        throw new IllegalStateException("Both joined and left channel are null!");
    }

    @Override
    default Guild guild() {
        return event().getGuild();
    }

    default Member member() {
        return event().getMember();
    }
}
