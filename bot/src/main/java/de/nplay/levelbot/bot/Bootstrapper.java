package de.nplay.levelbot.bot;

import de.nplay.levelbot.events.Event;
import de.nplay.levelbot.events.Handler;
import de.nplay.levelbot.events.bus.EventBus;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

public class Bootstrapper {

    private static final Logger log = LoggerFactory.getLogger(Bootstrapper.class);

    static void main() throws InterruptedException {
        EventBus eventBus = new EventBus();
        eventBus.start();
        eventBus.subscribe(TestEvent.class, (Handler<Event>) (_, _) -> log.info("Hello World"));
        eventBus.publish(new TestEvent());
        eventBus.shutdown(10, TimeUnit.SECONDS);
    }

    record TestEvent() implements Event { }
}
