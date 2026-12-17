package xox.labvorty.chremastics.fabric.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.TooltipComponentCallback;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import xox.labvorty.chremastics.data.components.CoinBagTooltipComponent;
import xox.labvorty.chremastics.data.components.client.CoinBagClientTooltipComponent;
import xox.labvorty.chremastics.data.configs.CommonConfig;
import xox.labvorty.chremastics.data.utilities.CoinPurseOverlay;
import xox.labvorty.chremastics.fabric.data.configs.ClientConfigFabric;
import xox.labvorty.chremastics.fabric.data.configs.CommonConfigFabric;
import xox.labvorty.chremastics.fabric.init.ChremasticsClient;
import xox.labvorty.chremastics.gui.screen.ChremasticsScreen;
import xox.labvorty.chremastics.init.ChremasticsMenuTypes;
import xox.labvorty.chremastics.init.ChremasticsParticleTypes;
import xox.labvorty.chremastics.particles.CoinSparkleParticle;
import xox.labvorty.vortylib.data.config.ConfigHolder;
import xox.labvorty.vortylib.data.config.ModEntry;
import xox.labvorty.vortylib.data.config.ModRegistry;

import java.util.List;

public final class ChremasticsModFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ChremasticsClient.register();

        MenuScreens.register(ChremasticsMenuTypes.CHREMASTICS.get(), ChremasticsScreen::new);
        ParticleFactoryRegistry.getInstance().register(
                ChremasticsParticleTypes.COIN_SPARKLE.get(),
                CoinSparkleParticle.Provider::new
        );
        TooltipComponentCallback.EVENT.register(component -> component instanceof CoinBagTooltipComponent bag ? new CoinBagClientTooltipComponent(bag.value()) : null);
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (screen instanceof InventoryScreen) {
                Screens.getButtons(screen).add(CoinPurseOverlay.createButton(screen));
            }
        });

        ClientConfigFabric.bind();
        ModRegistry.register(ModEntry.builder("chremastics", Component.literal("Chremastics"))
                .clientConfig(
                        ConfigHolder.builder(ClientConfigFabric.SPEC)
                                .addBoolean(Component.literal("Special effects"), Component.literal("Whether particles and other visual effects appear in game"), ClientConfigFabric.SPECIAL_EFFECTS, true)
                                .addDouble(Component.literal("Particle chance"), Component.literal("Chance for a particle to appear each frame for coin item entities and coin piles"), ClientConfigFabric.PARTICLE_CHANCE, 0.02, 0d, 1d, 3)
                                .addIntField(Component.literal("Purse overlay x offset"), Component.literal("Horizontal offset of the purse overlay"), ClientConfigFabric.PURSE_OVERLAY_X_OFFSET, 0, -1000, 1000)
                                .addIntField(Component.literal("Purse overlay y offset"), Component.literal("Vertical offset of the purse overlay"), ClientConfigFabric.PURSE_OVERLAY_Y_OFFSET, 0, -1000, 1000)
                                .addIntField(Component.literal("Purse button overlay x offset"), Component.literal("Horizontal offset of the purse button"), ClientConfigFabric.PURSE_BUTTON_OVERLAY_X_OFFSET, 0, -1000, 1000)
                                .addIntField(Component.literal("Purse button overlay y offset"), Component.literal("Vertical offset of the purse button"), ClientConfigFabric.PURSE_BUTTON_OVERLAY_Y_OFFSET, 0, -1000, 1000)
                                .build()
                )
                .commonConfig(
                        ConfigHolder.builder(CommonConfigFabric.SPEC)
                                .addBoolean(Component.literal("Replace emeralds with coins"), Component.literal("Whether villagers use coins instead of emeralds in trades"), CommonConfigFabric.REPLACE_EMERALDS_WITH_COINS, true)
                                .addBoolean(Component.literal("Pay from purse"), Component.literal("Allows players to pay for merchant trades directly from their purse"), CommonConfigFabric.PAY_FROM_PURSE, false)
                                .addBoolean(Component.literal("Deposit trade rewards"), Component.literal("Automatically deposits currency received from merchant trades into the player's purse"), CommonConfigFabric.DEPOSIT_TRADE_REWARDS, false)
                                .addBoolean(Component.literal("Use coin bags for trades"), Component.literal("Allows merchants to use coin bags as trade rewards"), CommonConfigFabric.USE_BAGS_FOR_TRADES, false)
                                .addIntField(Component.literal("Emerald value"), Component.literal("How many copper coins one emerald is worth"), CommonConfigFabric.EMERALD_VALUE, 100, 1, 10000000)
                                .addBoolean(Component.literal("Use entity whitelist"), Component.literal("Whether only whitelisted entities can drop coins"), CommonConfigFabric.USE_COIN_ENTITY_WHITELIST, true)
                                .addEntityList(Component.literal("Coin entity whitelist"), Component.literal("Entities that can drop coins upon death"), CommonConfigFabric.COIN_ENTITIES, List.of())
                                .addEntityList(Component.literal("Coin entity blacklist"), Component.literal("Entities that can never drop coins upon death"), CommonConfigFabric.RESTRICTED_COIN_ENTITIES, List.of())
                                .addInt(Component.literal("Coin drop type"), Component.literal("0 - Based on entity health, 1 - Random drops, 2 - Disabled"), CommonConfigFabric.COIN_DROP_TYPE, 1, 0, 2)
                                .addDouble(Component.literal("Copper coin chance"), Component.literal("Chance for copper coins to appear in random currency rewards"), CommonConfigFabric.COPPER_COIN_CHANCE, 0.85d, 0d, 1d, 3)
                                .addInt(Component.literal("Minimum copper coins"), CommonConfigFabric.COPPER_COIN_MIN_AMOUNT, 1, 0, 99)
                                .addInt(Component.literal("Maximum copper coins"), CommonConfigFabric.COPPER_COIN_MAX_AMOUNT, 15, 0, 99)
                                .addDouble(Component.literal("Silver coin chance"), Component.literal("Chance for silver coins to appear in random currency rewards"), CommonConfigFabric.SILVER_COIN_CHANCE, 0.30d, 0d, 1d, 3)
                                .addInt(Component.literal("Minimum silver coins"), CommonConfigFabric.SILVER_COIN_MIN_AMOUNT, 1, 0, 99)
                                .addInt(Component.literal("Maximum silver coins"), CommonConfigFabric.SILVER_COIN_MAX_AMOUNT, 4, 0, 99)
                                .addDouble(Component.literal("Gold coin chance"), Component.literal("Chance for gold coins to appear in random currency rewards"), CommonConfigFabric.GOLD_COIN_CHANCE, 0.01d, 0d, 1d, 3)
                                .addInt(Component.literal("Minimum gold coins"), CommonConfigFabric.GOLD_COIN_MIN_AMOUNT, 1, 0, 99)
                                .addInt(Component.literal("Maximum gold coins"), CommonConfigFabric.GOLD_COIN_MAX_AMOUNT, 1, 0, 99)
                                .addDouble(Component.literal("Platinum coin chance"), Component.literal("Chance for platinum coins to appear in random currency rewards"), CommonConfigFabric.PLATINUM_COIN_CHANCE, 0d, 0d, 1d, 3)
                                .addInt(Component.literal("Minimum platinum coins"), CommonConfigFabric.PLATINUM_COIN_MIN_AMOUNT, 0, 0, 99)
                                .addInt(Component.literal("Maximum platinum coins"), CommonConfigFabric.PLATINUM_COIN_MAX_AMOUNT, 0, 0, 99)
                                .addBoolean(Component.literal("Drop coins on death"), Component.literal("Whether players lose a portion of their purse balance upon death"), CommonConfigFabric.DROP_COINS_ON_DEATH, true)
                                .addDouble(Component.literal("Coins lost on death"), Component.literal("Fraction of the player's purse balance lost upon death"), CommonConfigFabric.COINS_LOST_ON_DEATH, 0.5d, 0d, 1d, 3)
                                .addDouble(Component.literal("Coin bag spawn chance"), Component.literal("Chance for coin bags to generate in loot chests"), CommonConfigFabric.COIN_BAG_SPAWN_CHANCE, 0.05d, 0d, 1d, 3)
                                .addBoolean(Component.literal("Use coins for Waystones"), Component.literal("Whether teleporting using Waystones consumes currency"), CommonConfigFabric.USE_COINS_IN_WAYSTONES, false)
                                .addDouble(Component.literal("Waystones coins per block"), Component.literal("Currency cost per block of teleportation distance"), CommonConfigFabric.WAYSTONES_COINS_PER_BLOCK, 0.05d, 0d, 10d, 3)
                                .addIntField(Component.literal("Waystones dimension cost"), Component.literal("Currency cost for teleporting between dimensions"), CommonConfigFabric.WAYSTONES_COINS_FOR_DIMENSION, 50, 0, Integer.MAX_VALUE)
                                .build()
                )
                .featuredItemsAllFromModId()
                .build()
        );
    }
}
