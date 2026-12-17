package xox.labvorty.chremastics.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.chremastics.ChremasticsMod;
import xox.labvorty.chremastics.blocks.CoinPileBlock;

public final class ChremasticsBlocks {
    public static void register() {
        CoinPileBlock coin_pile = Registry.register(
                BuiltInRegistries.BLOCK,
                ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "coin_pile"),
                new CoinPileBlock()
        );

        xox.labvorty.chremastics.init.ChremasticsBlocks.COIN_PILE = () -> coin_pile;
    }
}
