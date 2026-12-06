package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.util.StringRepresentable;
import net.quedoom.francium.util.chiseling.ChiselingOptionTypes.*;

import java.util.function.Supplier;

public enum ChiselingOptionType implements StringRepresentable {
    OR("or", () -> OrOption.CODEC),
    CAN_BREAK_BLOCK("can_break", () -> CanBreakOption.CODEC),
    CAN_CHISEL_EVERYTHING("can_chisel_everything", () -> CanChiselEverythingOption.CODEC),
    BLOCK_PREDICATE("blockstate_matches", () -> BlockPredicateOption.CODEC),
    ITEM_PREDICATE("itemstack_matches", () -> ItemPredicateOption.CODEC),
    TEST_INGREDIENT("ingredient_matches", () -> TestIngredientOption.CODEC),
    TEST_BIOME("test_biome", () -> BiomeOption.CODEC),
    TEST_DIMENSION("test_dimension", () -> DimensionOption.CODEC),
    TEST_BLOCK("block_matches", () -> TestBlockOption.CODEC),
    TEST_COLLUM_FOR_AIR("test_collum_for_air", () -> IsBlocksInCollumEmptyOption.CODEC),
    COMMENT("comment", () -> CommentOption.CODEC)
    ;

    public static final Codec<ChiselingOptionType> CODEC =
            StringRepresentable.fromEnum(ChiselingOptionType::values);

    private final String name;
    private final Supplier<MapCodec<? extends ChiselingOption>> codec;

    ChiselingOptionType(String name, Supplier<MapCodec<? extends ChiselingOption>> codec) {
        this.name = name;
        this.codec = codec;
    }

    public MapCodec<? extends ChiselingOption> codec() {
        return codec.get();
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}
