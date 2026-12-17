package xox.labvorty.chremastics.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.chremastics.ChremasticsMod;
import xox.labvorty.chremastics.data.currency.Currency;
import xox.labvorty.chremastics.items.CoinItem;
import xox.labvorty.chremastics.items.CoinBagItem;

public final class ChremasticsItems {
    public static void register() {
        CoinItem copper_coin = Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "copper_coin"),
                new CoinItem(Currency.COPPER, xox.labvorty.chremastics.init.ChremasticsBlocks.COIN_PILE.get())
        );
        xox.labvorty.chremastics.init.ChremasticsItems.COPPER_COIN = () -> copper_coin;

        CoinItem silver_coin = Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "silver_coin"),
                new CoinItem(Currency.SILVER, xox.labvorty.chremastics.init.ChremasticsBlocks.COIN_PILE.get())
        );
        xox.labvorty.chremastics.init.ChremasticsItems.SILVER_COIN = () -> silver_coin;

        CoinItem gold_coin = Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "gold_coin"),
                new CoinItem(Currency.GOLD, xox.labvorty.chremastics.init.ChremasticsBlocks.COIN_PILE.get())
        );
        xox.labvorty.chremastics.init.ChremasticsItems.GOLD_COIN = () -> gold_coin;

        CoinItem platinum_coin = Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "platinum_coin"),
                new CoinItem(Currency.PLATINUM, xox.labvorty.chremastics.init.ChremasticsBlocks.COIN_PILE.get())
        );
        xox.labvorty.chremastics.init.ChremasticsItems.PLATINUM_COIN = () -> platinum_coin;

        CoinBagItem coin_bag = Registry.register(
                BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "coin_bag"),
                new CoinBagItem()
        );
        xox.labvorty.chremastics.init.ChremasticsItems.COIN_BAG = () -> coin_bag;
    }
}
