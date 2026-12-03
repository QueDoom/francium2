package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.quedoom.francium.Francium;
import net.quedoom.francium.block.*;
import net.quedoom.francium.block.entity.BlockContainingEntity;
import net.quedoom.francium.block.entity.BlockContainingItemsEntity;
import net.quedoom.francium.block.thicc_farming.EighthsEatableBlock;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.init.ModItems;
import net.quedoom.quet.misc.GetPath;
import org.joml.Vector3fc;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ChiselingActionTypes {
    public record DropItemAction(Item item) implements ChiselingAction {
        public static final MapCodec<DropItemAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                BuiltInRegistries.ITEM.byNameCodec().fieldOf("chisel").forGetter(DropItemAction::item)
        ).apply(i, DropItemAction::new));

        @Override
        public ChiselingActionType type() {
            return ChiselingActionType.DROP_ITEM;
        }

        @Override
        public ChiselingActionResult execute(ChiselingContext ctx) {
            return ChiselingActionResult.of(new ItemStack(item));
        }

        @Override
        public Component description() {
            return Component.translatable(Francium.translationString("chiseling", "action", "drop_item"), BuiltInRegistries.ITEM.getKey(item));
        }
    }

    public record DropItemsAction(Item item, int count) implements ChiselingAction {
        public static final MapCodec<DropItemsAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                BuiltInRegistries.ITEM.byNameCodec().fieldOf("chisel").forGetter(DropItemsAction::item),
                Codec.intRange(1, 99).optionalFieldOf("count", 1).forGetter(DropItemsAction::count)
        ).apply(i, DropItemsAction::new));

        @Override
        public ChiselingActionType type() {
            return ChiselingActionType.DROP_WITH_COUNT;
        }

        @Override
        public ChiselingActionResult execute(ChiselingContext ctx) {
            return ChiselingActionResult.of(new ItemStack(item, count));
        }

        @Override
        public Component description() {
            return Component.translatable(Francium.translationString("chiseling", "action", "drop_items"), count, BuiltInRegistries.ITEM.getKey(item));
        }
    }

    public record GiveItemAction(Item item, int count) implements ChiselingAction {
        public static final MapCodec<GiveItemAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                BuiltInRegistries.ITEM.byNameCodec().fieldOf("chisel").forGetter(GiveItemAction::item),
                Codec.intRange(1, 99).optionalFieldOf("count", 1).forGetter(GiveItemAction::count)
        ).apply(i, GiveItemAction::new));

        @Override
        public ChiselingActionType type() {
            return ChiselingActionType.GIVE_ITEM;
        }

        @Override
        public ChiselingActionResult execute(ChiselingContext ctx) {
            ctx.player().getInventory().placeItemBackInInventory(new ItemStack(item, count));
            return new ChiselingActionResult();
        }

        @Override
        public Component description() {
            return Component.translatable(Francium.translationString("chiseling", "action", "give_item"), BuiltInRegistries.ITEM.getKey(item));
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

        @Override
        public ChiselingActionResult execute(ChiselingContext ctx) {
            ctx.level().setBlockAndUpdate(ctx.pos(), block.defaultBlockState());
            return new ChiselingActionResult().destroy();
        }

        @Override
        public Component description() {
            return Component.translatable(Francium.translationString("chiseling", "action", "place_block"), BuiltInRegistries.BLOCK.getKey(block));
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

        @Override
        public ChiselingActionResult execute(ChiselingContext ctx) {
            entity.spawn(ctx.level(), ctx.pos(), EntitySpawnReason.TRIGGERED);
            return new ChiselingActionResult();
        }

        @Override
        public Component description() {
            return Component.translatable(Francium.translationString("chiseling", "action", "summon_entity"), BuiltInRegistries.ENTITY_TYPE.getKey(entity));
        }
    }

    public record DropLootTableAction(ResourceKey<LootTable> lootTable) implements ChiselingAction {
        public static final MapCodec<DropLootTableAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                LootTable.KEY_CODEC.fieldOf("table").forGetter(DropLootTableAction::lootTable)
        ).apply(i, DropLootTableAction::new));

        public static ChiselingActionResult of(List<ItemStack> stacks) {
            List<ItemStack> list = new ArrayList<>();
            for (ItemStack stack : stacks) if (stack != null && !stack.isEmpty()) list.add(stack);
            return new ChiselingActionResult(list);
        }

        @Override
        public ChiselingActionType type() {
            return ChiselingActionType.DROP_LOOT_TABLE;
        }

        @Override
        public ChiselingActionResult execute(ChiselingContext ctx) {
            ServerLevel level = ctx.level();

            LootTable table = level.getServer().reloadableRegistries().getLootTable(lootTable);

            LootParams params = new LootParams.Builder(level)
                    .withOptionalParameter(LootContextParams.THIS_ENTITY, ctx.player())
                    .withParameter(LootContextParams.ORIGIN, ctx.pos().getCenter())
                    .create(LootContextParamSets.CHEST);

            return of(table.getRandomItems(params));
        }

        @Override
        public Component description() {
            return Component.translatable(Francium.translationString("chiseling", "action", "drop_loot_table"), lootTable.identifier());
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

        @Override
        public ChiselingActionResult execute(ChiselingContext ctx) {
            ServerLevel level = ctx.level();
            BlockState state = ctx.state();
            BlockPos pos = ctx.pos();
            BlockEntity entity = level.getBlockEntity(pos);
            return switch (actionType) {
                case BLOCK_CONTAINING_ITEMS -> {
                    ItemStack drop;
                    if (entity instanceof BlockContainingItemsEntity blockContainingItems && !blockContainingItems.isEmpty()) {
                        int slot = blockContainingItems.firstSlotWithItem();
                        drop = blockContainingItems.getItem(slot).copyWithCount(1);
                        if (blockContainingItems.size() == 1) {
                            level.setBlockAndUpdate(pos, ((BlockContainingItems) state.getBlock()).getCasingBlock().defaultBlockState());
                        } else {
                            blockContainingItems.removeItem(slot, 64);
                        }
                        yield ChiselingActionResult.of(drop).destroy();
                    }
                    yield new ChiselingActionResult();
                }
                case BLOCK_CONTAINING_BLOCK -> {
                    ItemStack drop;
                    if (entity instanceof BlockContainingEntity blockContainingEntity && !blockContainingEntity.isEmpty()) {
                        drop = blockContainingEntity.getTheItem();
                        Item item = drop.getItem();
                        if (item instanceof BlockItem blockItem)
                            level.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(blockItem.getBlock().defaultBlockState()));
                        level.setBlockAndUpdate(pos, ((BlockContainingBlock) state.getBlock()).getCasingBlock().defaultBlockState());
                        yield ChiselingActionResult.of(drop).particle().destroy();
                    }
                    yield new ChiselingActionResult();
                }
                case WOODEN_CASING_WITH_HEAVY_ANVIL -> {
                    WoodenCasingWithHeavyAnvilBlock.spawnAnvilAfterBreak(level, pos, state.getValue(WoodenCasingWithHeavyAnvilBlock.FACING));
                    yield new ChiselingActionResult();
                }
                case BEDROCK_PLATEAU -> {
                    if (state.is(ModBlocks.BEDROCK_PLATEAU) && state.getValue(BedrockPlateauBlock.FULL)) {
                        level.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(ModBlocks.BEDROCK_CRUSHER.defaultBlockState()));
                        level.setBlockAndUpdate(pos, ModBlocks.BEDROCK_PLATEAU.defaultBlockState());
                        yield ChiselingActionResult.of(ModBlocks.BEDROCK_CRUSHER.asItem().getDefaultInstance()).particle().destroy().setYOffset(0.25f);
                    }
                    yield new ChiselingActionResult();
                }
                case EIGHTHS_EATABLE_BLOCK -> {
                    if (state.getBlock() instanceof EighthsEatableBlock eighthsEatableBlock) {
                        yield ChiselingActionResult.of(eighthsEatableBlock.getStack(state));
                    }
                    yield new ChiselingActionResult();
                }
                case ANCIENT_BUNS -> {
                    if (state.getBlock() instanceof AncientBunsBlock) {
                        yield new ChiselingActionResult(ModItems.ANCIENT_BUN.getDefaultInstance().copyWithCount(AncientBunsBlock.trueProperties(state)));
                    }
                    yield new ChiselingActionResult();
                }
            };
        }

        @Override
        public Component description() {
            return Component.translatable(Francium.translationString("chiseling", "action", "special"),
                    actionType.name().toLowerCase(Locale.ROOT));
        }
    }

    public record RemoveAction(RemoveActionType removeType) implements ChiselingAction {
        public static final MapCodec<RemoveAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                RemoveActionType.CODEC.fieldOf("removeType").forGetter(RemoveAction::removeType)
        ).apply(i, RemoveAction::new));

        @Override
        public ChiselingActionType type() {
            return ChiselingActionType.REMOVE;
        }

        @Override
        public ChiselingActionResult execute(ChiselingContext ctx) {
            final ChiselingActionResult actionResult = new ChiselingActionResult();
            return switch (removeType) {
                case DROP_ITEM -> actionResult.drop();
                case DESTROY_BLOCK -> actionResult.destroy();
                case PARTICLES -> actionResult.particle();
                case HURT_CHISEL -> actionResult.hurt();
                case DROP_CUSTOM_ITEMS -> actionResult.dropcustom();
            };
        }

        @Override
        public Component description() {
            return Component.translatable(Francium.translationString("chiseling", "action", "remove"),
                    removeType.name().toLowerCase(Locale.ROOT));
        }
    }

    public record OffsetAction(Vector3fc offset) implements ChiselingAction {
        public static final MapCodec<OffsetAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                ExtraCodecs.VECTOR3F.fieldOf("vec3f").forGetter(OffsetAction::offset)
        ).apply(i, OffsetAction::new));

        @Override
        public ChiselingActionType type() {
            return ChiselingActionType.OFFSET_DROP;
        }

        @Override
        public ChiselingActionResult execute(ChiselingContext ctx) {
            return new ChiselingActionResult.Offset().setX(offset.x()).setY(offset().y()).setZ(offset().z()).toResult();
        }

        @Override
        public Component description() {
            return Component.translatable(Francium.translationString("chiseling", "action", "offset"),
                    offset.x(), offset.y(), offset.z());
        }
    }
}
