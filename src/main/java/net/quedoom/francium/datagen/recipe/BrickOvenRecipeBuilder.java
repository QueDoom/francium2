package net.quedoom.francium.datagen.recipe;

import net.minecraft.advancements.Criterion;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.recipe.BrickOvenRecipe;
import org.jspecify.annotations.Nullable;

public record BrickOvenRecipeBuilder(Ingredient input, int cookingTime, ItemStackTemplate result, RecipeUnlockAdvancementBuilder advancementBuilder) implements RecipeBuilder {
    public BrickOvenRecipeBuilder(Ingredient input, int cookingTime, ItemStackTemplate result) {
        this(input, cookingTime, result, new RecipeUnlockAdvancementBuilder());
    }

    @Override
    public RecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        advancementBuilder.unlockedBy(name, criterion);
        return this;
    }

    @Override
    public RecipeBuilder group(@Nullable String group) {
        return this;
    }

    @Override
    public ResourceKey<Recipe<?>> defaultId() {
        return RecipeBuilder.getDefaultRecipeId(result);
    }

    @Override
    public void save(RecipeOutput output, ResourceKey<Recipe<?>> location) {
        BrickOvenRecipe recipe = new BrickOvenRecipe(input, cookingTime, result);
        output.accept(location, recipe, this.advancementBuilder.build(output, location, RecipeCategory.MISC));
    }
}
