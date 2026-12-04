package de.nplay.levelbot.events.discord;

import de.nplay.levelbot.events.bus.Event;
import de.nplay.levelbot.events.discord.message.MessageEvent;
import de.nplay.levelbot.events.discord.voice.VoiceEvent;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.events.GenericEvent;

public sealed interface DiscordEvent<T extends GenericEvent>
        extends Event
        permits MessageEvent, VoiceEvent {

    T event();

    default JDA jda() {
        return event().getJDA();
    }
}
