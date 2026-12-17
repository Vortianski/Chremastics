package xox.labvorty.chremastics.platform.fabric;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
public class ClientNetworkPlatformImpl { public static void send(CustomPacketPayload payload) { net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.send(payload); } }
