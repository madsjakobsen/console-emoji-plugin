package io.jenkins.plugins.consoleemojis;

import java.io.File;
import java.util.Collections;
import java.util.List;
import jenkins.model.Jenkins;
import org.kohsuke.stapler.Stapler;
import org.kohsuke.stapler.StaplerRequest2;

/**
 * Resolves an emoji shortcode name to an image URL.
 */
public final class EmojiResolver {

    private EmojiResolver() {}

    /**
     * Resolves a shortcode.
     *
     */
    public static String resolve(String name) {
        ConsoleEmojisConfiguration config = ConsoleEmojisConfiguration.get();
        List<CustomEmoji> customEmojis = config != null ? config.getCustomEmojis() : Collections.emptyList();

        Jenkins jenkins = Jenkins.getInstanceOrNull();
        File userContentDir = jenkins != null ? new File(jenkins.getRootDir(), "userContent/emojis") : null;

        return resolveInternal(name, customEmojis, userContentDir);
    }

    /**
     * Package level helper method for testing
     */
    static String resolveInternal(String name, List<CustomEmoji> customEmojis, File userContentDir) {
        // Firstly resolve custom emojis
        for (CustomEmoji custom : customEmojis) {
            if (name.equals(custom.getName()) && custom.getImageUrl() != null) {
                return custom.getImageUrl();
            }
        }

        // Secondly emojis in $JENKINS_HOME/userContent/emojis/
        if (userContentDir != null && userContentDir.isDirectory()) {
            for (String ext : new String[] {"png", "gif"}) {
                File candidate = new File(userContentDir, name + "." + ext);
                if (candidate.isFile()) {
                    return buildContextUrl("/userContent/emojis/" + name + "." + ext);
                }
            }
        }

        return null;
    }

    private static String buildContextUrl(String path) {
        StaplerRequest2 req = Stapler.getCurrentRequest2();
        if (req != null) {
            return req.getContextPath() + path;
        }
        Jenkins jenkins = Jenkins.getInstanceOrNull();
        if (jenkins != null) {
            String rootUrl = jenkins.getRootUrl();
            if (rootUrl != null) {
                if (rootUrl.endsWith("/")) {
                    rootUrl = rootUrl.substring(0, rootUrl.length() - 1);
                }
                return rootUrl + path;
            }
        }
        return path;
    }
}
