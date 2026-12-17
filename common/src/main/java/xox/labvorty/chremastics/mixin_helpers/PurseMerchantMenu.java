package xox.labvorty.chremastics.mixin_helpers;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.ClickType;

public interface PurseMerchantMenu {
    boolean chremastics$handleResultClick(ServerPlayer player, int button, ClickType clickType);
    void chremastics$refresh();
    boolean chremastics$isEnabled();
    boolean chremastics$isCustomResult();
}
