package de.nplay.levelbot.events.discord.voice;

import de.nplay.levelbot.events.internal.Checks;
import net.dv8tion.jda.api.entities.channel.unions.AudioChannelUnion;
import net.dv8tion.jda.api.events.guild.voice.GuildVoiceUpdateEvent;

import java.util.Objects;

public record VoiceJoinEvent(GuildVoiceUpdateEvent event) implements VoiceEvent {

    public VoiceJoinEvent {
        Checks.notNull(event.getChannelJoined(), "Joined channel");
        Checks.check(event.getChannelLeft() == null, "Channel left must be null");
    }

    public AudioChannelUnion channelJoined() {
        return Objects.requireNonNull(event().getChannelJoined());
    }
}
