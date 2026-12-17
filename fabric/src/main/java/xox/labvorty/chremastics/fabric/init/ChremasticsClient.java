package xox.labvorty.chremastics.fabric.init;

import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import xox.labvorty.chremastics.data.currency.CurrencyHandlers;
import xox.labvorty.chremastics.init.ChremasticsDataComponents;
import xox.labvorty.chremastics.init.ChremasticsItems;

public class ChremasticsClient {
    public static void register() {
        registerItemProperties();
    }

    private static void registerItemProperties() {
        ItemProperties.register(
                ChremasticsItems.COPPER_COIN.get(),
                ResourceLocation.parse("chremastics:cvalue"),
                (itemStack, clientLevel, livingEntity, i) -> ((float)itemStack.getCount() / 100F)
        );

        ItemProperties.register(
                ChremasticsItems.SILVER_COIN.get(),
                ResourceLocation.parse("chremastics:cvalue"),
                (itemStack, clientLevel, livingEntity, i) -> ((float)itemStack.getCount() / 100F)
        );

        ItemProperties.register(
                ChremasticsItems.GOLD_COIN.get(),
                ResourceLocation.parse("chremastics:cvalue"),
                (itemStack, clientLevel, livingEntity, i) -> ((float)itemStack.getCount() / 100F)
        );

        ItemProperties.register(
                ChremasticsItems.PLATINUM_COIN.get(),
                ResourceLocation.parse("chremastics:cvalue"),
                (itemStack, clientLevel, livingEntity, i) -> ((float)itemStack.getCount() / 100F)
        );

        ItemProperties.register(
                ChremasticsItems.COIN_BAG.get(),
                ResourceLocation.parse("chremastics:cvalue"),
                ((itemStack, clientLevel, livingEntity, i) -> {
                    long value = itemStack.getOrDefault(
                            ChremasticsDataComponents.VALUE.get(),
                            0L
                    );

                    int coinCount = 0;

                    for (ItemStack stack : CurrencyHandlers.getStacksFromValue(value)) {
                        coinCount += stack.getCount();
                    }

                    if (coinCount >= 50) return 1.0F;
                    if (coinCount >= 20) return 0.5F;

                    return 0.0F;
                })
        );

    }
}
