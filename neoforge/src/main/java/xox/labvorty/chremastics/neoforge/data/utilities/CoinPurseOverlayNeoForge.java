package xox.labvorty.chremastics.neoforge.data.utilities;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import xox.labvorty.chremastics.data.configs.ClientConfig;
import xox.labvorty.chremastics.data.network.OpenPursePayload;
import xox.labvorty.chremastics.data.utilities.CoinPurseOverlay;
import xox.labvorty.chremastics.gui.widget.ImageButton;

@EventBusSubscriber(value = Dist.CLIENT)
public class CoinPurseOverlayNeoForge {
    @SubscribeEvent
    public static void screenInit(ScreenEvent.Init.Post event) {
        Screen screen = event.getScreen();

        if (!(screen instanceof InventoryScreen)) {
            return;
        }

        event.addListener(CoinPurseOverlay.createButton(screen));
    }
}
