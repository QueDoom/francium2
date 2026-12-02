package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.criterion.BlockPredicate;
import net.minecraft.advancements.criterion.ItemPredicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.quedoom.francium.item.ChiselItem;

import java.awt.*;

public final class ChiselingOptionTypes {
    public record OrOption(ChiselingOption option0, ChiselingOption option1) implements ChiselingOption {
        public static final MapCodec<OrOption> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                ChiselingOption.CODEC.fieldOf("option0").forGetter(OrOption::option0),
                ChiselingOption.CODEC.fieldOf("option1").forGetter(OrOption::option1)
        ).apply(i, OrOption::new));

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.OR;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            return option0.test(ctx) || option1.test(ctx);
        }
    }

    public record CanBreakOption() implements ChiselingOption {
        public static final MapCodec<CanBreakOption> CODEC = MapCodec.unit(CanBreakOption::new);

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.CAN_BREAK_BLOCK;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            return ctx.state().getDestroySpeed(ctx.level(), ctx.pos()) >= 0;
        }
    }
    public record CanChiselEverythingOption() implements ChiselingOption {
        public static final MapCodec<CanChiselEverythingOption> CODEC = MapCodec.unit(CanChiselEverythingOption::new);

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.CAN_CHISEL_EVERYTHING;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            if (!(ctx.stack().getItem() instanceof ChiselItem chiselItem)) return false;
            return chiselItem.chiselsEverything();
        }
    }

    public record BlockPredicateOption(BlockPredicate predicate) implements ChiselingOption {
        public static final MapCodec<BlockPredicateOption> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            BlockPredicate.CODEC.fieldOf("blockPredicate").forGetter(BlockPredicateOption::predicate)
        ).apply(i, BlockPredicateOption::new));

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.BLOCK_PREDICATE;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            return predicate.matches(ctx.level(), ctx.pos());
        }
    }
    public record ItemPredicateOption(ItemPredicate predicate) implements ChiselingOption {
        public static final MapCodec<ItemPredicateOption> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                ItemPredicate.CODEC.fieldOf("itemPredicate").forGetter(ItemPredicateOption::predicate)
        ).apply(i, ItemPredicateOption::new));

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.ITEM_PREDICATE;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            return predicate.test(ctx.stack());
        }
    }

    public record TestIngredientOption(Ingredient ingredient) implements ChiselingOption {
        public static final MapCodec<TestIngredientOption> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                Ingredient.CODEC.fieldOf("ingredient").forGetter(TestIngredientOption::ingredient)
        ).apply(i, TestIngredientOption::new));

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.TEST_INGREDIENT;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            return ingredient.test(ctx.stack());
        }
    }

    public record TestBlockOption(Block block) implements ChiselingOption {
        public static final MapCodec<TestBlockOption> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                BuiltInRegistries.BLOCK.byNameCodec().fieldOf("block").forGetter(TestBlockOption::block)
        ).apply(i, TestBlockOption::new));

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.TEST_BLOCK;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            return ctx.state().is(block);
        }
    }

    public record CommentOption(Component component) implements ChiselingOption {
        public static final MapCodec<CommentOption> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                ComponentSerialization.CODEC.fieldOf("component").forGetter(CommentOption::component)
        ).apply(i, CommentOption::new));

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.TEST_BLOCK;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            return true;
        }

        @Override
        public Component description() {
            return null;
        }
    }
}
