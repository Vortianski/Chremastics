package xox.labvorty.chremastics.mixins;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.MerchantContainer;
import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.trading.Merchant;
import net.minecraft.world.item.trading.ItemCost;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.item.trading.MerchantOffer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.chremastics.data.currency.PlayerCoinPurse;
import xox.labvorty.chremastics.data.configs.CommonConfig;
import xox.labvorty.chremastics.items.CoinItem;
import xox.labvorty.chremastics.data.currency.PurseTradeHandler;
import xox.labvorty.chremastics.mixin_helpers.PurseMerchantContainer;
import xox.labvorty.chremastics.mixin_helpers.PurseMerchantMenu;

@Mixin(MerchantMenu.class)
public abstract class MerchantMenuMixin extends AbstractContainerMenu implements PurseMerchantMenu {
    @Shadow @Final private MerchantContainer tradeContainer;
    @Shadow @Final private Merchant trader;
    @Shadow public abstract boolean stillValid(Player player);
    @Shadow public abstract int getTraderLevel();
    @Unique private boolean chremastics$skipCoinAutofill;
    @Unique private DataSlot chremastics$purseMode;
    @Shadow private void playTradeSound() { throw new AssertionError(); }

    protected MerchantMenuMixin(MenuType<?> menuType, int containerId) {
        super(menuType, containerId);
    }

    @Inject(method = "<init>(ILnet/minecraft/world/entity/player/Inventory;Lnet/minecraft/world/item/trading/Merchant;)V", at = @At("RETURN"))
    private void chremastics$registerMode(int containerId, Inventory inventory, Merchant merchant, CallbackInfo ci) {
        chremastics$purseMode = addDataSlot(DataSlot.standalone());
        chremastics$refresh();
    }

    @Override
    public boolean chremastics$isEnabled() {
        return chremastics$purseMode != null && chremastics$purseMode.get() != 0;
    }

    @Override
    public void chremastics$refresh() {
        if (chremastics$purseMode != null && !trader.isClientSide()) {
            chremastics$purseMode.set((CommonConfig.PAY_FROM_PURSE.get() ? 1 : 0)
                    | (CommonConfig.DEPOSIT_TRADE_REWARDS.get() ? 2 : 0));
        }
        PurseMerchantContainer purseContainer = (PurseMerchantContainer) tradeContainer;
        if (trader.isClientSide() && chremastics$purseMode != null) {
            purseContainer.chremastics$setClientMode(chremastics$purseMode.get());
        }
        purseContainer.chremastics$refreshIfNeeded();
    }

    @Override
    public boolean chremastics$handleResultClick(ServerPlayer player, int button, ClickType clickType) {
        PurseMerchantContainer purseContainer = (PurseMerchantContainer) tradeContainer;
        boolean wasCustom = purseContainer.chremastics$getPayment() != null;
        // Refresh before handling stale client clicks or balance changes.
        if (wasCustom) tradeContainer.updateSellItem();
        else purseContainer.chremastics$refreshIfNeeded();
        PurseTradeHandler.Payment payment = purseContainer.chremastics$getPayment();
        if (payment == null && !wasCustom) return false;

        if (payment != null && trader.getTradingPlayer() == player && stillValid(player)) {
            if (clickType == ClickType.PICKUP && (button == 0 || button == 1)) {
                chremastics$execute(player, payment, false);
            } else if (clickType == ClickType.QUICK_MOVE && (button == 0 || button == 1)) {
                // Bound the loop even for modded merchants with unusually large stock.
                MerchantOffer originalOffer = payment.offer();
                for (int i = 0; i < 256; i++) {
                    payment = purseContainer.chremastics$getPayment();
                    if (payment == null || payment.offer() != originalOffer
                            || !chremastics$execute(player, payment, true)) break;
                }
            }
        }

        // Server is authoritative; correct any vanilla client-side prediction.
        int level = trader instanceof Villager villager ? villager.getVillagerData().getLevel() : getTraderLevel();
        player.sendMerchantOffers(containerId, trader.getOffers(), level,
                trader.getVillagerXp(), trader.showProgressBar(), trader.canRestock());
        sendAllDataToRemote();
        return true;
    }

