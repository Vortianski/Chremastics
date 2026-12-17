package xox.labvorty.chremastics.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.chremastics.ChremasticsMod;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.flag.FeatureFlags;
import xox.labvorty.chremastics.gui.menu.ChremasticsMenu;

public final class ChremasticsMenuTypes {
    public static void register() {
        MenuType<ChremasticsMenu> chremastics = Registry.register(
                BuiltInRegistries.MENU,
                ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "chremastics"),
                new MenuType<ChremasticsMenu>(ChremasticsMenu::new, FeatureFlags.DEFAULT_FLAGS)
        );
        xox.labvorty.chremastics.init.ChremasticsMenuTypes.CHREMASTICS = () -> chremastics;
    }
}
