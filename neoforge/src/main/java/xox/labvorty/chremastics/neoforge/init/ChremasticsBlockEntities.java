package xox.labvorty.chremastics.neoforge.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.chremastics.ChremasticsMod;
import xox.labvorty.chremastics.blocks.entities.CoinPileBlockEntity;
import xox.labvorty.chremastics.init.ChremasticsBlocks;

public class ChremasticsBlockEntities {
    private static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ChremasticsMod.MOD_ID);
    private static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CoinPileBlockEntity>> COIN_PILE = BLOCK_ENTITIES.register(
            "coin_pile",
            () -> BlockEntityType.Builder.of(
                    CoinPileBlockEntity::new,
                    ChremasticsBlocks.COIN_PILE.get()
            ).build(null)
    );

    public static void register(IEventBus bus) {
        BLOCK_ENTITIES.register(bus);
        xox.labvorty.chremastics.init.ChremasticsBlockEntities.COIN_PILE_BLOCK_ENTITY = COIN_PILE;
    }
}
