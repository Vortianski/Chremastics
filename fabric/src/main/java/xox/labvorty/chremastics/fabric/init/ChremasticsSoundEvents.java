package xox.labvorty.chremastics.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.chremastics.ChremasticsMod;
import net.minecraft.sounds.SoundEvent;

public final class ChremasticsSoundEvents {
    public static void register() {
        SoundEvent coin_step = Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "coin_step"),
                SoundEvent.createVariableRangeEvent(
                        ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "coin_step")
                )
        );
        xox.labvorty.chremastics.init.ChremasticsSoundEvents.COIN_STEP = () -> coin_step;

        SoundEvent coin_break = Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "coin_break"),
                SoundEvent.createVariableRangeEvent(
                        ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "coin_break")
                )
        );
        xox.labvorty.chremastics.init.ChremasticsSoundEvents.COIN_BREAK = () -> coin_break;

        SoundEvent coin_fall = Registry.register(
                BuiltInRegistries.SOUND_EVENT,
                ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "coin_fall"),
                SoundEvent.createVariableRangeEvent(
                        ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "coin_fall")
                )
        );
        xox.labvorty.chremastics.init.ChremasticsSoundEvents.COIN_FALL = () -> coin_fall;
    }
}
