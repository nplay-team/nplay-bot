package de.nplay.levelbot.events.discord;

import de.nplay.levelbot.events.bus.EventPublisher;
import de.nplay.levelbot.events.discord.events.DiscordEvent;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;
import net.dv8tion.jda.api.hooks.ListenerAdapter;

public class JDAMessageBridge extends ListenerAdapter {

    private final EventPublisher publisher;

    public JDAMessageBridge(EventPublisher publisher) {
        this.publisher = publisher;
    }

    @Override
    public void onMessageReceived(MessageReceivedEvent event) {
        publisher.publish(new DiscordEvent.MessageCreate(event));
    }
}
