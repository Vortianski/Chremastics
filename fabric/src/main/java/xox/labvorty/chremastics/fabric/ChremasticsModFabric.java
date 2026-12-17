package xox.labvorty.chremastics.fabric;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import xox.labvorty.chremastics.ChremasticsMod;
import xox.labvorty.chremastics.compat.waystones.ChremasticsWaystoneCompat;
import xox.labvorty.chremastics.data.PlayerDeathHandler;
import xox.labvorty.chremastics.data.network.CoinPayload;
import xox.labvorty.chremastics.data.network.OpenPursePayload;
import xox.labvorty.chremastics.fabric.data.configs.CommonConfigFabric;
import xox.labvorty.chremastics.fabric.init.*;
import xox.labvorty.chremastics.init.ChremasticsCommand;

public final class ChremasticsModFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        ChremasticsMod.init();
        ChremasticsDataComponents.register();
        ChremasticsParticleTypes.register();
        ChremasticsSoundEvents.register();
        ChremasticsBlocks.register();
        ChremasticsItems.register();
        ChremasticsBlockEntities.register();
        ChremasticsMenuTypes.register();
        ChremasticsCreativeModeTabs.register();
        ChremasticsLootModifiers.register();

        PayloadTypeRegistry.playC2S().register(
                CoinPayload.TYPE,
                CoinPayload.STREAM_CODEC
        );
        PayloadTypeRegistry.playC2S().register(
                OpenPursePayload.TYPE,
                OpenPursePayload.STREAM_CODEC
        );
        ServerPlayNetworking.registerGlobalReceiver(
                CoinPayload.TYPE,
                (payload, context) -> {
                    context.server().execute(() -> CoinPayload.handle(payload, context.player()));
                }
        );
        ServerPlayNetworking.registerGlobalReceiver(
                OpenPursePayload.TYPE,
                (payload, context) -> {
                    context.server().execute(() -> OpenPursePayload.handle(payload,context.player()));
                }
        );

        ServerLivingEntityEvents.AFTER_DEATH.register(
                (entity, source) -> {
                    PlayerDeathHandler.onDeath(entity);
                }
        );
        CommandRegistrationCallback.EVENT.register(
                (dispatcher, access, environment) -> {
                    ChremasticsCommand.register(dispatcher);
                }
        );

        CommonConfigFabric.bind();

        if (FabricLoader.getInstance().isModLoaded("waystones") && FabricLoader.getInstance().isModLoaded("balm")) {
            ChremasticsWaystoneCompat.register();
        }

    }
}
