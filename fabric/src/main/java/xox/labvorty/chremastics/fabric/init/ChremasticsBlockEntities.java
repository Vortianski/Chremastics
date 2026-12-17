package xox.labvorty.chremastics.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.chremastics.ChremasticsMod;
import net.minecraft.world.level.block.entity.BlockEntityType;
import xox.labvorty.chremastics.blocks.entities.CoinPileBlockEntity;

public final class ChremasticsBlockEntities {
    public static void register() {
        BlockEntityType<CoinPileBlockEntity> coin_pile_block_entity = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "coin_pile"),
                BlockEntityType.Builder.of(
                        CoinPileBlockEntity::new,
                        xox.labvorty.chremastics.init.ChremasticsBlocks.COIN_PILE.get()
                ).build(null)
        );

        xox.labvorty.chremastics.init.ChremasticsBlockEntities.COIN_PILE_BLOCK_ENTITY = () -> coin_pile_block_entity;
    }
}
