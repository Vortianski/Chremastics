package xox.labvorty.chremastics.data.events;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;

import java.util.UUID;

public abstract class CoinPileTakenEvent  {
    private static final java.util.List<java.util.function.Consumer<CoinPileTakenEvent>> LISTENERS = new java.util.concurrent.CopyOnWriteArrayList<>();
    private boolean canceled;
    public static void register(java.util.function.Consumer<CoinPileTakenEvent> listener) { LISTENERS.add(listener); }
    public static void post(CoinPileTakenEvent event) { LISTENERS.forEach(listener -> listener.accept(event)); }
    public boolean isCanceled() { return canceled; }
    public void setCanceled(boolean canceled) { this.canceled = canceled; }
    private final Player player;
    private final BlockPos pos;

    protected CoinPileTakenEvent(Player player, BlockPos pos) {
        this.player = player;
        this.pos = pos;
    }

    public Player getPlayer() { return player; }
    public BlockPos getPos() { return pos; }

    public static class NotOwner extends CoinPileTakenEvent {
        private final UUID owner;

        public NotOwner(Player player, BlockPos pos, UUID owner) {
            super(player, pos);
            this.owner = owner;
        }

        public UUID getOwner() { return owner; }
    }

    public static class Owner extends CoinPileTakenEvent {
        public Owner(Player player, BlockPos pos) {
            super(player, pos);
        }
    }

    public static class Unowned extends CoinPileTakenEvent {
        public Unowned(Player player, BlockPos pos) {
            super(player, pos);
        }
    }
}