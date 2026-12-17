package xox.labvorty.chremastics.data.currency;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import xox.labvorty.chremastics.init.ChremasticsAttachments;

public class PlayerCoinPurse {
    public static void add(ServerPlayer serverPlayer, long amount) {
        if (amount <= 0) return;

        addBalance(serverPlayer, amount);
    }

    public static long getBalance(Player player) {
        return ChremasticsAttachments.COIN_BALANCE.get(player);
    }

    public static void addBalance(ServerPlayer player, long amount) {
        if (amount <= 0) return;
        ChremasticsAttachments.COIN_BALANCE.modify(player, balance -> balance > Long.MAX_VALUE - amount ? Long.MAX_VALUE : balance + amount);
    }

    public static void setBalance(ServerPlayer player, long amount) {
        ChremasticsAttachments.COIN_BALANCE.set(
                player,
                Math.max(0L, amount)
        );
    }

    public static boolean tryRemoveBalance(ServerPlayer player, long amount) {
        if (amount <= 0) return false;
        long current = getBalance(player);
        if (current < amount) return false;
        ChremasticsAttachments.COIN_BALANCE.set(player, current - amount);

        return true;
    }
}