package net.quedoom.francium.recipe;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.quedoom.francium.block.entity.MixerEntity;
import net.quedoom.francium.init.ModRecipeTypes;

import java.util.Optional;

public class ObsidianMixerRecipe extends HeatedMixerRecipe {
    public static final MapCodec<ObsidianMixerRecipe> CODEC = codec(ObsidianMixerRecipe::new);
    public static final StreamCodec<RegistryFriendlyByteBuf, ObsidianMixerRecipe> STREAM_CODEC = streamCodec(ObsidianMixerRecipe::new);

    public ObsidianMixerRecipe(Ingredient firstItem, Ingredient secondItem, Ingredient thirdItem, Ingredient fourthItem, int time, ItemStackTemplate result) {
        super(firstItem, secondItem, thirdItem, fourthItem, time, result);
    }

    public static Optional<RecipeHolder<ObsidianMixerRecipe>> find(Level level, MixerEntity entity) {
        return findRecipe(ModRecipeTypes.OBSIDIAN_MIXING, level, entity);
    }

    @Override
    public RecipeSerializer<? extends Recipe<MixerRecipeInput>> getSerializer() {
        return ModRecipeTypes.OBSIDIAN_MIXING_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<MixerRecipeInput>> getType() {
        return ModRecipeTypes.OBSIDIAN_MIXING;
    }

    public static final class Type implements RecipeType<ObsidianMixerRecipe> {
        private Type() {
        }

        public static final Type INSTANCE = new Type();
        public static final String ID = "obsidian_mixing";
    }
}
