package xox.labvorty.chremastics.platform.neoforge;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
public class ClientNetworkPlatformImpl { public static void send(CustomPacketPayload payload) { net.neoforged.neoforge.network.PacketDistributor.sendToServer(payload); } }
