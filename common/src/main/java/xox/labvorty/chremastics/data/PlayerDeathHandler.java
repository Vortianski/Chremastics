package xox.labvorty.chremastics.data;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.apache.commons.lang3.tuple.Pair;
import xox.labvorty.chremastics.data.configs.CommonConfig;
import xox.labvorty.chremastics.data.currency.CurrencyHandlers;
import xox.labvorty.chremastics.init.ChremasticsAttachments;
import xox.labvorty.chremastics.init.ChremasticsCommand;
import xox.labvorty.chremastics.init.ChremasticsDataComponents;
import xox.labvorty.chremastics.init.ChremasticsItems;

import java.util.List;

public class PlayerDeathHandler {
    public static void onDeath(LivingEntity livingEntity) {

        if (livingEntity instanceof ServerPlayer player
                && CommonConfig.DROP_COINS_ON_DEATH.get()) {

            double lossPercentage = CommonConfig.COINS_LOST_ON_DEATH.get();

            long value = ChremasticsAttachments.COIN_BALANCE.get(player);

            long lostValue = (long) Math.ceil(value * lossPercentage);

            ChremasticsAttachments.COIN_BALANCE.set(
                    player,
                    Math.max(0L, value - lostValue)
            );

            if (lostValue <= 0)
                return;

            Pair<List<ItemStack>, Long> result =
                    CurrencyHandlers.getStacksFromValueLimited(
                            lostValue,
                            CurrencyHandlers.MAX_PHYSICAL_STACKS
                    );

            for (ItemStack stack : result.getKey()) {
                player.spawnAtLocation(stack);
            }

            long remainingValue = result.getValue();

            if (remainingValue > 0) {
                ItemStack bag = ChremasticsItems.COIN_BAG.get().getDefaultInstance();

                bag.set(
                        ChremasticsDataComponents.VALUE.get(),
                        remainingValue
                );

                ItemEntity itemEntity = player.spawnAtLocation(bag);
                if (itemEntity != null) {
                    itemEntity.setUnlimitedLifetime();
                }
            }
        }
    }

}
