package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.util.StringRepresentable;

import java.util.function.Supplier;

public enum SpecialActionType implements StringRepresentable {
    BLOCK_CONTAINING_ITEMS("block_containing_items"),
    BLOCK_CONTAINING_BLOCK("block_containing_block"),
    WOODEN_CASING_WITH_HEAVY_ANVIL("wooden_casing_with_heavy_anvil"),
    BEDROCK_PLATEAU("bedrock_plateau"),
    EIGHTHS_EATABLE_BLOCK("eighths_eatable_block"),
    ANCIENT_BUNS("ancient_buns")
    ;

    public static final Codec<SpecialActionType> CODEC =
            StringRepresentable.fromEnum(SpecialActionType::values);

    private final String name;

    SpecialActionType(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
