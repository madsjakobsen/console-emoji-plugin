package io.jenkins.plugins.consoleemojis;

import hudson.MarkupText;
import hudson.console.ConsoleAnnotator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Annotates each console log line by replacing {@code :emoji-name:} shortcodes with
 * {@code <img>} tags.
 *
 */
public class EmojiConsoleAnnotator extends ConsoleAnnotator<Object> {

    /** Matches shortcode patterns like {@code :docker:} or {@code :party-parrot:}. */
    static final Pattern SHORTCODE_PATTERN = Pattern.compile(":[a-z0-9_+\\-]+:");

    @Override
    public ConsoleAnnotator<Object> annotate(Object context, MarkupText text) {
        String plain = text.getText();
        if (!plain.contains(":")) {
            return this;
        }
        Matcher m = SHORTCODE_PATTERN.matcher(plain);
        while (m.find()) {
            String shortcode = m.group();
            String name = shortcode.substring(1, shortcode.length() - 1);
            String url = EmojiResolver.resolve(name);
            if (url != null) {
                String imgTag = "<img src=\"" + url
                        + "\" alt=\""
                        + shortcode
                        + "\" title=\""
                        + shortcode
                        + "\" style=\"height:1.2em;vertical-align:middle;\">";
                // Wrap the shortcode text: show the img before it, hide the original text.
                text.addMarkup(m.start(), m.end(), imgTag + "<span style='display:none'>", "</span>");
            }
        }
        return this;
    }
}
