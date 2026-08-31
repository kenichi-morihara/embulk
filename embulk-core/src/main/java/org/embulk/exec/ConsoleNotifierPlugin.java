package org.embulk.exec;

import org.embulk.config.ConfigSource;
import org.embulk.spi.NotifierEvent;
import org.embulk.spi.NotifierPlugin;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A built-in NotifierPlugin ("type: console") used only to exercise the notifier
 * wiring end-to-end without needing a separately-distributed plugin jar.
 */
public class ConsoleNotifierPlugin implements NotifierPlugin {
    @Override
    public void notify(final ConfigSource config, final NotifierEvent event) {
        logger.info("[notifier:console] status={} message={}", event.getStatus(), event.getMessage());
        if (event.getException() != null) {
            logger.info("[notifier:console] exception:", event.getException());
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(ConsoleNotifierPlugin.class);
}
