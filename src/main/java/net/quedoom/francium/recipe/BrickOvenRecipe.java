package net.quedoom.francium.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.PrimitiveCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.quedoom.francium.init.ModItems;
import net.quedoom.francium.init.ModRecipeTypes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record BrickOvenRecipe(Ingredient inputItem, int cookingTime, ItemStackTemplate result) implements Recipe<SingleRecipeInput> {
    public static final MapCodec<BrickOvenRecipe> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            Ingredient.CODEC.fieldOf("input_item").forGetter(BrickOvenRecipe::inputItem),
            PrimitiveCodec.INT.fieldOf("cooking_time").forGetter(BrickOvenRecipe::cookingTime),
            ItemStackTemplate.CODEC.fieldOf("result").forGetter(BrickOvenRecipe::result)
    ).apply(i, BrickOvenRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, BrickOvenRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC,
            BrickOvenRecipe::inputItem,
            ByteBufCodecs.INT,
            BrickOvenRecipe::cookingTime,
            ItemStackTemplate.STREAM_CODEC,
            BrickOvenRecipe::result,
            BrickOvenRecipe::new
    );

    public static Optional<RecipeHolder<BrickOvenRecipe>> findAndCampfire(ServerLevel level, ItemStack item) {
        SingleRecipeInput input = new SingleRecipeInput(item);
        Optional<RecipeHolder<BrickOvenRecipe>> brickOvenRecipe = level.recipeAccess().getRecipeFor(ModRecipeTypes.BRICK_OVEN, input, level);
        if (brickOvenRecipe.isPresent()) return brickOvenRecipe;
        Optional<RecipeHolder<CampfireCookingRecipe>> campfireRecipe = level.recipeAccess().getRecipeFor(RecipeType.CAMPFIRE_COOKING, input, level);
        if (campfireRecipe.isPresent()) {
            Ingredient inputIngredient = campfireRecipe.get().value().input();
            int cookingTime = campfireRecipe.get().value().cookingTime();
            ItemStackTemplate result = campfireRecipe.get().value().result();
            ResourceKey<Recipe<?>> key = campfireRecipe.get().id();
            return Optional.of(new RecipeHolder<>(key, new BrickOvenRecipe(inputIngredient, cookingTime / 2, result)));
        }
        return Optional.empty();
    }

    @Override
    public boolean matches(SingleRecipeInput input, Level level) {
        return inputItem.test(input.item());
    }

    @Override
    public ItemStack assemble(SingleRecipeInput input) {
        return null;
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public String group() {
        return "result";
    }

    @Override
    public RecipeSerializer<? extends Recipe<SingleRecipeInput>> getSerializer() {
        return ModRecipeTypes.BRICK_OVEN_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<SingleRecipeInput>> getType() {
        return ModRecipeTypes.BRICK_OVEN;
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return null;
    }

    public static final class Type implements RecipeType<BrickOvenRecipe> {
        private Type() {
        }

        public static final BrickOvenRecipe.Type INSTANCE = new BrickOvenRecipe.Type();
        public static final String ID = "brick_oven";
    }
}
