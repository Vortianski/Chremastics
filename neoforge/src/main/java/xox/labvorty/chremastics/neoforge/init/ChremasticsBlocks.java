package xox.labvorty.chremastics.neoforge.init;

import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.chremastics.ChremasticsMod;
import xox.labvorty.chremastics.blocks.CoinPileBlock;

public class ChremasticsBlocks {
    private static final DeferredRegister<Block> BLOCKS = DeferredRegister.createBlocks(ChremasticsMod.MOD_ID);
    private static final DeferredHolder<Block, CoinPileBlock> COIN_PILE = BLOCKS.register(
            "coin_pile",
            CoinPileBlock::new
    );

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
        xox.labvorty.chremastics.init.ChremasticsBlocks.COIN_PILE = COIN_PILE;
    }
}
