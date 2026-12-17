package xox.labvorty.chremastics.neoforge.init;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;
import xox.labvorty.chremastics.ChremasticsMod;
import xox.labvorty.chremastics.particles.options.CoinSparkleOptions;

public class ChremasticsParticleTypes {
    private static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(Registries.PARTICLE_TYPE, ChremasticsMod.MOD_ID);
    private static final DeferredHolder<ParticleType<?>, ParticleType<CoinSparkleOptions>> COIN_SPARKLE = PARTICLE_TYPES.register(
            "coin_sparkle",
            () -> new ParticleType<>(false) {
                @Override
                public @NotNull MapCodec<CoinSparkleOptions> codec() {
                    return CoinSparkleOptions.CODEC;
                }

                @Override
                public @NotNull StreamCodec<? super RegistryFriendlyByteBuf, CoinSparkleOptions> streamCodec() {
                    return CoinSparkleOptions.STREAM_CODEC;
                }
            }
    );

    public static void register(IEventBus bus) {
        PARTICLE_TYPES.register(bus);
        xox.labvorty.chremastics.init.ChremasticsParticleTypes.COIN_SPARKLE = COIN_SPARKLE;
    }
}
