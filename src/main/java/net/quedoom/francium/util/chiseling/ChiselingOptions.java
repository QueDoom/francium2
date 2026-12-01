package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.List;

public record ChiselingOptions(List<ChiselingOption> options) {
    public static final Codec<ChiselingOptions> CODEC = ChiselingOption.CODEC.listOf()
            .xmap(ChiselingOptions::new, ChiselingOptions::options);

}
