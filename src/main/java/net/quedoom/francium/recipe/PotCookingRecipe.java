package net.quedoom.francium.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.quedoom.francium.init.ModRecipeTypes;
import net.quedoom.francium.util.soup.Soup;
import net.quedoom.quet.datagen.lang.QTTranslationBuilder;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PotCookingRecipe implements Recipe<PotCampfireRecipeInput> {
	public static final MapCodec<PotCookingRecipe> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
			Ingredient.CODEC.listOf().fieldOf("ingredients").forGetter(PotCookingRecipe::getIngredients),
			BuiltInRegistries.ITEM.byNameCodec().fieldOf("item_result").forGetter(PotCookingRecipe::itemResult),
			Soup.CODEC.fieldOf("result").forGetter(PotCookingRecipe::getResult),
			Codec.INT.optionalFieldOf("cooking_time", 200).forGetter(PotCookingRecipe::getCookTime)
	).apply(i, PotCookingRecipe::new));

	public static final StreamCodec<RegistryFriendlyByteBuf, PotCookingRecipe> STREAM_CODEC = StreamCodec.composite(
			Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()), PotCookingRecipe::getIngredients,
			ByteBufCodecs.registry(Registries.ITEM), PotCookingRecipe::itemResult,
			Soup.STREAM_CODEC, PotCookingRecipe::getResult,
			ByteBufCodecs.INT, PotCookingRecipe::getCookTime,
			PotCookingRecipe::new
	);

	public static final int INPUT_SLOTS = 6;

	private final List<Ingredient> inputItems;
	private final Soup result;
	private final Item itemRepresentationResult;
	private final int cookTime;

	private @Nullable PlacementInfo placementInfo;

	public PotCookingRecipe(List<Ingredient> inputItems, Item itemRepresentationResult, Soup result, int cookTime) {
		this.inputItems = inputItems;
		this.result = result;
		this.itemRepresentationResult = itemRepresentationResult;
		this.cookTime = cookTime;
	}

	public List<Ingredient> getIngredients() {
		return this.inputItems;
	}

	public Soup getResult() {
		return this.result;
	}

	public Item itemResult() {
		return this.itemRepresentationResult;
	}

	public int getCookTime() {
		return this.cookTime;
	}

	@Override
	public ItemStack assemble(PotCampfireRecipeInput input) {
		return Items.AIR.getDefaultInstance();
	}

	@Override
	public boolean showNotification() {
		return true;
	}

	@Override
	public String group() {
		return QTTranslationBuilder.getLastPartOfPath(result.texture().getPath());
	}

	@Override
	public boolean matches(PotCampfireRecipeInput input, Level level) {
		return findItemsToConsume(input) != null;
	}

	/** Returns how many items to take from each slot, or null if the recipe doesn't match. */
	public int @Nullable [] findItemsToConsume(PotCampfireRecipeInput input) {
		List<ItemStack> stacks = new ArrayList<>();
		List<Integer> slots = new ArrayList<>();
		for (int slot = 0; slot < input.size(); slot++) {
			ItemStack stack = input.getItem(slot);
			if (!stack.isEmpty()) {
				stacks.add(stack);
				slots.add(slot);
			}
		}
		if (stacks.size() > this.inputItems.size()) return null;

		int[] assigned = new int[this.inputItems.size()];
		Arrays.fill(assigned, -1);

		for (int stackIndex = 0; stackIndex < stacks.size(); stackIndex++) {
			if (!claimIngredient(stacks, stackIndex, assigned, new boolean[assigned.length])) return null;
		}

		int[] load = new int[stacks.size()];
		Arrays.fill(load, 1);

		for (int ingredient = 0; ingredient < assigned.length; ingredient++) {
			if (assigned[ingredient] == -1 && !placeIngredient(stacks, ingredient, assigned, load, new boolean[stacks.size()])) {
				return null;
			}
		}

		int[] itemsToConsume = new int[input.size()];
		for (int stackIndex = 0; stackIndex < load.length; stackIndex++) {
			itemsToConsume[slots.get(stackIndex)] = load[stackIndex];
		}
		return itemsToConsume;
	}

	private boolean claimIngredient(List<ItemStack> stacks, int stackIndex, int[] assigned, boolean[] visited) {
		for (int ingredient = 0; ingredient < assigned.length; ingredient++) {
			if (visited[ingredient] || !this.inputItems.get(ingredient).test(stacks.get(stackIndex))) continue;
			visited[ingredient] = true;
			if (assigned[ingredient] == -1 || claimIngredient(stacks, assigned[ingredient], assigned, visited)) {
				assigned[ingredient] = stackIndex;
				return true;
			}
		}
		return false;
	}

	private boolean placeIngredient(List<ItemStack> stacks, int ingredient, int[] assigned, int[] load, boolean[] visited) {
		for (int stackIndex = 0; stackIndex < stacks.size(); stackIndex++) {
			if (visited[stackIndex] || !this.inputItems.get(ingredient).test(stacks.get(stackIndex))) continue;
			visited[stackIndex] = true;

			if (load[stackIndex] < stacks.get(stackIndex).getCount()) {
				load[stackIndex]++;
				assigned[ingredient] = stackIndex;
				return true;
			}
			for (int other = 0; other < assigned.length; other++) {
				if (assigned[other] == stackIndex && placeIngredient(stacks, other, assigned, load, visited)) {
					assigned[ingredient] = stackIndex;
					return true;
				}
			}
		}
		return false;
	}

	@Override
	public PlacementInfo placementInfo() {
		if (this.placementInfo == null) {
			this.placementInfo = PlacementInfo.create(this.inputItems);
		}
		return this.placementInfo;
	}

	@Override
	public RecipeBookCategory recipeBookCategory() {
		return null;
	}

	@Override
	public RecipeSerializer<? extends Recipe<PotCampfireRecipeInput>> getSerializer() {
		return ModRecipeTypes.POT_COOKING_SERIALIZER;
	}

	@Override
	public RecipeType<? extends Recipe<PotCampfireRecipeInput>> getType() {
		return ModRecipeTypes.POT_COOKING;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		PotCookingRecipe that = (PotCookingRecipe) o;
		return  cookTime == that.cookTime
				&& inputItems.equals(that.inputItems)
				&& result.matches(that.result);
	}

	@Override
	public int hashCode() {
		int result = inputItems.hashCode();
		result = 31 * result + this.result.hashCode();
		result = 31 * result + this.itemRepresentationResult.hashCode();
		result = 31 * result + cookTime;
		return result;
	}

	public static final class Type implements RecipeType<PotCookingRecipe> {
		private Type() {
		}

		public static final PotCookingRecipe.Type INSTANCE = new PotCookingRecipe.Type();
		public static final String ID = "pot_cooking";
	}
}