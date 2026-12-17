package xox.labvorty.chremastics.fabric.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.chremastics.ChremasticsMod;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import xox.labvorty.chremastics.particles.options.CoinSparkleOptions;

public final class ChremasticsParticleTypes {
    public static void register() {
        ParticleType<CoinSparkleOptions> coin_sparkle = Registry.register(
                BuiltInRegistries.PARTICLE_TYPE,
                ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "coin_sparkle"),
                new ParticleType<CoinSparkleOptions>(false) {
                    @Override
                    public MapCodec<CoinSparkleOptions> codec() {
                        return CoinSparkleOptions.CODEC;
                    }

                    @Override
                    public StreamCodec<? super RegistryFriendlyByteBuf, CoinSparkleOptions> streamCodec() {
                        return CoinSparkleOptions.STREAM_CODEC;
                    }
                }
        );
        xox.labvorty.chremastics.init.ChremasticsParticleTypes.COIN_SPARKLE = () -> coin_sparkle;
    }
}
