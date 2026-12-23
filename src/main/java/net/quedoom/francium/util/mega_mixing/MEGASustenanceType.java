package net.quedoom.francium.util.mega_mixing;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;

public enum MEGASustenanceType implements StringRepresentable {
    EMPTY("none"),
    SLIME("slime"),
    HONEY("honey"),
    ;

    private String name;

    MEGASustenanceType(String name) {
        this.name = name;
    }

    public static final Codec<MEGASustenanceType> CODEC =
            StringRepresentable.fromEnum(MEGASustenanceType::values);

    public static final StreamCodec<ByteBuf, MEGASustenanceType> STREAM_CODEC =
            ByteBufCodecs.idMapper(i -> values()[i], MEGASustenanceType::ordinal);

    @Override
    public String getSerializedName() {
        return name;
    }


}
