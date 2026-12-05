package de.nplay.levelbot.events.discord.internal;

import de.nplay.levelbot.events.bus.EventPublisher;
import de.nplay.levelbot.events.discord.DiscordEvent;
import de.nplay.levelbot.events.discord.message.MessageEvent;
import de.nplay.levelbot.events.discord.voice.VoiceEvent;
import net.dv8tion.jda.api.events.GenericEvent;
import net.dv8tion.jda.api.events.guild.voice.GuildVoiceUpdateEvent;
import net.dv8tion.jda.api.events.message.GenericMessageEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

/// Listens to JDA events and wraps them in the internal bot events.
public class JDAEventListener extends ListenerAdapter {

    private final EventPublisher publisher;

    public JDAEventListener(EventPublisher publisher) {
        this.publisher = publisher;
    }

    @Override
    public void onGenericMessage(GenericMessageEvent event) {
        if (!event.isFromGuild()) {
            return;
        }

        publish(MessageEvent.build(event));
    }

    @Override
    public void onGuildVoiceUpdate(GuildVoiceUpdateEvent event) {
        publish(VoiceEvent.build(event));
    }

    private void publish(DiscordEvent<? extends GenericEvent> event) {
        publisher.publish(event);
    }
}
