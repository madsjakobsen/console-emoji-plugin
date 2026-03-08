package io.jenkins.plugins.consoleemojis;

import hudson.Extension;
import hudson.console.ConsoleAnnotator;
import hudson.console.ConsoleAnnotatorFactory;

@Extension
public class EmojiConsoleAnnotatorFactory extends ConsoleAnnotatorFactory<Object> {

    @Override
    public ConsoleAnnotator<Object> newInstance(Object context) {
        return new EmojiConsoleAnnotator();
    }
}
