package xox.labvorty.chremastics.fabric.init;

import com.mojang.serialization.MapCodec;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunctionType;
import org.jetbrains.annotations.NotNull;
import xox.labvorty.chremastics.data.configs.CommonConfig;
import xox.labvorty.chremastics.data.currency.CurrencyHandlers;
import xox.labvorty.chremastics.init.ChremasticsDataComponents;
import xox.labvorty.chremastics.init.ChremasticsItems;

public class ChremasticsLootModifiers {
    private static LootItemFunctionType<BagValue> TYPE;

    public static void register() {
        TYPE = Registry.register(BuiltInRegistries.LOOT_FUNCTION_TYPE, ResourceLocation.fromNamespaceAndPath("chremastics","bag_value"), new LootItemFunctionType<>(BagValue.CODEC));
        LootTableEvents.MODIFY.register((key, table, source, registries) -> {
            if (!key.location().getPath().startsWith("chests/")) return;
            table.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ChremasticsItems.COIN_BAG.get()).apply(BagValue::new)));
        });
    }

    public static class BagValue implements LootItemFunction {
        public static final MapCodec<BagValue> CODEC = MapCodec.unit(BagValue::new);

        public @NotNull LootItemFunctionType<BagValue> getType() { return TYPE; }

        public ItemStack apply(ItemStack stack, LootContext context) {
            if (context.getRandom().nextDouble() > CommonConfig.COIN_BAG_SPAWN_CHANCE.get()) {
                return ItemStack.EMPTY;
            }

            stack.set(ChremasticsDataComponents.VALUE.get(), CurrencyHandlers.buildValueFromRandomForBag(context.getRandom()));

            return stack;
        }
    }
}
