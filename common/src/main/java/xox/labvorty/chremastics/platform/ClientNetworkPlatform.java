package xox.labvorty.chremastics.platform;

import dev.architectury.injectables.annotations.ExpectPlatform;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public class ClientNetworkPlatform {
    @ExpectPlatform
    public static void send(CustomPacketPayload payload) {
        throw new AssertionError();
    }
}
