package net.quedoom.francium.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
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

public record ChiselingRecipe(Ingredient chisel, Block affectedBlock, ChiselingOptions options,
                              ChiselingResult failureActions,
                              ChiselingResult successActions) implements Recipe<ChiselingRecipeInput> {
    public static final MapCodec<ChiselingRecipe> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            Ingredient.CODEC.fieldOf("chisel").forGetter(ChiselingRecipe::chisel),
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("affectedBlock").forGetter(ChiselingRecipe::affectedBlock),
            ChiselingOptions.CODEC.optionalFieldOf("options", ChiselingOptions.EMPTY).forGetter(ChiselingRecipe::options),
            ChiselingResult.CODEC.fieldOf("failureActions").forGetter(ChiselingRecipe::failureActions),
            ChiselingResult.CODEC.fieldOf("successActions").forGetter(ChiselingRecipe::successActions)
    ).apply(i, ChiselingRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, ChiselingRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC,
            ChiselingRecipe::chisel,
            ByteBufCodecs.registry(Registries.BLOCK),
            ChiselingRecipe::affectedBlock,

            ChiselingOptions.STREAM_CODEC,
            ChiselingRecipe::options,

            ChiselingResult.STREAM_CODEC,
            ChiselingRecipe::failureActions,
            ChiselingResult.STREAM_CODEC,
            ChiselingRecipe::successActions,

            ChiselingRecipe::new
    );

    public static Optional<RecipeHolder<ChiselingRecipe>> find(ServerLevel level, ChiselingContext ctx) {
        return level.recipeAccess().getRecipeFor(ModRecipeTypes.CHISELING, new ChiselingRecipeInput(ctx), level);
    }

    @Override
    public boolean matches(ChiselingRecipeInput input, Level level) {
        ChiselingContext ctx = input.context();
        return chisel.test(ctx.stack()) && ctx.state().is(affectedBlock);
    }

    public static boolean existsForBlock(ServerLevel level, BlockState state) {
        return level.recipeAccess().getAllOfType(ModRecipeTypes.CHISELING).stream()
                .anyMatch(holder -> state.is(holder.value().affectedBlock()));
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
        return "";
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public RecipeSerializer<? extends Recipe<ChiselingRecipeInput>> getSerializer() {
        return ModRecipeTypes.CHISELING_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<ChiselingRecipeInput>> getType() {
        return ModRecipeTypes.CHISELING;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return null;
    }

    public static final class Type implements RecipeType<ChiselingRecipe> {
        private Type() {
        }

        public static final ChiselingRecipe.Type INSTANCE = new ChiselingRecipe.Type();
        public static final String ID = "chiseling";
    }
}
