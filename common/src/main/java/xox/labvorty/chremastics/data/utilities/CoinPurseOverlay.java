package xox.labvorty.chremastics.data.utilities;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.chremastics.data.configs.ClientConfig;
import xox.labvorty.chremastics.platform.ClientNetworkPlatform;
import xox.labvorty.chremastics.data.network.OpenPursePayload;
import xox.labvorty.chremastics.gui.widget.ImageButton;
public class CoinPurseOverlay {
    public static ImageButton createButton(Screen screen) {
        return new ImageButton(
                xPosition(screen),
                yPosition(screen),
                16,
                16,
                () -> new ImageButton.Image(
                        ResourceLocation.fromNamespaceAndPath(
                                "chremastics",
                                "textures/item/bag_small.png"
                        ),
                        16, 16, 16, 16
                ),
                button -> ClientNetworkPlatform.send(
                        new OpenPursePayload()
                )
        );

    }
    private static int xPosition(Screen screen) {
        return screen.width / 2 + 88 - 20
                + ClientConfig.PURSE_BUTTON_OVERLAY_X_OFFSET.get();
    }

    private static int yPosition(Screen screen) {
        return screen.height / 2 - 83 + 2
                + ClientConfig.PURSE_BUTTON_OVERLAY_Y_OFFSET.get();
    }
}
