package xox.labvorty.chremastics.mixins;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MerchantResultSlot;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xox.labvorty.chremastics.mixin_helpers.PurseMerchantContainer;

@Mixin(Slot.class)
public abstract class SlotMixin {
    @Shadow @Final public Container container;

    @Inject(method = "mayPickup", at = @At("HEAD"), cancellable = true)
    private void chremastics$guardResult(Player player, CallbackInfoReturnable<Boolean> cir) {
        if ((Object) this instanceof MerchantResultSlot && player instanceof ServerPlayer
                && container instanceof PurseMerchantContainer purse
                && purse.chremastics$getPayment() != null) cir.setReturnValue(false);
    }
}
