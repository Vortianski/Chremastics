package xox.labvorty.chremastics.data.currency;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.MerchantOffer;
import xox.labvorty.chremastics.data.configs.CommonConfig;
import xox.labvorty.chremastics.init.ChremasticsDataComponents;
import xox.labvorty.chremastics.items.CoinBagItem;
import xox.labvorty.chremastics.items.CoinItem;

public final class PurseTradeHandler {
    private PurseTradeHandler() {}

    public record Payment(MerchantOffer offer, int firstSlot, boolean purseA,
                          boolean purseB, long cost, long reward) {
        public boolean isCustom() {
            return cost > 0 || reward > 0;
        }

        public boolean canAfford(Player player) {
            long balance = PlayerCoinPurse.getBalance(player);
            return balance >= cost && reward <= Long.MAX_VALUE - (balance - cost);
        }
    }

    public static Payment findPayment(MerchantOffer offer, ItemStack first,
                                      ItemStack second, Player player,
                                      boolean allowPurse) {
        return findPayment(offer, first, second, player, allowPurse && CommonConfig.PAY_FROM_PURSE.get(), CommonConfig.DEPOSIT_TRADE_REWARDS.get());
    }

    public static Payment findPayment(MerchantOffer offer, ItemStack first,
                                      ItemStack second, Player player,
                                      boolean allowPurse, boolean depositRewards) {
        if (offer == null || offer.isOutOfStock()) return null;

        // Always prefer an entirely physical payment, in either slot order.
        Payment payment = match(offer, first, second, 0, player, false, depositRewards);
        if (payment == null) payment = match(offer, second, first, 1, player, false, depositRewards);
        if (payment != null || !allowPurse) return payment;

        payment = match(offer, first, second, 0, player, true, depositRewards);
        return payment != null ? payment : match(offer, second, first, 1, player, true, depositRewards);
    }

    private static Payment match(MerchantOffer offer, ItemStack first, ItemStack second,
                                 int firstSlot, Player player, boolean virtual, boolean depositRewards) {
        ItemStack costA = offer.getCostA();
        ItemStack costB = offer.getCostB();
        boolean purseA = virtual && first.isEmpty() && costA.getItem() instanceof CoinItem;
        boolean purseB = virtual && second.isEmpty() && costB.getItem() instanceof CoinItem;
        if (virtual && !purseA && !purseB) return null;

        // These copies are used ONLY for validation. Never put them into a container.
        ItemStack validationA = purseA ? costA.copy() : first;
        ItemStack validationB = purseB ? costB.copy() : second;
        if (!offer.satisfiedBy(validationA, validationB)) return null;

        long cost = (purseA ? coinValue(costA) : 0) + (purseB ? coinValue(costB) : 0);
        long reward = depositRewards ? rewardValue(offer.getResult()) : 0;
        Payment payment = new Payment(offer, firstSlot, purseA, purseB, cost, reward);
        return payment.canAfford(player) ? payment : null;
    }

    private static long coinValue(ItemStack stack) {
        return stack.getItem() instanceof CoinItem coin
                ? (long) coin.getCurrency().getValue() * stack.getCount() : 0L;
    }

    private static long rewardValue(ItemStack stack) {
        if (stack.getItem() instanceof CoinBagItem) {
            long value = stack.getOrDefault(ChremasticsDataComponents.VALUE.get(), 0L);
            if (value <= 0 || stack.isEmpty() || value > Long.MAX_VALUE / stack.getCount()) return 0L;
            return value * stack.getCount();
        }
        return coinValue(stack);
    }
}
