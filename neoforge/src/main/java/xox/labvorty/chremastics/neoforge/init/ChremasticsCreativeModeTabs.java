package xox.labvorty.chremastics.neoforge.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.chremastics.ChremasticsMod;
import xox.labvorty.chremastics.data.utilities.CreativeModeTabProvider;
import xox.labvorty.chremastics.init.ChremasticsItems;
import xox.labvorty.vortylib.data.creative_tab.ExpandableCreativeTab;

public class ChremasticsCreativeModeTabs {
    private static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ChremasticsMod.MOD_ID);
    private static final DeferredHolder<CreativeModeTab, CreativeModeTab> CHREMASTICS = CREATIVE_MODE_TABS.register(
            "chremastics",
            () -> ExpandableCreativeTab.builder()
                    .addGroup(
                            "chremastics_coins",
                            ChremasticsItems.COPPER_COIN.get().getDefaultInstance(),
                            CreativeModeTabProvider.getCoins()
                    )
                    .addGroup(
                            "chremastics_coin_bags",
                            ChremasticsItems.COIN_BAG.get().getDefaultInstance(),
                            CreativeModeTabProvider.getCoinBags()
                    )
                    .icon(() -> ChremasticsItems.PLATINUM_COIN.get().getDefaultInstance())
                    .title(Component.literal("Chremastics"))
                    .build()
    );

    public static void register(IEventBus bus) {
        CREATIVE_MODE_TABS.register(bus);
    }
}
