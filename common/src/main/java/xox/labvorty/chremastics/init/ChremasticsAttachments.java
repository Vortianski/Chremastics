package xox.labvorty.chremastics.init;

import com.mojang.serialization.Codec;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceLocation;
import xox.labvorty.chremastics.ChremasticsMod;
import xox.labvorty.vortylib.platform.AttachmentRegistrar;
import xox.labvorty.vortylib.platform.DataAttachment;

public final class ChremasticsAttachments {
    public static final DataAttachment<Long> COIN_BALANCE = AttachmentRegistrar.register(
            ResourceLocation.fromNamespaceAndPath(ChremasticsMod.MOD_ID, "coin_balance"),
            () -> 0L,
            Codec.LONG,
            ByteBufCodecs.VAR_LONG,
            true
    );

    public static void init() {}
}
