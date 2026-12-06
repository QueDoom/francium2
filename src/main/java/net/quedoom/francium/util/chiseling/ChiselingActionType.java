package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.util.StringRepresentable;

import java.util.function.Supplier;

import net.quedoom.francium.util.chiseling.ChiselingActionTypes.*;

public enum ChiselingActionType implements StringRepresentable {
    DROP_ITEM("drop_item", () -> DropItemAction.CODEC),
    DROP_WITH_COUNT("drop_items", () -> DropItemsAction.CODEC),
    GIVE_ITEM("give_item", () -> GiveItemAction.CODEC),
    PLACE_BLOCK("place_block", () -> PlaceBlockAction.CODEC),
    SUMMON_ENTITY("summon_entity", () -> SummonEntityAction.CODEC),
    DROP_LOOT_TABLE("drop_loot_table", () -> DropLootTableAction.CODEC),
    SOUND("play_sound", () -> PlaySoundAction.CODEC),
    PARTICLE("summon_particle", () -> SummonParticleAction.CODEC),
    FAIL("fail", () -> FailAction.CODEC),
    SPECIAL("special", () -> SpecialAction.CODEC),
    REMOVE("remove", () -> RemoveAction.CODEC),
    OFFSET_DROP("offset", () -> OffsetAction.CODEC);

    public static final Codec<ChiselingActionType> CODEC =
            StringRepresentable.fromEnum(ChiselingActionType::values);

    private final String name;
    private final Supplier<MapCodec<? extends ChiselingAction>> codec;

    ChiselingActionType(String name, Supplier<MapCodec<? extends ChiselingAction>> codec) {
        this.name = name;
        this.codec = codec;
    }

    public MapCodec<? extends ChiselingAction> codec() {
        return codec.get();
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}