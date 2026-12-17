package xox.labvorty.chremastics.neoforge.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import xox.labvorty.chremastics.ChremasticsMod;
import xox.labvorty.chremastics.gui.menu.ChremasticsMenu;

public class ChremasticsMenuTypes {
    private static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(Registries.MENU, ChremasticsMod.MOD_ID);
    private static final DeferredHolder<MenuType<?>, MenuType<ChremasticsMenu>> CHREMASTICS = MENU_TYPES.register(
            "chremastics",
            () -> IMenuTypeExtension.create(ChremasticsMenu::new)
    );

    public static void register(IEventBus bus) {
        MENU_TYPES.register(bus);
        xox.labvorty.chremastics.init.ChremasticsMenuTypes.CHREMASTICS = CHREMASTICS;
    }
}
