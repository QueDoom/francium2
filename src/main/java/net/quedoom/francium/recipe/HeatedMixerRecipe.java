package net.quedoom.francium.recipe;

import com.mojang.datafixers.util.Function6;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.quedoom.francium.block.entity.MixerEntity;
import net.quedoom.quet.misc.GetPath;

import java.util.List;
import java.util.Optional;

public abstract class HeatedMixerRecipe implements Recipe<MixerRecipeInput> {
    private final Ingredient firstItem, secondItem, thirdItem, fourthItem;
    private final int time;
    private final ItemStackTemplate result;

    public HeatedMixerRecipe(Ingredient firstItem, Ingredient secondItem, Ingredient thirdItem,
                                  Ingredient fourthItem, int time, ItemStackTemplate result) {
        this.firstItem = firstItem;
        this.secondItem = secondItem;
        this.thirdItem = thirdItem;
        this.fourthItem = fourthItem;
        this.time = time;
        this.result = result;
    }

    public Ingredient firstItem() { return firstItem; }
    public Ingredient secondItem() { return secondItem; }
    public Ingredient thirdItem() { return thirdItem; }
    public Ingredient fourthItem() { return fourthItem; }
    public int time() { return time; }
    public ItemStackTemplate result() { return result; }

    protected static <T extends HeatedMixerRecipe> MapCodec<T> codec(
            Function6<Ingredient, Ingredient, Ingredient, Ingredient, Integer, ItemStackTemplate, T> factory) {
        return RecordCodecBuilder.mapCodec(instance -> instance.group(
                Ingredient.CODEC.fieldOf("firstItem").forGetter(T::firstItem),
                Ingredient.CODEC.fieldOf("secondItem").forGetter(T::secondItem),
                Ingredient.CODEC.fieldOf("thirdItem").forGetter(T::thirdItem),
                Ingredient.CODEC.fieldOf("fourthItem").forGetter(T::fourthItem),
                Codec.INT.fieldOf("time").forGetter(T::time),
                ItemStackTemplate.CODEC.fieldOf("result").forGetter(T::result)
        ).apply(instance, factory));
    }

    protected static <T extends HeatedMixerRecipe> StreamCodec<RegistryFriendlyByteBuf, T> streamCodec(
            Function6<Ingredient, Ingredient, Ingredient, Ingredient, Integer, ItemStackTemplate, T> factory) {
        return StreamCodec.composite(
                Ingredient.CONTENTS_STREAM_CODEC, T::firstItem,
                Ingredient.CONTENTS_STREAM_CODEC, T::secondItem,
                Ingredient.CONTENTS_STREAM_CODEC, T::thirdItem,
                Ingredient.CONTENTS_STREAM_CODEC, T::fourthItem,
                ByteBufCodecs.VAR_INT, T::time,
                ItemStackTemplate.STREAM_CODEC, T::result,
                factory);
    }

    protected static <T extends HeatedMixerRecipe> Optional<RecipeHolder<T>> findRecipe(
            RecipeType<T> type, Level level, MixerEntity entity) {
        if (!(level instanceof ServerLevel server)) return Optional.empty();
        MixerRecipeInput input = new MixerRecipeInput(
                entity.getItem(0), entity.getItem(1), entity.getItem(2), entity.getItem(3));
        return server.recipeAccess().getRecipeFor(type, input, level);
    }

    @Override
    public boolean matches(MixerRecipeInput input, Level level) {
        List<Ingredient> ingredients = List.of(firstItem, secondItem, thirdItem, fourthItem);
        List<ItemStack> stacks = List.of(
                input.firstItem(), input.secondItem(), input.thirdItem(), input.fourthItem());
        return assign(ingredients, stacks, 0, new boolean[4]);
    }

    private static boolean assign(List<Ingredient> ingredients, List<ItemStack> stacks,
                                  int index, boolean[] used) {
        if (index == ingredients.size()) return true;
        for (int slot = 0; slot < stacks.size(); slot++) {
            if (!used[slot] && ingredients.get(index).test(stacks.get(slot))) {
                used[slot] = true;
                if (assign(ingredients, stacks, index + 1, used)) return true;
                used[slot] = false;
            }
        }
        return false;
    }

    @Override
    public ItemStack assemble(MixerRecipeInput input) {
        return assemble();
    }

    public ItemStack assemble() {
        return result.create();
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public String group() {
        return GetPath.get(result.item().value());
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return null;
    }
}