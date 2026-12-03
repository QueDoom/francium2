package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

import java.util.List;

public record ChiselingOptions(List<ChiselingOption> options) {
    public static final Codec<ChiselingOptions> CODEC = ChiselingOption.CODEC.listOf()
            .xmap(ChiselingOptions::new, ChiselingOptions::options);

    public static final StreamCodec<RegistryFriendlyByteBuf, ChiselingOptions> STREAM_CODEC = ByteBufCodecs.fromCodecWithRegistries(CODEC);

    public static final ChiselingOptions EMPTY = new ChiselingOptions(List.of());

    public ChiselingOptions add(ChiselingOption option) {
        options.add(option);
        return this;
    }

    public boolean test(ChiselingContext ctx) {
        return options.stream().allMatch(o -> o.test(ctx));
    }
}
