package xox.labvorty.chremastics.data.configs;

import java.util.List;

public class CommonConfig {
    public static final ConfigValue<Boolean> USE_COIN_ENTITY_WHITELIST = ConfigValue.bool("useCoinEntityWhitelist", true);
    public static final ConfigValue<List<? extends String>> COIN_ENTITIES = ConfigValue.strings("coinEntities");
    public static final ConfigValue<List<? extends String>> RESTRICTED_COIN_ENTITIES = ConfigValue.strings("restrictedCoinEntities");
    public static final ConfigValue<Boolean> REPLACE_EMERALDS_WITH_COINS = ConfigValue.bool("replaceEmeralds", true);
    public static final ConfigValue<Boolean> PAY_FROM_PURSE = ConfigValue.bool("payFromPurse", false);
    public static final ConfigValue<Boolean> DEPOSIT_TRADE_REWARDS = ConfigValue.bool("depositTradeRewards", false);
    public static final ConfigValue<Boolean> USE_BAGS_FOR_TRADES = ConfigValue.bool("useCoinBags", false);
    public static final ConfigValue<Integer> EMERALD_VALUE = ConfigValue.number("emeraldValue", 100, 1, 10000000);
    public static final ConfigValue<Integer> COIN_DROP_TYPE = ConfigValue.number("coinDropType", 1, 0, 2);
    public static final ConfigValue<Double> COPPER_COIN_CHANCE = ConfigValue.number("copperCoinChance", 0.85d, 0, 1);
    public static final ConfigValue<Integer> COPPER_COIN_MIN_AMOUNT = ConfigValue.number("copperCoinMinAmount", 1, 0, 99);
    public static final ConfigValue<Integer> COPPER_COIN_MAX_AMOUNT = ConfigValue.number("copperCoinMaxAmount", 15, 0, 99);
    public static final ConfigValue<Double> SILVER_COIN_CHANCE = ConfigValue.number("silverCoinChance", 0.30d, 0, 1);
    public static final ConfigValue<Integer> SILVER_COIN_MIN_AMOUNT = ConfigValue.number("silverCoinMinAmount", 1, 0, 99);
    public static final ConfigValue<Integer> SILVER_COIN_MAX_AMOUNT = ConfigValue.number("silverCoinMaxAmount", 4, 0, 99);
    public static final ConfigValue<Double> GOLD_COIN_CHANCE = ConfigValue.number("goldCoinChance", 0.01d, 0, 1);
    public static final ConfigValue<Integer> GOLD_COIN_MIN_AMOUNT = ConfigValue.number("goldCoinMinAmount", 1, 0, 99);
    public static final ConfigValue<Integer> GOLD_COIN_MAX_AMOUNT = ConfigValue.number("goldCoinMaxAmount", 1, 0, 99);
    public static final ConfigValue<Double> PLATINUM_COIN_CHANCE = ConfigValue.number("platinumCoinChance", 0d, 0, 1);
    public static final ConfigValue<Integer> PLATINUM_COIN_MIN_AMOUNT = ConfigValue.number("platinumCoinMinAmount", 0, 0, 99);
    public static final ConfigValue<Integer> PLATINUM_COIN_MAX_AMOUNT = ConfigValue.number("platinumCoinMaxAmount", 0, 0, 99);
    public static final ConfigValue<Boolean> DROP_COINS_ON_DEATH = ConfigValue.bool("dropCoins", true);
    public static final ConfigValue<Double> COINS_LOST_ON_DEATH = ConfigValue.number("coinsLostOnDeath", 0.5, 0, 1);
    public static final ConfigValue<Double> COIN_BAG_SPAWN_CHANCE = ConfigValue.number("coinBagSpawnChance", 0.05, 0, 1);
    public static final ConfigValue<Boolean> USE_COINS_IN_WAYSTONES = ConfigValue.bool("coinsInWaystones", false);
    public static final ConfigValue<Double> WAYSTONES_COINS_PER_BLOCK = ConfigValue.number("coinPerBlockWaystone", 0.05, 0, 10);
    public static final ConfigValue<Integer> WAYSTONES_COINS_FOR_DIMENSION = ConfigValue.number("coinsPerDimensionWaystone", 50, 0, Integer.MAX_VALUE);

    public static final List<ConfigValue<?>> VALUES = List.of(USE_COIN_ENTITY_WHITELIST, COIN_ENTITIES, RESTRICTED_COIN_ENTITIES, REPLACE_EMERALDS_WITH_COINS, PAY_FROM_PURSE, DEPOSIT_TRADE_REWARDS, USE_BAGS_FOR_TRADES, EMERALD_VALUE, COIN_DROP_TYPE, COPPER_COIN_CHANCE, COPPER_COIN_MIN_AMOUNT, COPPER_COIN_MAX_AMOUNT, SILVER_COIN_CHANCE, SILVER_COIN_MIN_AMOUNT, SILVER_COIN_MAX_AMOUNT, GOLD_COIN_CHANCE, GOLD_COIN_MIN_AMOUNT, GOLD_COIN_MAX_AMOUNT, PLATINUM_COIN_CHANCE, PLATINUM_COIN_MIN_AMOUNT, PLATINUM_COIN_MAX_AMOUNT, DROP_COINS_ON_DEATH, COINS_LOST_ON_DEATH, COIN_BAG_SPAWN_CHANCE, USE_COINS_IN_WAYSTONES, WAYSTONES_COINS_PER_BLOCK, WAYSTONES_COINS_FOR_DIMENSION);
}
