package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;

public final class ChiselingActionTypes {
    public record DropItemAction(Item item, int count) implements ChiselingAction {
        public static final MapCodec<DropItemAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                BuiltInRegistries.ITEM.byNameCodec().fieldOf("item").forGetter(DropItemAction::item),
                Codec.intRange(1, 99).optionalFieldOf("count", 1).forGetter(DropItemAction::count)
        ).apply(i, DropItemAction::new));

        @Override
        public ChiselingActionType type() {
            return ChiselingActionType.DROP_ITEM;
        }
    }

    public record DropItemsAction(Item item, int count) implements ChiselingAction {
        public static final MapCodec<DropItemAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                BuiltInRegistries.ITEM.byNameCodec().fieldOf("item").forGetter(DropItemAction::item),
                Codec.intRange(1, 99).optionalFieldOf("count", 1).forGetter(DropItemAction::count)
        ).apply(i, DropItemAction::new));

        @Override
        public ChiselingActionType type() {
            return ChiselingActionType.DROP_WITH_COUNT;
        }
    }

    public record GiveItemAction(Item item, int count) implements ChiselingAction {
        public static final MapCodec<DropItemAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                BuiltInRegistries.ITEM.byNameCodec().fieldOf("item").forGetter(DropItemAction::item),
                Codec.intRange(1, 99).optionalFieldOf("count", 1).forGetter(DropItemAction::count)
        ).apply(i, DropItemAction::new));

        @Override
        public ChiselingActionType type() {
            return ChiselingActionType.GIVE_ITEM;
        }
    }

    public record PlaceBlockAction(Block block) implements ChiselingAction {
        public static final MapCodec<PlaceBlockAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                BuiltInRegistries.BLOCK.byNameCodec().fieldOf("block").forGetter(PlaceBlockAction::block)
        ).apply(i, PlaceBlockAction::new));

        @Override
        public ChiselingActionType type() {
            return ChiselingActionType.PLACE_BLOCK;
        }
    }

    public record SummonEntityAction(EntityType<?> entity) implements ChiselingAction {
        public static final MapCodec<SummonEntityAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                BuiltInRegistries.ENTITY_TYPE.byNameCodec().fieldOf("entity").forGetter(SummonEntityAction::entity)
        ).apply(i, SummonEntityAction::new));

        @Override
        public ChiselingActionType type() {
            return ChiselingActionType.SUMMON_ENTITY;
        }
    }

    public record DropLootTableAction(Holder<LootTable> lootTable) implements ChiselingAction {
        public static final MapCodec<DropLootTableAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                LootTable.CODEC.fieldOf("table").forGetter(DropLootTableAction::lootTable)
        ).apply(i, DropLootTableAction::new));

        @Override
        public ChiselingActionType type() {
            return ChiselingActionType.DROP_LOOT_TABLE;
        }
    }

    public record SpecialAction(SpecialActionType actionType) implements ChiselingAction {
        public static final MapCodec<SpecialAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                SpecialActionType.CODEC.fieldOf("specialType").forGetter(SpecialAction::actionType)
        ).apply(i, SpecialAction::new));

        @Override
        public ChiselingActionType type() {
            return ChiselingActionType.SPECIAL;
        }
    }

    public record RemoveAction(RemoveActionType removeType) implements ChiselingAction {
        public static final MapCodec<RemoveAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                RemoveActionType.CODEC.fieldOf("removeType").forGetter(RemoveAction::removeType)
        ).apply(i, RemoveAction::new));

        @Override
        public ChiselingActionType type() {
            return ChiselingActionType.SPECIAL;
        }
    }
}
