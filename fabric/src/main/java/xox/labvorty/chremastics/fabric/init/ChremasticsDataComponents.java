package xox.labvorty.chremastics.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.chremastics.ChremasticsMod;
import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;

public final class ChremasticsDataComponents {
    public static void register() {
        DataComponentType<Long> value = Registry.register(
                BuiltInRegistries.DATA_COMPONENT_TYPE,
                ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "value"),
                DataComponentType.<Long>builder()
                        .persistent(Codec.LONG)
                        .networkSynchronized(ByteBufCodecs.VAR_LONG)
                        .build()
        );
        xox.labvorty.chremastics.init.ChremasticsDataComponents.VALUE = () -> value;
    }
}
