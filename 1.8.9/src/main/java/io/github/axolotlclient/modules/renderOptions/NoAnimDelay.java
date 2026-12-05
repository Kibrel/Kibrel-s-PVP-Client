package io.github.axolotlclient.modules.renderOptions;

import io.github.axolotlclient.AxolotlClient;
import io.github.axolotlclient.AxolotlClientConfig.options.BooleanOption;
import io.github.axolotlclient.AxolotlClientConfig.options.OptionCategory;
import io.github.axolotlclient.modules.AbstractModule;

/** Restarts the local hand swing animation on every swing input. */
public class NoAnimDelay extends AbstractModule {
    private static final NoAnimDelay INSTANCE = new NoAnimDelay();
    public final BooleanOption enabled = new BooleanOption("enabled", false);
    private final OptionCategory category = new OptionCategory("noAnimDelay");

    public static NoAnimDelay getInstance() { return INSTANCE; }

    @Override
    public void init() {
        category.add(enabled);
        AxolotlClient.CONFIG.rendering.addSubCategory(category);
    }

    public boolean isEnabled() { return enabled.get(); }
}