    @Unique
    private boolean chremastics$execute(ServerPlayer player, PurseTradeHandler.Payment previous, boolean shift) {
        MerchantOffer offer = previous.offer();
        if (offer.isOutOfStock() || trader.getTradingPlayer() != player || !stillValid(player)) return false;
        ItemStack first = tradeContainer.getItem(0);
        ItemStack second = tradeContainer.getItem(1);
        PurseTradeHandler.Payment payment = PurseTradeHandler.findPayment(offer, first, second, player, true);
        if (payment == null || !payment.isCustom() || !payment.canAfford(player)) return false;

        ItemStack result = offer.assemble();
        if (result.isEmpty()) return false;
        if (payment.reward() == 0) {
            if (shift) {
                if (!chremastics$hasInventorySpace(result)) return false;
            } else {
                ItemStack carried = getCarried();
                if (!carried.isEmpty() && (!ItemStack.isSameItemSameComponents(carried, result)
                        || result.getCount() > carried.getMaxStackSize() - carried.getCount())) return false;
            }
        }

        // Validate and consume on detached copies before committing the transaction.
        ItemStack realA = (payment.firstSlot() == 0 ? first : second).copy();
        ItemStack realB = (payment.firstSlot() == 0 ? second : first).copy();
        ItemStack validationA = payment.purseA() ? offer.getCostA().copy() : realA;
        ItemStack validationB = payment.purseB() ? offer.getCostB().copy() : realB;
        if (!offer.take(validationA, validationB)) return false;

        long balance = PlayerCoinPurse.getBalance(player);
        if (balance < payment.cost() || payment.reward() > Long.MAX_VALUE - (balance - payment.cost())) return false;
        PlayerCoinPurse.setBalance(player, balance - payment.cost() + payment.reward());
        tradeContainer.setItem(payment.firstSlot(), realA);
        tradeContainer.setItem(1 - payment.firstSlot(), realB);

        // Use the merchant's normal trade callbacks for stock, XP, reputation and criteria.
        trader.notifyTrade(offer);
        player.awardStat(Stats.TRADED_WITH_VILLAGER);
        trader.overrideXp(trader.getVillagerXp() + offer.getXp());
        result.onCraftedBy(player.level(), player, result.getCount());
        if (payment.reward() == 0) {
            if (shift) {
                moveItemStackTo(result, 3, 39, true);
                // Defensive fallback for inventories modified by other mods during a callback.
                if (!result.isEmpty()) player.drop(result, false);
            } else if (getCarried().isEmpty()) {
                setCarried(result);
            } else {
                getCarried().grow(result.getCount());
            }
        }
        if (trader instanceof Entity) playTradeSound();
        tradeContainer.updateSellItem();
        return true;
    }

    @Unique
    private boolean chremastics$hasInventorySpace(ItemStack result) {
        int remaining = result.getCount();
        for (int i = 3; i < Math.min(39, slots.size()); i++) {
            Slot slot = slots.get(i);
            ItemStack stack = slot.getItem();
            if (!slot.mayPlace(result)) continue;
            if (stack.isEmpty() || ItemStack.isSameItemSameComponents(stack, result)) {
                remaining -= Math.max(0, Math.min(slot.getMaxStackSize(result), result.getMaxStackSize()) - stack.getCount());
                if (remaining <= 0) return true;
            }
        }
        return false;
    }

    @Inject(method = "tryMoveItems", at = @At("HEAD"))
    private void chremastics$beginAutofill(int selected, CallbackInfo ci) {
        chremastics$skipCoinAutofill = false;
        chremastics$refresh();
        Player player = trader.getTradingPlayer();
        if (!chremastics$payEnabled() || player == null
                || selected < 0 || selected >= trader.getOffers().size()) return;
        MerchantOffer offer = trader.getOffers().get(selected);
        long cost = chremastics$coinValue(offer.getCostA()) + chremastics$coinValue(offer.getCostB());
        chremastics$skipCoinAutofill = cost > 0 && PlayerCoinPurse.getBalance(player) >= cost;
    }

    @Inject(method = "tryMoveItems", at = @At("RETURN"))
    private void chremastics$endAutofill(int selected, CallbackInfo ci) {
        chremastics$skipCoinAutofill = false;
        if (chremastics$payEnabled()) {
            tradeContainer.updateSellItem();
            if (!trader.isClientSide()) broadcastFullState();
        }
    }

    @Inject(method = "moveFromInventoryToPaymentSlot", at = @At("HEAD"), cancellable = true)
    private void chremastics$skipCoinAutofill(int index, ItemCost cost, CallbackInfo ci) {
        if (chremastics$skipCoinAutofill && cost.itemStack().getItem() instanceof CoinItem) ci.cancel();
    }

    @Unique
    private boolean chremastics$payEnabled() {
        return trader.isClientSide() ? chremastics$purseMode != null && (chremastics$purseMode.get() & 1) != 0 : CommonConfig.PAY_FROM_PURSE.get();
    }

    @Override
    public boolean chremastics$isCustomResult() {
        return ((PurseMerchantContainer) tradeContainer).chremastics$getPayment() != null;
    }

    @Unique
    private long chremastics$coinValue(ItemStack stack) {
        return stack.getItem() instanceof CoinItem coin
                ? (long) coin.getCurrency().getValue() * stack.getCount() : 0L;
    }

    @Inject(method = "quickMoveStack", at = @At("HEAD"), cancellable = true)
    private void chremastics$guardDirectQuickMove(Player player, int index, CallbackInfoReturnable<ItemStack> cir) {
        if (index == 2 && player instanceof ServerPlayer
                && ((PurseMerchantContainer) tradeContainer).chremastics$getPayment() != null) {
            cir.setReturnValue(ItemStack.EMPTY);
        }
    }
}
