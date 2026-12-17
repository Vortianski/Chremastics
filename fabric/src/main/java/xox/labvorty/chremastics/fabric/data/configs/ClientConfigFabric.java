package xox.labvorty.chremastics.fabric.data.configs;

import xox.labvorty.chremastics.data.configs.ClientConfig;
import xox.labvorty.vortylib.data.config.fabric.ModConfigSpec;

public class ClientConfigFabric {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.ConfigValue<Boolean> SPECIAL_EFFECTS = BUILDER
            .comment("Whether particles and other visual effects appear in game")
            .define(
                    "specialEffects",
                    true
            );

    public static final ModConfigSpec.ConfigValue<Double> PARTICLE_CHANCE = BUILDER
            .comment("Chance for a particle to appear each frame for coin item entities and coin piles")
            .defineInRange(
                    "particleChance",
                    0.02,
                    0d,
                    1d
            );

    public static final ModConfigSpec.ConfigValue<Integer> PURSE_OVERLAY_X_OFFSET = BUILDER
            .comment("How much X offset purse has")
            .defineInRange(
                    "purseXOffset",
                    0,
                    -1000,
                    1000
            );

    public static final ModConfigSpec.ConfigValue<Integer> PURSE_OVERLAY_Y_OFFSET = BUILDER
            .comment("How much Y offset purse has")
            .defineInRange(
                    "purseYOffset",
                    0,
                    -1000,
                    1000
            );

    public static final ModConfigSpec.ConfigValue<Integer> PURSE_BUTTON_OVERLAY_X_OFFSET = BUILDER
            .comment("How much X offset purse button has")
            .defineInRange(
                    "purseButtonXOffset",
                    0,
                    -1000,
                    1000
            );

    public static final ModConfigSpec.ConfigValue<Integer> PURSE_BUTTON_OVERLAY_Y_OFFSET = BUILDER
            .comment("How much Y offset purse button has")
            .defineInRange(
                    "purseButtonYOffset",
                    0,
                    -1000,
                    1000
            );

    public static final ModConfigSpec SPEC = BUILDER.build("chremastics", "chremastics-client.toml");

    public static void bind() {
        ClientConfig.SPECIAL_EFFECTS.bind(SPECIAL_EFFECTS::get);
        ClientConfig.PARTICLE_CHANCE.bind(PARTICLE_CHANCE::get);
        ClientConfig.PURSE_OVERLAY_X_OFFSET.bind(PURSE_OVERLAY_X_OFFSET::get);
        ClientConfig.PURSE_OVERLAY_Y_OFFSET.bind(PURSE_OVERLAY_Y_OFFSET::get);
        ClientConfig.PURSE_BUTTON_OVERLAY_X_OFFSET.bind(PURSE_BUTTON_OVERLAY_X_OFFSET::get);
        ClientConfig.PURSE_BUTTON_OVERLAY_Y_OFFSET.bind(PURSE_BUTTON_OVERLAY_Y_OFFSET::get);
    }
}
