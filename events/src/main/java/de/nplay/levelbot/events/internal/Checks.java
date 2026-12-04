package de.nplay.levelbot.events.internal;

import net.dv8tion.jda.api.events.message.GenericMessageEvent;
import org.jspecify.annotations.Nullable;

public final class Checks {

    public static void check(boolean condition, String message, Object... args) {
        if (!condition) {
            throw new IllegalStateException(String.format(message, args));
        }
    }

    public static void notNull(@Nullable Object object, String name) {
        check(object != null, "%s cannot be null", name);
    }

    public static void isGuild(GenericMessageEvent event) {
        check(event.isFromGuild(), "%s must be from a guild!", event.getClass().getSimpleName());
    }
}
