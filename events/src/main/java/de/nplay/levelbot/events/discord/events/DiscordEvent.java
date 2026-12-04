package de.nplay.levelbot.events.discord.events;

import de.nplay.levelbot.events.Event;
import net.dv8tion.jda.api.events.message.MessageReceivedEvent;

public interface DiscordEvent {

    record MessageCreate(MessageReceivedEvent jdaEvent) implements Event {}

}
