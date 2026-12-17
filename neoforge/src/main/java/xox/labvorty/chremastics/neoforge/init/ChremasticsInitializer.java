package xox.labvorty.chremastics.neoforge.init;

import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import xox.labvorty.chremastics.data.PlayerDeathHandler;
import xox.labvorty.chremastics.data.network.CoinPayload;
import xox.labvorty.chremastics.data.network.OpenPursePayload;
import xox.labvorty.chremastics.init.ChremasticsCommand;

@EventBusSubscriber
public class ChremasticsInitializer {
    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        ChremasticsCommand.register(event.getDispatcher());
    }

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        PlayerDeathHandler.onDeath(event.getEntity());
    }

    @SubscribeEvent
    private static void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(
                CoinPayload.TYPE,
                CoinPayload.STREAM_CODEC,
                (payload, context) -> {
                    context.enqueueWork(() -> {
                        if (context.player() instanceof ServerPlayer serverPlayer) {
                            CoinPayload.handle(payload, serverPlayer);
                        }
                    });
                }
        );
        registrar.playToServer(
                OpenPursePayload.TYPE,
                OpenPursePayload.STREAM_CODEC,
                (payload, context) -> {
                    context.enqueueWork(() -> {
                        if (context.player() instanceof ServerPlayer serverPlayer) {
                            OpenPursePayload.handle(payload, serverPlayer);
                        }
                    });
                }
        );
    }
}
