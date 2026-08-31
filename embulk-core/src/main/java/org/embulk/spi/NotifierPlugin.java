package org.embulk.spi;

import org.embulk.config.ConfigSource;

/**
 * A plugin type that gets notified about the lifecycle of an Embulk bulk load job
 * (started / succeeded / failed). Unlike Input/Output/Filter plugins, a NotifierPlugin
 * does not participate in the page-processing transaction -- it is a simple side-effect
 * hook, e.g. for posting a message to Slack.
 */
public interface NotifierPlugin {
    void notify(ConfigSource config, NotifierEvent event);
}
