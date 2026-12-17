package xox.labvorty.chremastics.neoforge.init;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.chremastics.ChremasticsMod;
import xox.labvorty.chremastics.data.currency.Currency;
import xox.labvorty.chremastics.init.ChremasticsBlocks;
import xox.labvorty.chremastics.items.CoinBagItem;
import xox.labvorty.chremastics.items.CoinItem;

public class ChremasticsItems {
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.createItems(ChremasticsMod.MOD_ID);
    private static final DeferredHolder<Item, CoinItem> COPPER_COIN = ITEMS.register(
            "copper_coin",
            () -> new CoinItem(Currency.COPPER, ChremasticsBlocks.COIN_PILE.get())
    );
    private static final DeferredHolder<Item, CoinItem> SILVER_COIN = ITEMS.register(
            "silver_coin",
            () -> new CoinItem(Currency.SILVER, ChremasticsBlocks.COIN_PILE.get())
    );
    private static final DeferredHolder<Item, CoinItem> GOLD_COIN = ITEMS.register(
            "gold_coin",
            () -> new CoinItem(Currency.GOLD, ChremasticsBlocks.COIN_PILE.get())
    );
    private static final DeferredHolder<Item, CoinItem> PLATINUM_COIN = ITEMS.register(
            "platinum_coin",
            () -> new CoinItem(Currency.PLATINUM, ChremasticsBlocks.COIN_PILE.get())
    );
    private static final DeferredHolder<Item, CoinBagItem> COIN_BAG = ITEMS.register(
            "coin_bag",
            CoinBagItem::new
    );

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
        xox.labvorty.chremastics.init.ChremasticsItems.COPPER_COIN = COPPER_COIN;
        xox.labvorty.chremastics.init.ChremasticsItems.SILVER_COIN = SILVER_COIN;
        xox.labvorty.chremastics.init.ChremasticsItems.GOLD_COIN = GOLD_COIN;
        xox.labvorty.chremastics.init.ChremasticsItems.PLATINUM_COIN = PLATINUM_COIN;
        xox.labvorty.chremastics.init.ChremasticsItems.COIN_BAG = COIN_BAG;
    }
}
