package net.quedoom.francium.datagen.recipe;

import net.minecraft.advancements.Criterion;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.Francium;
import net.quedoom.francium.recipe.BurningRecipe;
import net.quedoom.francium.recipe.ChiselingRecipe;
import net.quedoom.francium.util.chiseling.ChiselingAction;
import net.quedoom.francium.util.chiseling.ChiselingOptions;
import net.quedoom.francium.util.chiseling.ChiselingResult;
import net.quedoom.quet.misc.GetPath;
import org.jspecify.annotations.Nullable;

public record ChiselingRecipeBuilder(Ingredient chisel, Block affectedBlock, ChiselingOptions options, ChiselingResult failure, ChiselingResult success, String namespace, RecipeUnlockAdvancementBuilder advancementBuilder) implements RecipeBuilder {
    public ChiselingRecipeBuilder(Ingredient chisel, Block affectedBlock, ChiselingOptions options, ChiselingResult failure, ChiselingResult success, String namespace) {
        this(chisel, affectedBlock, options, failure, success, namespace, new RecipeUnlockAdvancementBuilder());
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
        return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(namespace, GetPath.get(affectedBlock)));
    }

    @Override
    public void save(RecipeOutput output, ResourceKey<Recipe<?>> location) {
        ChiselingRecipe recipe = new ChiselingRecipe(chisel, affectedBlock, options, failure, success);
        output.accept(location, recipe, this.advancementBuilder.build(output, location, RecipeCategory.MISC));
    }
}
