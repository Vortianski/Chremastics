package xox.labvorty.chremastics.fabric.data.configs;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.chremastics.data.configs.CommonConfig;
import xox.labvorty.vortylib.data.config.fabric.ModConfigSpec;

import java.util.List;

public class CommonConfigFabric {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.ConfigValue<Boolean> USE_COIN_ENTITY_WHITELIST = BUILDER
            .comment("If true, only entities listed in coinEntities can drop coins.")
            .define("useCoinEntityWhitelist", true);

    public static final ModConfigSpec.ConfigValue<List<? extends String>> COIN_ENTITIES = BUILDER
            .comment("Entities that drop coins after death")
            .defineList(
                    "coinEntities",
                    List.of(),
                    CommonConfigFabric::validateEntityName
            );

    public static final ModConfigSpec.ConfigValue<List<? extends String>> RESTRICTED_COIN_ENTITIES = BUILDER
            .comment("Entities that will never drop coins after death")
            .defineList(
                    "restrictedCoinEntities",
                    List.of(),
                    CommonConfigFabric::validateEntityName
            );

    public static final ModConfigSpec.ConfigValue<Boolean> REPLACE_EMERALDS_WITH_COINS = BUILDER
            .comment("Whether coins are used instead of emeralds in trades")
            .define(
                    "replaceEmeralds",
                    true
            );

    public static final ModConfigSpec.ConfigValue<Boolean> PAY_FROM_PURSE = BUILDER
            .comment("Allow merchant trades to use the player purse instead of physical coins")
            .define("payFromPurse", false);

    public static final ModConfigSpec.ConfigValue<Boolean> DEPOSIT_TRADE_REWARDS = BUILDER
            .comment("Deposit merchant coin and coin bag rewards directly into the player purse")
            .define("depositTradeRewards", false);

    public static final ModConfigSpec.ConfigValue<Boolean> USE_BAGS_FOR_TRADES = BUILDER
            .comment("Whether villagers use coin bags as trade outputs. Coin bags can store larger and more precise currency values")
            .define(
                    "useCoinBags",
                    false
            );

    public static final ModConfigSpec.ConfigValue<Integer> EMERALD_VALUE = BUILDER
            .comment("How much copper coins 1 emerald is worth")
            .defineInRange(
                    "emeraldValue",
                    100,
                    1,
                    10000000
            );

    public static final ModConfigSpec.ConfigValue<Integer> COIN_DROP_TYPE = BUILDER
            .comment("Coin drop type, where: 0 - determine value from health, 1 - randomly determine using chance values, 2 - don't drop")
            .defineInRange(
                    "coinDropType",
                    1,
                    0,
                    2
            );

    public static final ModConfigSpec.ConfigValue<Double> COPPER_COIN_CHANCE = BUILDER
            .comment("Chance for copper coins to appear in coin bags, and when coinDropType is 1 drop from entities")
            .defineInRange(
                    "copperCoinChance",
                    0.85d,
                    0d,
                    1d
            );

    public static final ModConfigSpec.ConfigValue<Integer> COPPER_COIN_MIN_AMOUNT = BUILDER
            .comment("Minimum number of copper coins in coin bags or random entity drops")
            .defineInRange(
                    "copperCoinMinAmount",
                    1,
                    0,
                    99
            );

    public static final ModConfigSpec.ConfigValue<Integer> COPPER_COIN_MAX_AMOUNT = BUILDER
            .comment("Maximum number of copper coins in coin bags or random entity drops")
            .defineInRange(
                    "copperCoinMaxAmount",
                    15,
                    0,
                    99
            );

    public static final ModConfigSpec.ConfigValue<Double> SILVER_COIN_CHANCE = BUILDER
            .comment("Chance for silver coins to appear in coin bags, and when coinDropType is 1 drop from entities")
            .defineInRange(
                    "silverCoinChance",
                    0.30d,
                    0d,
                    1d
            );

