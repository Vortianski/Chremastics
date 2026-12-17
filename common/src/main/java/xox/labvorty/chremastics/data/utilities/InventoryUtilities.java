package xox.labvorty.chremastics.data.utilities;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
public class InventoryUtilities {
    public static void tryInsertOrDrop(Player player, ItemStack stack) { player.getInventory().add(stack); if (!stack.isEmpty()) player.drop(stack,false); }
}
