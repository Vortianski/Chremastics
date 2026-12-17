package xox.labvorty.chremastics.neoforge.init;

import com.mojang.serialization.MapCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import xox.labvorty.chremastics.ChremasticsMod;
import xox.labvorty.chremastics.neoforge.data.loot_modifiers.CoinBagLootModifier;

import java.util.function.Supplier;

public class ChremasticsLootModifiers {
    private static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIERS = DeferredRegister.create(
            NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS,
            ChremasticsMod.MOD_ID
    );
    private static final Supplier<MapCodec<CoinBagLootModifier>> COIN_PURSE = LOOT_MODIFIERS.register(
            "coin_bag",
            () -> CoinBagLootModifier.CODEC
    );

    public static void register(IEventBus bus) {
        LOOT_MODIFIERS.register(bus);
    }
}
