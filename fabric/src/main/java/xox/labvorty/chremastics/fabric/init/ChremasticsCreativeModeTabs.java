package xox.labvorty.chremastics.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import xox.labvorty.chremastics.ChremasticsMod;
import xox.labvorty.chremastics.data.utilities.CreativeModeTabProvider;
import xox.labvorty.chremastics.init.ChremasticsItems;
import xox.labvorty.vortylib.data.creative_tab.ExpandableCreativeTab;

public class ChremasticsCreativeModeTabs {
    private static final CreativeModeTab CHREMASTICS = register(
            "chremastics",
            ExpandableCreativeTab.builder()
                    .addGroup("chremastics_coins", ChremasticsItems.COPPER_COIN.get().getDefaultInstance(), CreativeModeTabProvider.getCoins())
                    .addGroup("chremastics_coin_bags", ChremasticsItems.COIN_BAG.get().getDefaultInstance(), CreativeModeTabProvider.getCoinBags())
                    .icon(() -> ChremasticsItems.PLATINUM_COIN.get().getDefaultInstance())
                    .title(Component.literal("Chremastics"))
                    .build()
    );

    private static <T extends CreativeModeTab> T register(String name, T creativeModeTab) {
        return Registry.register(
                BuiltInRegistries.CREATIVE_MODE_TAB,
                ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, name),
                creativeModeTab
        );
    }

    public static void register() {}
}