    public static final ModConfigSpec.ConfigValue<Integer> SILVER_COIN_MIN_AMOUNT = BUILDER
            .comment("Minimum number of silver coins in coin bags or random entity drops")
            .defineInRange(
                    "silverCoinMinAmount",
                    1,
                    0,
                    99
            );

    public static final ModConfigSpec.ConfigValue<Integer> SILVER_COIN_MAX_AMOUNT = BUILDER
            .comment("Maximum number of silver coins in coin bags or random entity drops")
            .defineInRange(
                    "silverCoinMaxAmount",
                    4,
                    0,
                    99
            );

    public static final ModConfigSpec.ConfigValue<Double> GOLD_COIN_CHANCE = BUILDER
            .comment("Chance for gold coins to appear in coin bags, and when coinDropType is 1 drop from entities")
            .defineInRange(
                    "goldCoinChance",
                    0.01d,
                    0d,
                    1d
            );

    public static final ModConfigSpec.ConfigValue<Integer> GOLD_COIN_MIN_AMOUNT = BUILDER
            .comment("Minimum number of gold coins in coin bags or random entity drops")
            .defineInRange(
                    "goldCoinMinAmount",
                    1,
                    0,
                    99
            );

    public static final ModConfigSpec.ConfigValue<Integer> GOLD_COIN_MAX_AMOUNT = BUILDER
            .comment("Maximum number of gold coins in coin bags or random entity drops")
            .defineInRange(
                    "goldCoinMaxAmount",
                    1,
                    0,
                    99
            );

    public static final ModConfigSpec.ConfigValue<Double> PLATINUM_COIN_CHANCE = BUILDER
            .comment("Chance for platinum coins to appear in coin bags, and when coinDropType is 1 drop from entities")
            .defineInRange(
                    "platinumCoinChance",
                    0d,
                    0,
                    1
            );

    public static final ModConfigSpec.ConfigValue<Integer> PLATINUM_COIN_MIN_AMOUNT = BUILDER
            .comment("Minimum number of platinum coins in coin bags or random entity drops")
            .defineInRange(
                    "platinumCoinMinAmount",
                    0,
                    0,
                    99
            );

    public static final ModConfigSpec.ConfigValue<Integer> PLATINUM_COIN_MAX_AMOUNT = BUILDER
            .comment("Maximum number of platinum coins in coin bags or random entity drops")
            .defineInRange(
                    "platinumCoinMaxAmount",
                    0,
                    0,
                    99
            );



    public static final ModConfigSpec.ConfigValue<Boolean> DROP_COINS_ON_DEATH = BUILDER
            .comment("Whether player loses coins after death")
            .define(
                    "dropCoins",
                    true
            );

    public static final ModConfigSpec.ConfigValue<Double> COINS_LOST_ON_DEATH = BUILDER
            .comment("Percentage of coins lost on death")
            .defineInRange(
                    "coinsLostOnDeath",
                    0.5,
                    0d,
                    1d
            );

    public static final ModConfigSpec.ConfigValue<Double> COIN_BAG_SPAWN_CHANCE = BUILDER
            .comment("How frequently coin bag spawns in chests")
            .defineInRange(
                    "coinBagSpawnChance",
                    0.05,
                    0d,
                    1d
            );


    public static final ModConfigSpec.ConfigValue<Boolean> USE_COINS_IN_WAYSTONES = BUILDER
            .comment("Whether coins are consumed on each Waystone use")
            .define(
                    "coinsInWaystones",
                    false
            );

    public static final ModConfigSpec.ConfigValue<Double> WAYSTONES_COINS_PER_BLOCK = BUILDER
            .comment("Coin spent per block of distance when teleporting using Waystone")
            .defineInRange(
                    "coinPerBlockWaystone",
                    0.05,
                    0,
                    10
            );

    public static final ModConfigSpec.ConfigValue<Integer> WAYSTONES_COINS_FOR_DIMENSION = BUILDER
            .comment("Coins spent for teleporting in another dimension using Waystone")
            .defineInRange(
                    "coinsPerDimensionWaystone",
                    50,
                    0,
                    Integer.MAX_VALUE
            );

