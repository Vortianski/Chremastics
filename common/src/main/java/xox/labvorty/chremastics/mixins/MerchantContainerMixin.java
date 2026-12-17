package xox.labvorty.chremastics.mixins;

import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MerchantContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.Merchant;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.chremastics.data.configs.CommonConfig;
import xox.labvorty.chremastics.data.currency.PlayerCoinPurse;
import xox.labvorty.chremastics.data.currency.PurseTradeHandler;
import xox.labvorty.chremastics.mixin_helpers.PurseMerchantContainer;

@Mixin(MerchantContainer.class)
public abstract class MerchantContainerMixin implements PurseMerchantContainer {
    @Shadow @Final private Merchant merchant;
    @Shadow @Final private NonNullList<ItemStack> itemStacks;
    @Shadow private MerchantOffer activeOffer;
    @Shadow private int selectionHint;
    @Shadow private int futureXp;
    @Shadow public abstract void updateSellItem();

    @Unique private PurseTradeHandler.Payment chremastics$payment;
    @Unique private long chremastics$lastBalance = Long.MIN_VALUE;
    @Unique private boolean chremastics$lastPay;
    @Unique private boolean chremastics$lastDeposit;
    @Unique private int chremastics$clientMode;

    @Inject(method = "updateSellItem", at = @At("RETURN"))
    private void chremastics$updateResult(CallbackInfo ci) {
        chremastics$payment = null;
        Player player = merchant.getTradingPlayer();
        if (player == null) return;

        chremastics$lastBalance = PlayerCoinPurse.getBalance(player);
        chremastics$lastPay = chremastics$payEnabled();
        chremastics$lastDeposit = chremastics$depositEnabled();
        if (!chremastics$lastPay && !chremastics$lastDeposit) return;

        ItemStack first = itemStacks.get(0);
        ItemStack second = itemStacks.get(1);
        if (!itemStacks.get(2).isEmpty()) {
            // Vanilla selected a valid physical trade. Only intercept currency deposits.
            PurseTradeHandler.Payment payment = PurseTradeHandler.findPayment(activeOffer, first, second, player, false, chremastics$lastDeposit);
            if (payment != null && payment.isCustom()) chremastics$payment = payment;
            return;
        }

        MerchantOffers offers = merchant.getOffers();
        if (selectionHint < 0 || selectionHint >= offers.size()) return;
        MerchantOffer offer = offers.get(selectionHint);
        PurseTradeHandler.Payment payment = PurseTradeHandler.findPayment(offer, first, second, player, chremastics$lastPay, chremastics$lastDeposit);
        if (payment == null || payment.cost() == 0) return;

        chremastics$payment = payment;
        activeOffer = offer;
        futureXp = offer.getXp();
        itemStacks.set(2, offer.assemble());
        merchant.notifyTradeUpdated(itemStacks.get(2));
    }

    @Override
    public PurseTradeHandler.Payment chremastics$getPayment() {
        return chremastics$payment;
    }

    @Override
    public void chremastics$refreshIfNeeded() {
        Player player = merchant.getTradingPlayer();
        if (player != null
                && (chremastics$lastBalance != PlayerCoinPurse.getBalance(player)
                || chremastics$lastPay != chremastics$payEnabled()
                || chremastics$lastDeposit != chremastics$depositEnabled())) {
            updateSellItem();
        }
    }
    @Override
    public void chremastics$setClientMode(int mode) {
        if (merchant.isClientSide()) {
            chremastics$clientMode = mode;
            chremastics$refreshIfNeeded();
        }
    }

    @Unique
    private boolean chremastics$payEnabled() {
        return merchant.isClientSide() ? (chremastics$clientMode & 1) != 0 : CommonConfig.PAY_FROM_PURSE.get();
    }

    @Unique
    private boolean chremastics$depositEnabled() {
        return merchant.isClientSide() ? (chremastics$clientMode & 2) != 0 : CommonConfig.DEPOSIT_TRADE_REWARDS.get();
    }
}
