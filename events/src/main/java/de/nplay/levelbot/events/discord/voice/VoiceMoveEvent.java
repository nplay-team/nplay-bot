package de.nplay.levelbot.events.discord.voice;

import de.nplay.levelbot.events.internal.Checks;
import net.dv8tion.jda.api.entities.channel.unions.AudioChannelUnion;
import net.dv8tion.jda.api.events.guild.voice.GuildVoiceUpdateEvent;

import java.util.Objects;

public record VoiceMoveEvent(GuildVoiceUpdateEvent event) implements VoiceEvent {

    public VoiceMoveEvent {
        Checks.notNull(event.getChannelJoined(), "Joined channel");
        Checks.notNull(event.getChannelLeft(), "Left channel");
    }

    public AudioChannelUnion channelJoined() {
        return Objects.requireNonNull(event().getChannelJoined());
    }

    public AudioChannelUnion channelLeft() {
        return Objects.requireNonNull(event().getChannelLeft());
    }
}
