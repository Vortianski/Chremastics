package xox.labvorty.chremastics.mixins;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ClickType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xox.labvorty.chremastics.mixin_helpers.PurseMerchantMenu;

@Mixin(AbstractContainerMenu.class)
public abstract class AbstractContainerMenuMixin {
    @Inject(method = "clicked", at = @At("HEAD"), cancellable = true)
    private void chremastics$click(int slotId, int button, ClickType clickType, Player player, CallbackInfo ci) {
        if (slotId != 2 || !((Object) this instanceof PurseMerchantMenu merchantMenu)) return;
        if (player instanceof ServerPlayer serverPlayer) {
            if (merchantMenu.chremastics$handleResultClick(serverPlayer, button, clickType)) ci.cancel();
        } else if (player.level().isClientSide && merchantMenu.chremastics$isCustomResult()) {
            // Client still sends the click packet; skip vanilla local item/coin consumption.
            ci.cancel();
        }
    }

    @Inject(method = "broadcastChanges", at = @At("HEAD"))
    private void chremastics$refresh(CallbackInfo ci) {
        if ((Object) this instanceof PurseMerchantMenu merchantMenu) merchantMenu.chremastics$refresh();
    }
}
