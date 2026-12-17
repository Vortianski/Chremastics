package xox.labvorty.chremastics.neoforge.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.chremastics.ChremasticsMod;

public class ChremasticsSoundEvents {
    private static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(Registries.SOUND_EVENT, ChremasticsMod.MOD_ID);
    private static final DeferredHolder<SoundEvent, SoundEvent> COIN_STEP = SOUND_EVENTS.register(
            "coin_step",
            () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("chremastics", "coin_step"))
    );
    public static final DeferredHolder<SoundEvent, SoundEvent> COIN_BREAK = SOUND_EVENTS.register(
            "coin_break",
            () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("chremastics", "coin_break"))
    );
    public static final DeferredHolder<SoundEvent, SoundEvent> COIN_FALL = SOUND_EVENTS.register(
            "coin_fall",
            () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("chremastics", "coin_fall"))
    );

    public static void register(IEventBus bus) {
        SOUND_EVENTS.register(bus);
        xox.labvorty.chremastics.init.ChremasticsSoundEvents.COIN_STEP = COIN_STEP;
        xox.labvorty.chremastics.init.ChremasticsSoundEvents.COIN_BREAK = COIN_BREAK;
        xox.labvorty.chremastics.init.ChremasticsSoundEvents.COIN_FALL = COIN_FALL;
    }
}
