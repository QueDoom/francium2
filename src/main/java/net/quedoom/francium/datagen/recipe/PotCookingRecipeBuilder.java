package net.quedoom.francium.datagen.recipe;

import com.mojang.logging.annotations.MethodsReturnNonnullByDefault;
import net.minecraft.advancements.Criterion;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeUnlockAdvancementBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.quedoom.francium.Francium;
import net.quedoom.francium.recipe.PotCookingRecipe;
import net.quedoom.francium.util.soup.Soup;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

@MethodsReturnNonnullByDefault
public class PotCookingRecipeBuilder implements RecipeBuilder
{
	private final NonNullList<Ingredient> ingredients = NonNullList.create();
	private final Soup result;
	private final Item itemRepresentationResult;
	private final int cookingTime;
	@Nullable
	private final RecipeUnlockAdvancementBuilder advancementBuilder = new RecipeUnlockAdvancementBuilder();

	private final String namespace;

	public PotCookingRecipeBuilder(ItemLike result, Soup resultSoup, int cookingTime, String namespace) {
		this(result.asItem(), resultSoup, cookingTime, namespace);
	}

	public PotCookingRecipeBuilder(Item itemResult, Soup resultSoup, int cookingTime, String namespace) {
		this.result = resultSoup;
		this.itemRepresentationResult = itemResult;
		this.cookingTime = cookingTime;
		this.namespace = namespace;
	}

	public PotCookingRecipeBuilder addIngredient(ItemLike itemIn) {
		return addIngredient(itemIn, 1);
	}

	public PotCookingRecipeBuilder addIngredient(ItemLike itemIn, int quantity) {
		for (int i = 0; i < quantity; ++i) {
			addIngredient(Ingredient.of(itemIn));
		}
		return this;
	}

	public PotCookingRecipeBuilder addIngredient(Ingredient ingredientIn) {
		return addIngredient(ingredientIn, 1);
	}

	public PotCookingRecipeBuilder addIngredient(Ingredient ingredientIn, int quantity) {
		for (int i = 0; i < quantity; ++i) {
			ingredients.add(ingredientIn);
		}
		return this;
	}

	@Override
	public RecipeBuilder group(@Nullable String group) {
		return this;
	}

	@Override
	public ResourceKey<Recipe<?>> defaultId() {
		return null;
	}

	@Override
	public PotCookingRecipeBuilder unlockedBy(String name, Criterion<?> trigger) {
		this.advancementBuilder.unlockedBy(name, trigger);
		return this;
	}

	public static Identifier getDefaultRecipeId(ItemLike itemLike) {
		return Objects.requireNonNull(BuiltInRegistries.ITEM.getKey(itemLike.asItem()));
	}

	@Override
	public void save(RecipeOutput output) {
		Francium.LOGGER.info("Don't call this method! It will not generate a recipe. Use save(RecipeOutput, Identifier) instead.", new Throwable());
	}

	public void save(RecipeOutput output, String fileName) {
		save(output, Identifier.fromNamespaceAndPath(this.namespace, "pot_cooking/%s".formatted(fileName)));
	}

	public void save(RecipeOutput output, Identifier id) {
		save(output, ResourceKey.create(Registries.RECIPE, id));
	}

	@Override
	public void save(RecipeOutput output, ResourceKey<Recipe<?>> id) {
		PotCookingRecipe recipe = new PotCookingRecipe(
				this.ingredients, this.itemRepresentationResult,
				this.result, this.cookingTime
		);
		output.accept(id, recipe, this.advancementBuilder.build(output, id, RecipeCategory.MISC));
	}
}