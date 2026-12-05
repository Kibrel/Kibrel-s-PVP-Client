package io.github.axolotlclient.modules.renderOptions;

import io.github.axolotlclient.AxolotlClient;
import io.github.axolotlclient.AxolotlClientConfig.options.BooleanOption;
import io.github.axolotlclient.AxolotlClientConfig.options.IntegerOption;
import io.github.axolotlclient.AxolotlClientConfig.options.OptionCategory;
import io.github.axolotlclient.modules.AbstractModule;
import net.minecraft.client.MinecraftClient;

public class DamageTint extends AbstractModule {
    private static final DamageTint INSTANCE = new DamageTint();
    public final BooleanOption enabled = new BooleanOption("enabled", false);
    public final IntegerOption threshold = new IntegerOption("threshold", 6, 1, 20);
    private final OptionCategory category = new OptionCategory("damageTint");

    public static DamageTint getInstance() { return INSTANCE; }

    @Override
    public void init() {
        category.add(enabled, threshold);
        AxolotlClient.CONFIG.rendering.addSubCategory(category);
    }

    public float getIntensity() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (!enabled.get() || mc.player == null || mc.world == null) return 0F;
        float health = mc.player.getHealth();
        if (health >= threshold.get()) return 0F;
        return Math.max(0F, Math.min(1F, (threshold.get() - health) / (float) threshold.get()));
    }
}
