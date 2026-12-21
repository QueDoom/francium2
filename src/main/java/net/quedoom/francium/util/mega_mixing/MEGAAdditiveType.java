package net.quedoom.francium.util.mega_mixing;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;

public enum MEGAAdditiveType implements StringRepresentable {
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

    @Override
    public String getSerializedName() {
        return name;
    }
}
