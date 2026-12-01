package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;

public enum RemoveActionType implements StringRepresentable {
    PARTICLES("particle"),
    BREAK_BLOCK("destroy"),
    DROP_ITEM("item"),
    HURT_CHISEL("hurt");

    public static final Codec<RemoveActionType> CODEC =
            StringRepresentable.fromEnum(RemoveActionType::values);

    private final String name;

    RemoveActionType(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
