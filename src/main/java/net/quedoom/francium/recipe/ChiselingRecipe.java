package net.quedoom.francium.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.init.ModItems;
import net.quedoom.francium.init.ModRecipeTypes;
import net.quedoom.francium.util.chiseling.ChiselingContext;
import net.quedoom.francium.util.chiseling.ChiselingResult;
import net.quedoom.francium.util.chiseling.ChiselingOptions;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public record ChiselingRecipe(Item chisel, Block affectedBlock, ChiselingOptions options, ChiselingResult failureActions, ChiselingResult successActions) implements Recipe<ChiselingRecipeInput> {
    public static final MapCodec<ChiselingRecipe> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            BuiltInRegistries.ITEM.byNameCodec().fieldOf("chisel").forGetter(ChiselingRecipe::chisel),
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("affectedBlock").forGetter(ChiselingRecipe::affectedBlock),
            ChiselingOptions.CODEC.fieldOf("options").forGetter(ChiselingRecipe::options),
            ChiselingResult.CODEC.fieldOf("failureActions").forGetter(ChiselingRecipe::failureActions),
            ChiselingResult.CODEC.fieldOf("successActions").forGetter(ChiselingRecipe::successActions)
    ).apply(i, ChiselingRecipe::new));

    public ChiselingContext getContext(ServerLevel level, BlockPos pos, BlockState state, ServerPlayer player, ItemStack stack) {
        Stream<Block> allBlocks = BuiltInRegistries.BLOCK.stream();
        Stream<Block> blocksHaveItem = allBlocks.filter(block -> block.asItem() != Items.AIR);


        return new ChiselingContext(level, pos, state, player, stack, )
    }

    public static Optional<RecipeHolder<ChiselingRecipe>> find(ServerLevel level, ChiselingContext context, Block block, Item item) {
        ChiselingRecipeInput input = new ChiselingRecipeInput(context, block, item);
        return level.recipeAccess().getRecipeFor(ModRecipeTypes.CHISELING, input, level);
    }

    @Override
    public boolean matches(ChiselingRecipeInput input, Level level) {
        return input.item().is(chisel) &&
    }

    @Override
    public ItemStack assemble(ChiselingRecipeInput input) {
        throw new IllegalCallerException("Do not call this!");
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public String group() {
        return "" + hashCode() + Math.random();
    }

    @Override
    public RecipeSerializer<? extends Recipe<ChiselingRecipeInput>> getSerializer() {
        return null;
    }

    @Override
    public RecipeType<? extends Recipe<ChiselingRecipeInput>> getType() {
        return null;
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return null;
    }

    public static final class Type implements RecipeType<ChiselingRecipe> {
        private Type() {}

        public static final ChiselingRecipe.Type INSTANCE = new ChiselingRecipe.Type();
        public static final String ID = "chiseling";
    }
}
