package net.quedoom.francium.util.mega_mixing;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;

public enum MEGAAdditiveType implements StringRepresentable, Comparable<MEGAAdditiveType> {
    CHLOROPHYLL("chlorophyll"),
    ECHO("echo"),
    NETHER("nether"),
    METALLIC("metallic"),
    PROTEIN("protein"),
    ;

    private final String name;

    MEGAAdditiveType(String name) {
        this.name = name;
    }

    public static final Codec<MEGAAdditiveType> CODEC =
            StringRepresentable.fromEnum(MEGAAdditiveType::values);
    public static final StreamCodec<ByteBuf, MEGAAdditiveType> STREAM_CODEC =
            ByteBufCodecs.idMapper(i -> values()[i], MEGAAdditiveType::ordinal);

    @Override
    public String getSerializedName() {
        return name;
    }
}
