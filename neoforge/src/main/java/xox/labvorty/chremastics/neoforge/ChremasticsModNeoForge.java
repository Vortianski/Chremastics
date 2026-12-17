package xox.labvorty.chremastics.neoforge;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import xox.labvorty.chremastics.ChremasticsMod;
import xox.labvorty.chremastics.neoforge.compat.waystones.ChremasticsWaystoneCompat;
import xox.labvorty.chremastics.neoforge.data.configs.ClientConfigNeoForge;
import xox.labvorty.chremastics.neoforge.data.configs.CommonConfigNeoForge;
import xox.labvorty.chremastics.neoforge.init.*;

@Mod(ChremasticsMod.MOD_ID)
public final class ChremasticsModNeoForge {
    public ChremasticsModNeoForge(IEventBus bus, ModContainer container) {
        ChremasticsMod.init();
        ChremasticsDataComponents.register(bus);
        ChremasticsParticleTypes.register(bus);
        ChremasticsSoundEvents.register(bus);
        ChremasticsBlocks.register(bus);
        ChremasticsItems.register(bus);
        ChremasticsBlockEntities.register(bus);
        ChremasticsMenuTypes.register(bus);
        ChremasticsCreativeModeTabs.register(bus);
        ChremasticsLootModifiers.register(bus);

        container.registerConfig(ModConfig.Type.COMMON, CommonConfigNeoForge.SPEC);
        container.registerConfig(ModConfig.Type.CLIENT, ClientConfigNeoForge.SPEC);
        CommonConfigNeoForge.bind();
        ClientConfigNeoForge.bind();

        if (ModList.get().isLoaded("waystones")) {
            ChremasticsWaystoneCompat.register();
        }
    }


}
