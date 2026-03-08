package io.jenkins.plugins.consoleemojis;

import edu.umd.cs.findbugs.annotations.NonNull;
import hudson.Extension;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import jenkins.appearance.AppearanceCategory;
import jenkins.model.GlobalConfiguration;
import jenkins.model.GlobalConfigurationCategory;
import jenkins.model.Jenkins;
import net.sf.json.JSONObject;
import org.kohsuke.stapler.DataBoundSetter;
import org.kohsuke.stapler.StaplerRequest2;

/**
 * Global Jenkins configuration for the Console Emojis plugin.
 *
 */
@Extension
public class ConsoleEmojisConfiguration extends GlobalConfiguration {

    private List<CustomEmoji> customEmojis = new ArrayList<>();

    public ConsoleEmojisConfiguration() {
        load();
    }

    @NonNull
    @Override
    public GlobalConfigurationCategory getCategory() {
        return GlobalConfigurationCategory.get(AppearanceCategory.class);
    }

    /**
     * Returns the singleton instance, or {@code null} if Jenkins is not running.
     */
    public static ConsoleEmojisConfiguration get() {
        Jenkins j = Jenkins.getInstanceOrNull();
        if (j == null) {
            return null;
        }
        return GlobalConfiguration.all().get(ConsoleEmojisConfiguration.class);
    }

    public List<CustomEmoji> getCustomEmojis() {
        return Collections.unmodifiableList(customEmojis);
    }

    @DataBoundSetter
    public void setCustomEmojis(List<CustomEmoji> customEmojis) {
        this.customEmojis = customEmojis != null ? new ArrayList<>(customEmojis) : new ArrayList<>();
        save();
    }

    @Override
    public boolean configure(StaplerRequest2 req, JSONObject json) throws FormException {
        req.bindJSON(this, json);
        return true;
    }
}
