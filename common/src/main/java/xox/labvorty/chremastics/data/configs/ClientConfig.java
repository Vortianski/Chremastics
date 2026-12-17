package xox.labvorty.chremastics.data.configs;

import java.util.List;

public class ClientConfig {
    public static final ConfigValue<Boolean> SPECIAL_EFFECTS = ConfigValue.bool("specialEffects", true);
    public static final ConfigValue<Double> PARTICLE_CHANCE = ConfigValue.number("particleChance", 0.02, 0, 1);
    public static final ConfigValue<Integer> PURSE_OVERLAY_X_OFFSET = ConfigValue.number("purseXOffset", 0, -1000, 1000);
    public static final ConfigValue<Integer> PURSE_OVERLAY_Y_OFFSET = ConfigValue.number("purseYOffset", 0, -1000, 1000);
    public static final ConfigValue<Integer> PURSE_BUTTON_OVERLAY_X_OFFSET = ConfigValue.number("purseButtonXOffset", 0, -1000, 1000);
    public static final ConfigValue<Integer> PURSE_BUTTON_OVERLAY_Y_OFFSET = ConfigValue.number("purseButtonYOffset", 0, -1000, 1000);

    public static final List<ConfigValue<?>> VALUES = List.of(SPECIAL_EFFECTS, PARTICLE_CHANCE, PURSE_OVERLAY_X_OFFSET, PURSE_OVERLAY_Y_OFFSET, PURSE_BUTTON_OVERLAY_X_OFFSET, PURSE_BUTTON_OVERLAY_Y_OFFSET);
}
