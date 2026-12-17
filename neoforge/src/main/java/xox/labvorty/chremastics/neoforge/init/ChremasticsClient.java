package xox.labvorty.chremastics.neoforge.init;

import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterClientTooltipComponentFactoriesEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;
import xox.labvorty.chremastics.data.components.CoinBagTooltipComponent;
import xox.labvorty.chremastics.data.components.client.CoinBagClientTooltipComponent;
import xox.labvorty.chremastics.neoforge.data.configs.ClientConfigNeoForge;
import xox.labvorty.chremastics.data.currency.CurrencyHandlers;
import xox.labvorty.chremastics.init.ChremasticsDataComponents;
import xox.labvorty.chremastics.init.ChremasticsItems;
import xox.labvorty.chremastics.init.ChremasticsMenuTypes;
import xox.labvorty.chremastics.init.ChremasticsParticleTypes;
import xox.labvorty.chremastics.neoforge.data.configs.CommonConfigNeoForge;
import xox.labvorty.chremastics.particles.CoinSparkleParticle;
import xox.labvorty.vortylib.data.config.ConfigHolder;
import xox.labvorty.vortylib.data.config.ModEntry;
import xox.labvorty.vortylib.data.config.ModRegistry;

import java.util.List;

@EventBusSubscriber(modid = "chremastics", value = Dist.CLIENT)
public class ChremasticsClient {
    @SubscribeEvent
    public static void onClient(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemProperties.register(
                    xox.labvorty.chremastics.init.ChremasticsItems.COPPER_COIN.get(),
                    ResourceLocation.parse("chremastics:cvalue"),
                    (itemStack, clientLevel, livingEntity, i) -> ((float)itemStack.getCount() / 100F)
            );

            ItemProperties.register(
                    xox.labvorty.chremastics.init.ChremasticsItems.SILVER_COIN.get(),
                    ResourceLocation.parse("chremastics:cvalue"),
                    (itemStack, clientLevel, livingEntity, i) -> ((float)itemStack.getCount() / 100F)
            );

            ItemProperties.register(
                    xox.labvorty.chremastics.init.ChremasticsItems.GOLD_COIN.get(),
                    ResourceLocation.parse("chremastics:cvalue"),
                    (itemStack, clientLevel, livingEntity, i) -> ((float)itemStack.getCount() / 100F)
            );

            ItemProperties.register(
                    xox.labvorty.chremastics.init.ChremasticsItems.PLATINUM_COIN.get(),
                    ResourceLocation.parse("chremastics:cvalue"),
                    (itemStack, clientLevel, livingEntity, i) -> ((float)itemStack.getCount() / 100F)
            );

            ItemProperties.register(
                    ChremasticsItems.COIN_BAG.get(),
                    ResourceLocation.parse("chremastics:cvalue"),
                    ((itemStack, clientLevel, livingEntity, i) -> {
                        long value = itemStack.getOrDefault(
                                ChremasticsDataComponents.VALUE.get(),
                                0L
                        );

                        int coinCount = 0;

                        for (ItemStack stack : CurrencyHandlers.getStacksFromValue(value)) {
                            coinCount += stack.getCount();
                        }

                        if (coinCount >= 50) return 1.0F;
                        if (coinCount >= 20) return 0.5F;

                        return 0.0F;
                    })
            );

            ModRegistry.register(ModEntry.builder("chremastics", Component.literal("Chremastics"))
                    .clientConfig(
                            ConfigHolder.builder(ClientConfigNeoForge.SPEC)
                                    .addBoolean(Component.literal("Special effects"), Component.literal("Whether particles and other visual effects appear in game"), ClientConfigNeoForge.SPECIAL_EFFECTS, true)
                                    .addDouble(Component.literal("Particle chance"), Component.literal("Chance for a particle to appear each frame for coin item entities and coin piles"), ClientConfigNeoForge.PARTICLE_CHANCE, 0.02, 0d, 1d, 3)
                                    .addIntField(Component.literal("Purse overlay x offset"), Component.literal("Horizontal offset of the purse overlay"), ClientConfigNeoForge.PURSE_OVERLAY_X_OFFSET, 0, -1000, 1000)
                                    .addIntField(Component.literal("Purse overlay y offset"), Component.literal("Vertical offset of the purse overlay"), ClientConfigNeoForge.PURSE_OVERLAY_Y_OFFSET, 0, -1000, 1000)
                                    .addIntField(Component.literal("Purse button overlay x offset"), Component.literal("Horizontal offset of the purse button"), ClientConfigNeoForge.PURSE_BUTTON_OVERLAY_X_OFFSET, 0, -1000, 1000)
                                    .addIntField(Component.literal("Purse button overlay y offset"), Component.literal("Vertical offset of the purse button"), ClientConfigNeoForge.PURSE_BUTTON_OVERLAY_Y_OFFSET, 0, -1000, 1000)
                                    .build()
                    )
                    .commonConfig(
                            ConfigHolder.builder(CommonConfigNeoForge.SPEC)
                                    .addBoolean(Component.literal("Replace emeralds with coins"), Component.literal("Whether villagers use coins instead of emeralds in trades"), CommonConfigNeoForge.REPLACE_EMERALDS_WITH_COINS, true)
                                    .addBoolean(Component.literal("Pay from purse"), Component.literal("Allows players to pay for merchant trades directly from their purse"), CommonConfigNeoForge.PAY_FROM_PURSE, false)
                                    .addBoolean(Component.literal("Deposit trade rewards"), Component.literal("Automatically deposits currency received from merchant trades into the player's purse"), CommonConfigNeoForge.DEPOSIT_TRADE_REWARDS, false)
                                    .addBoolean(Component.literal("Use coin bags for trades"), Component.literal("Allows merchants to use coin bags as trade rewards"), CommonConfigNeoForge.USE_BAGS_FOR_TRADES, false)
                                    .addIntField(Component.literal("Emerald value"), Component.literal("How many copper coins one emerald is worth"), CommonConfigNeoForge.EMERALD_VALUE, 100, 1, 10000000)
                                    .addBoolean(Component.literal("Use entity whitelist"), Component.literal("Whether only whitelisted entities can drop coins"), CommonConfigNeoForge.USE_COIN_ENTITY_WHITELIST, true)
                                    .addEntityList(Component.literal("Coin entity whitelist"), Component.literal("Entities that can drop coins upon death"), CommonConfigNeoForge.COIN_ENTITIES, List.of())
                                    .addEntityList(Component.literal("Coin entity blacklist"), Component.literal("Entities that can never drop coins upon death"), CommonConfigNeoForge.RESTRICTED_COIN_ENTITIES, List.of())
                                    .addInt(Component.literal("Coin drop type"), Component.literal("0 - Based on entity health, 1 - Random drops, 2 - Disabled"), CommonConfigNeoForge.COIN_DROP_TYPE, 1, 0, 2)
                                    .addDouble(Component.literal("Copper coin chance"), Component.literal("Chance for copper coins to appear in random currency rewards"), CommonConfigNeoForge.COPPER_COIN_CHANCE, 0.85d, 0d, 1d, 3)
                                    .addInt(Component.literal("Minimum copper coins"), CommonConfigNeoForge.COPPER_COIN_MIN_AMOUNT, 1, 0, 99)
                                    .addInt(Component.literal("Maximum copper coins"), CommonConfigNeoForge.COPPER_COIN_MAX_AMOUNT, 15, 0, 99)
                                    .addDouble(Component.literal("Silver coin chance"), Component.literal("Chance for silver coins to appear in random currency rewards"), CommonConfigNeoForge.SILVER_COIN_CHANCE, 0.30d, 0d, 1d, 3)
                                    .addInt(Component.literal("Minimum silver coins"), CommonConfigNeoForge.SILVER_COIN_MIN_AMOUNT, 1, 0, 99)
                                    .addInt(Component.literal("Maximum silver coins"), CommonConfigNeoForge.SILVER_COIN_MAX_AMOUNT, 4, 0, 99)
                                    .addDouble(Component.literal("Gold coin chance"), Component.literal("Chance for gold coins to appear in random currency rewards"), CommonConfigNeoForge.GOLD_COIN_CHANCE, 0.01d, 0d, 1d, 3)
                                    .addInt(Component.literal("Minimum gold coins"), CommonConfigNeoForge.GOLD_COIN_MIN_AMOUNT, 1, 0, 99)
                                    .addInt(Component.literal("Maximum gold coins"), CommonConfigNeoForge.GOLD_COIN_MAX_AMOUNT, 1, 0, 99)
                                    .addDouble(Component.literal("Platinum coin chance"), Component.literal("Chance for platinum coins to appear in random currency rewards"), CommonConfigNeoForge.PLATINUM_COIN_CHANCE, 0d, 0d, 1d, 3)
                                    .addInt(Component.literal("Minimum platinum coins"), CommonConfigNeoForge.PLATINUM_COIN_MIN_AMOUNT, 0, 0, 99)
                                    .addInt(Component.literal("Maximum platinum coins"), CommonConfigNeoForge.PLATINUM_COIN_MAX_AMOUNT, 0, 0, 99)
                                    .addBoolean(Component.literal("Drop coins on death"), Component.literal("Whether players lose a portion of their purse balance upon death"), CommonConfigNeoForge.DROP_COINS_ON_DEATH, true)
                                    .addDouble(Component.literal("Coins lost on death"), Component.literal("Fraction of the player's purse balance lost upon death"), CommonConfigNeoForge.COINS_LOST_ON_DEATH, 0.5d, 0d, 1d, 3)
                                    .addDouble(Component.literal("Coin bag spawn chance"), Component.literal("Chance for coin bags to generate in loot chests"), CommonConfigNeoForge.COIN_BAG_SPAWN_CHANCE, 0.05d, 0d, 1d, 3)
                                    .addBoolean(Component.literal("Use coins for Waystones"), Component.literal("Whether teleporting using Waystones consumes currency"), CommonConfigNeoForge.USE_COINS_IN_WAYSTONES, false)
                                    .addDouble(Component.literal("Waystones coins per block"), Component.literal("Currency cost per block of teleportation distance"), CommonConfigNeoForge.WAYSTONES_COINS_PER_BLOCK, 0.05d, 0d, 10d, 3)
                                    .addIntField(Component.literal("Waystones dimension cost"), Component.literal("Currency cost for teleporting between dimensions"), CommonConfigNeoForge.WAYSTONES_COINS_FOR_DIMENSION, 50, 0, Integer.MAX_VALUE)
                                    .build()
                    )
                    .featuredItemsAllFromModId()
                    .build()
            );
        });
    }

    @SubscribeEvent
    public static void registerScreens(net.neoforged.neoforge.client.event.RegisterMenuScreensEvent event) {
        event.register(ChremasticsMenuTypes.CHREMASTICS.get(), xox.labvorty.chremastics.gui.screen.ChremasticsScreen::new);
    }

    @SubscribeEvent
    public static void registerParticleProviders(RegisterParticleProvidersEvent event) {
        event.registerSpriteSet(ChremasticsParticleTypes.COIN_SPARKLE.get(), CoinSparkleParticle.Provider::new);
    }

    @SubscribeEvent
    public static void registerTooltipComponents(RegisterClientTooltipComponentFactoriesEvent event) {
        event.register(CoinBagTooltipComponent.class, component -> new CoinBagClientTooltipComponent(component.value()));
    }
}
