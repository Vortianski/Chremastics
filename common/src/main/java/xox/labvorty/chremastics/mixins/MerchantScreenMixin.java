package xox.labvorty.chremastics.mixins;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MerchantMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.chremastics.data.currency.Currency;
import xox.labvorty.chremastics.data.currency.CurrencyHandlers;
import xox.labvorty.chremastics.data.currency.PlayerCoinPurse;
import xox.labvorty.chremastics.mixin_helpers.PurseMerchantMenu;

import java.util.Arrays;

@Mixin(MerchantScreen.class)
public abstract class MerchantScreenMixin extends AbstractContainerScreen<MerchantMenu> {
    protected MerchantScreenMixin(
            MerchantMenu menu,
            Inventory inventory,
            Component title
    ) {
        super(menu, inventory, title);
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void chremastics$refreshPurse(
            GuiGraphics graphics,
            int mouseX,
            int mouseY,
            float partialTick,
            CallbackInfo ci
    ) {
        ((PurseMerchantMenu) menu).chremastics$refresh();
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void chremastics$renderPurse(
            GuiGraphics graphics,
            int mouseX,
            int mouseY,
            float partialTick,
            CallbackInfo ci
    ) {
        if (minecraft == null || minecraft.player == null) return;

        if (!((PurseMerchantMenu) menu).chremastics$isEnabled()) return;

        Currency[] tiers = Currency.values().clone();

        Arrays.sort(
                tiers,
                (a, b) -> Integer.compare(b.getValue(), a.getValue())
        );

        long remaining = Math.max(
                0L,
                PlayerCoinPurse.getBalance(minecraft.player)
        );

        long[] counts = new long[tiers.length];
        int totalWidth = 0;
        int spacing = 8;

        for (int i = 0; i < tiers.length; i++) {
            Currency tier = tiers[i];

            if (tier.getValue() <= 0) continue;

            counts[i] = remaining / tier.getValue();
            remaining %= tier.getValue();

            totalWidth += 18 + font.width("x" + counts[i]) + spacing;
        }

        totalWidth -= spacing;

        int x = leftPos + (imageWidth - totalWidth) / 2;
        int y = topPos + imageHeight + 4;

        if (y + 16 > height) return;

        for (int i = 0; i < tiers.length; i++) {
            Currency tier = tiers[i];

            if (tier.getValue() <= 0) continue;

            String amount = "x" + counts[i];

            graphics.renderItem(
                    CurrencyHandlers.getCoinFromCurrency(tier)
                            .getDefaultInstance(),
                    x,
                    y
            );

            graphics.drawString(
                    font,
                    amount,
                    x + 18,
                    y + 4,
                    0xFFFFFF,
                    true
            );

            x += 18 + font.width(amount) + spacing;
        }
    }
}