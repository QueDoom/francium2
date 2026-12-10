package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.PrimitiveCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.criterion.BlockPredicate;
import net.minecraft.advancements.criterion.ItemPredicate;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.quedoom.francium.Francium;
import net.quedoom.francium.item.ChiselItem;

import java.util.List;

public final class ChiselingOptionTypes {
    public record OrOption(List<ChiselingOption> options) implements ChiselingOption {
        public static final MapCodec<OrOption> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                Codec.lazyInitialized(() -> ChiselingOption.CODEC).listOf().fieldOf("options").forGetter(OrOption::options)
        ).apply(i, OrOption::new));

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.OR;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            for (ChiselingOption option : options) {
                if (option.test(ctx)) return true;
            }
            return false;
        }

        @Override
        public Component description() {
            MutableComponent joined = Component.empty();
            for (int n = 0; n < options.size(); n++) {
                if (n > 0) joined.append(" or ");
                joined.append(options.get(n).description());
            }
            return Component.translatable(Francium.translationString("chiseling", "option", "or"), joined);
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

        @Override
        public Component description() {
            return desc();
        }

        public static Component desc() {
            return Component.translatable(Francium.translationString("chiseling", "option", "can_break"));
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

        @Override
        public Component description() {
            return desc();
        }

        public static Component desc() {
            return Component.translatable(Francium.translationString("chiseling", "option", "chisel_everything"));
        }
    }

    public record BlockPredicateOption(BlockPredicate predicate, Component desc) implements ChiselingOption {
        public static final MapCodec<BlockPredicateOption> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                BlockPredicate.CODEC.fieldOf("blockPredicate").forGetter(BlockPredicateOption::predicate),
                ComponentSerialization.CODEC.fieldOf("description").forGetter(BlockPredicateOption::desc)
        ).apply(i, BlockPredicateOption::new));

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.BLOCK_PREDICATE;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            return predicate.matches(ctx.level(), ctx.pos());
        }

        @Override
        public Component description() {
            return desc;
        }
    }
    public record ItemPredicateOption(ItemPredicate predicate, Component desc) implements ChiselingOption {
        public static final MapCodec<ItemPredicateOption> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                ItemPredicate.CODEC.fieldOf("itemPredicate").forGetter(ItemPredicateOption::predicate),
                ComponentSerialization.CODEC.fieldOf("description").forGetter(ItemPredicateOption::desc)
        ).apply(i, ItemPredicateOption::new));

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.ITEM_PREDICATE;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            return predicate.test(ctx.stack());
        }

        @Override
        public Component description() {
            return desc;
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

        @Override
        public Component description() {
            return Component.translatable(Francium.translationString("chiseling", "option", "test_ingredient"), ingredient);
        }
    }

    public record BiomeOption(String biome) implements ChiselingOption {
        public static final MapCodec<BiomeOption> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                PrimitiveCodec.STRING.fieldOf("biome_as_string").forGetter(BiomeOption::biome)
        ).apply(i, BiomeOption::new));

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.TEST_BIOME;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            return ctx.level().getBiome(ctx.pos()).unwrapKey()
                    .map(k -> k.identifier().toString().equals(biome)).orElse(false);
        }

        @Override
        public Component description() {
            return Component.translatable(Francium.translationString("chiseling", "option", "biome"), biome);
        }
    }

    public record DimensionOption(String dimension) implements ChiselingOption {
        public static final MapCodec<DimensionOption> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                PrimitiveCodec.STRING.fieldOf("dimension_as_string").forGetter(DimensionOption::dimension)
        ).apply(i, DimensionOption::new));

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.TEST_DIMENSION;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            Identifier id = ctx.level().dimension().identifier();
            return (id.getNamespace() + ":" + id.getPath()).equals(dimension);
        }

        @Override
        public Component description() {
            return Component.translatable(Francium.translationString("chiseling", "option", "dimension"), dimension);
        }
    }

    public record TestBlockOption(Block block) implements ChiselingOption {
        public static final MapCodec<TestBlockOption> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                BuiltInRegistries.BLOCK.byNameCodec().fieldOf("input").forGetter(TestBlockOption::block)
        ).apply(i, TestBlockOption::new));

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.TEST_BLOCK;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            return ctx.state().is(block);
        }

        @Override
        public Component description() {
            return Component.translatable(Francium.translationString("chiseling", "option", "test_block"), block);
        }
    }

    public record IsBlocksInCollumEmptyOption(Direction direction) implements ChiselingOption {
        public static final MapCodec<IsBlocksInCollumEmptyOption> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                Direction.VERTICAL_CODEC.fieldOf("direction").forGetter(IsBlocksInCollumEmptyOption::direction)
        ).apply(i, IsBlocksInCollumEmptyOption::new));

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.TEST_BLOCK;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            if (direction == Direction.UP) return ctx.level().canSeeSky(ctx.pos());
            int max = ctx.level().dimensionType().minY();
            for (int i = ctx.pos().getY(); i != max; i--) {
                if (!ctx.level().getBlockState(ctx.pos().relative(direction)).is(BlockTags.AIR)) return false;
            }
            return true;
        }

        @Override
        public Component description() {
            return direction == Direction.UP
                    ? Francium.translatable("chiseling", "option", "test_collum_for_air", "above")
                    : Francium.translatable("chiseling", "option", "test_collum_for_air", "below");
        }
    }

    public record CommentOption(Component component) implements ChiselingOption {
        public static final MapCodec<CommentOption> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                ComponentSerialization.CODEC.fieldOf("component").forGetter(CommentOption::component)
        ).apply(i, CommentOption::new));

        @Override
        public ChiselingOptionType type() {
            return ChiselingOptionType.COMMENT;
        }

        @Override
        public boolean test(ChiselingContext ctx) {
            return true;
        }

        @Override
        public Component description() {
            return component;
        }
    }
}
