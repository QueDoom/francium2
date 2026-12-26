package net.quedoom.francium.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.quedoom.francium.block.entity.MixerEntity;
import net.quedoom.francium.init.ModRecipeTypes;

import java.util.Optional;

public class BedrockMixerRecipe extends HeatedMixerRecipe {
    public static final MapCodec<BedrockMixerRecipe> CODEC = codec(BedrockMixerRecipe::new);
    public static final StreamCodec<RegistryFriendlyByteBuf, BedrockMixerRecipe> STREAM_CODEC = streamCodec(BedrockMixerRecipe::new);

    public BedrockMixerRecipe(Ingredient firstItem, Ingredient secondItem, Ingredient thirdItem, Ingredient fourthItem, int time, ItemStackTemplate result) {
        super(firstItem, secondItem, thirdItem, fourthItem, time, result);
    }

    public static Optional<RecipeHolder<BedrockMixerRecipe>> find(Level level, MixerEntity entity) {
        return findRecipe(ModRecipeTypes.BEDROCK_MIXING, level, entity);
    }

    @Override
    public RecipeSerializer<? extends Recipe<MixerRecipeInput>> getSerializer() {
        return ModRecipeTypes.BEDROCK_MIXING_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<MixerRecipeInput>> getType() {
        return ModRecipeTypes.BEDROCK_MIXING;
    }

    public static final class Type implements RecipeType<BedrockMixerRecipe> {
        private Type() {
        }

        public static final Type INSTANCE = new Type();
        public static final String ID = "bedrock_mixing";
    }
}
