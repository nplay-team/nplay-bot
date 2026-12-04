package de.nplay.levelbot.events.discord.voice;

import de.nplay.levelbot.events.internal.Checks;
import net.dv8tion.jda.api.entities.channel.unions.AudioChannelUnion;
import net.dv8tion.jda.api.events.guild.voice.GuildVoiceUpdateEvent;

import java.util.Objects;

public record VoiceLeaveEvent(GuildVoiceUpdateEvent event) implements VoiceEvent {

    public VoiceLeaveEvent {
        Checks.notNull(event.getChannelLeft(), "Left channel");
        Checks.check(event.getChannelJoined() == null, "Channel joined must be null");
    }

    public AudioChannelUnion channelLeft() {
        return Objects.requireNonNull(event().getChannelLeft());
    }
}
