package xox.labvorty.chremastics.neoforge.init;

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.chremastics.ChremasticsMod;

public class ChremasticsDataComponents {
    private static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS = DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, ChremasticsMod.MOD_ID);
    private static final DeferredHolder<DataComponentType<?>, DataComponentType<Long>> VALUE = DATA_COMPONENTS.register(
            "value",
            () -> DataComponentType.<Long>builder()
                    .persistent(Codec.LONG)
                    .networkSynchronized(ByteBufCodecs.VAR_LONG)
                    .build()
    );

    public static void register(IEventBus bus) {
        DATA_COMPONENTS.register(bus);
        xox.labvorty.chremastics.init.ChremasticsDataComponents.VALUE = VALUE;
    }
}