    public static final ModConfigSpec SPEC = BUILDER.build("chremastics", "chremastics-common.toml");

    private static boolean validateEntityName(final Object obj) {
        if (!(obj instanceof String entityName)) return false;

        if (entityName.isBlank()) return false;

        ResourceLocation rl;
        try {
            rl = ResourceLocation.parse(entityName);
        } catch (Exception e) {
            return false;
        }

        return BuiltInRegistries.ENTITY_TYPE.containsKey(rl);
    }

    public static void bind() {
        CommonConfig.USE_COIN_ENTITY_WHITELIST.bind(USE_COIN_ENTITY_WHITELIST::get);
        CommonConfig.COIN_ENTITIES.bind(COIN_ENTITIES::get);
        CommonConfig.RESTRICTED_COIN_ENTITIES.bind(RESTRICTED_COIN_ENTITIES::get);
        CommonConfig.REPLACE_EMERALDS_WITH_COINS.bind(REPLACE_EMERALDS_WITH_COINS::get);
        CommonConfig.PAY_FROM_PURSE.bind(PAY_FROM_PURSE::get);
        CommonConfig.DEPOSIT_TRADE_REWARDS.bind(DEPOSIT_TRADE_REWARDS::get);
        CommonConfig.USE_BAGS_FOR_TRADES.bind(USE_BAGS_FOR_TRADES::get);
        CommonConfig.EMERALD_VALUE.bind(EMERALD_VALUE::get);
        CommonConfig.COIN_DROP_TYPE.bind(COIN_DROP_TYPE::get);
        CommonConfig.COPPER_COIN_CHANCE.bind(COPPER_COIN_CHANCE::get);
        CommonConfig.COPPER_COIN_MIN_AMOUNT.bind(COPPER_COIN_MIN_AMOUNT::get);
        CommonConfig.COPPER_COIN_MAX_AMOUNT.bind(COPPER_COIN_MAX_AMOUNT::get);
        CommonConfig.SILVER_COIN_CHANCE.bind(SILVER_COIN_CHANCE::get);
        CommonConfig.SILVER_COIN_MIN_AMOUNT.bind(SILVER_COIN_MIN_AMOUNT::get);
        CommonConfig.SILVER_COIN_MAX_AMOUNT.bind(SILVER_COIN_MAX_AMOUNT::get);
        CommonConfig.GOLD_COIN_CHANCE.bind(GOLD_COIN_CHANCE::get);
        CommonConfig.GOLD_COIN_MIN_AMOUNT.bind(GOLD_COIN_MIN_AMOUNT::get);
        CommonConfig.GOLD_COIN_MAX_AMOUNT.bind(GOLD_COIN_MAX_AMOUNT::get);
        CommonConfig.PLATINUM_COIN_CHANCE.bind(PLATINUM_COIN_CHANCE::get);
        CommonConfig.PLATINUM_COIN_MIN_AMOUNT.bind(PLATINUM_COIN_MIN_AMOUNT::get);
        CommonConfig.PLATINUM_COIN_MAX_AMOUNT.bind(PLATINUM_COIN_MAX_AMOUNT::get);
        CommonConfig.DROP_COINS_ON_DEATH.bind(DROP_COINS_ON_DEATH::get);
        CommonConfig.COINS_LOST_ON_DEATH.bind(COINS_LOST_ON_DEATH::get);
        CommonConfig.COIN_BAG_SPAWN_CHANCE.bind(COIN_BAG_SPAWN_CHANCE::get);
        CommonConfig.USE_COINS_IN_WAYSTONES.bind(USE_COINS_IN_WAYSTONES::get);
        CommonConfig.WAYSTONES_COINS_PER_BLOCK.bind(WAYSTONES_COINS_PER_BLOCK::get);
        CommonConfig.WAYSTONES_COINS_FOR_DIMENSION.bind(WAYSTONES_COINS_FOR_DIMENSION::get);
    }
}
