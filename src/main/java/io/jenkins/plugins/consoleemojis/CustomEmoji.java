package io.jenkins.plugins.consoleemojis;

import hudson.Extension;
import hudson.model.Describable;
import hudson.model.Descriptor;
import hudson.util.FormValidation;
import org.kohsuke.stapler.DataBoundConstructor;
import org.kohsuke.stapler.DataBoundSetter;
import org.kohsuke.stapler.QueryParameter;

/**
 * A user-defined emoji shortcodes.
 */
public class CustomEmoji implements Describable<CustomEmoji> {

    private final String name;
    private String imageUrl;

    @DataBoundConstructor
    public CustomEmoji(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    @DataBoundSetter
    public void setImageUrl(String imageUrl) {
        this.imageUrl = (imageUrl != null && !imageUrl.isBlank()) ? imageUrl : null;
    }

    @Extension
    public static class DescriptorImpl extends Descriptor<CustomEmoji> {

        public FormValidation doCheckName(@QueryParameter String value) {
            if (value == null || value.isBlank()) {
                return FormValidation.error("Name is required");
            }
            if (!value.matches("[a-z0-9_+\\-]+")) {
                return FormValidation.error(
                        "Name must contain only lowercase letters, digits, underscores, plus (+), or hyphen (-)");
            }
            return FormValidation.ok();
        }

        public FormValidation doCheckImageUrl(@QueryParameter String value) {
            if (value == null || value.isBlank()) {
                return FormValidation.error("Image URL is required");
            }
            try {
                new java.net.URI(value).toURL();
            } catch (Exception e) {
                return FormValidation.error("Invalid URL: " + e.getMessage());
            }
            return FormValidation.ok();
        }
    }
}
