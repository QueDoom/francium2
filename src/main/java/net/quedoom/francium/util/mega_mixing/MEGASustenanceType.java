package net.quedoom.francium.util.mega_mixing;

import com.mojang.serialization.Codec;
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

    @Override
    public String getSerializedName() {
        return name;
    }


}
