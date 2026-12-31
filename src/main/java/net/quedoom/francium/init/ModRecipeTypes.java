package net.quedoom.francium.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.*;
import net.quedoom.francium.Francium;
import net.quedoom.francium.recipe.*;

public class ModRecipeTypes {

    public static final RecipeSerializer<WoodenMergingRecipe> WOODEN_MERGING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Francium.of(WoodenMergingRecipe.Type.ID),
            new RecipeSerializer<>(WoodenMergingRecipe.CODEC, WoodenMergingRecipe.STREAM_CODEC)
    );

    public static final RecipeType<WoodenMergingRecipe> WOODEN_MERGING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Francium.of(WoodenMergingRecipe.Type.ID),
            new RecipeType<WoodenMergingRecipe>() {
                @Override
                public String toString() {
                    return WoodenMergingRecipe.Type.ID;
                }
            }
    );

//    public static final RecipeType<WoodenMergingRecipe> WOODEN_MERGING = createRecipeType("wooden_merging", WoodenMergingRecipe.Type.INSTANCE);

    public static final RecipeSerializer<DeepMergingRecipe> DEEP_MERGING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Francium.of(DeepMergingRecipe.Type.ID),
            new RecipeSerializer<>(DeepMergingRecipe.CODEC, DeepMergingRecipe.STREAM_CODEC)
    );

    public static final RecipeType<DeepMergingRecipe> DEEP_MERGING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Francium.of(DeepMergingRecipe.Type.ID),
            new RecipeType<DeepMergingRecipe>() {
                @Override
                public String toString() {
                    return DeepMergingRecipe.Type.ID;
                }
            }
    );

    public static final RecipeSerializer<BasicAnvilPressingRecipe> BASIC_ANVIL_PRESSING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Francium.of(BasicAnvilPressingRecipe.Type.ID),
            new RecipeSerializer<>(BasicAnvilPressingRecipe.CODEC, BasicAnvilPressingRecipe.STREAM_CODEC)
    );

    public static final RecipeType<BasicAnvilPressingRecipe> BASIC_ANVIL_PRESSING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Francium.of(BasicAnvilPressingRecipe.Type.ID),
            new RecipeType<BasicAnvilPressingRecipe>() {
                @Override
                public String toString() {
                    return BasicAnvilPressingRecipe.Type.ID;
                }
            }
    );

    public static final RecipeSerializer<TwoBlockAnvilPressingRecipe> TWO_BLOCK_ANVIL_PRESSING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Francium.of(TwoBlockAnvilPressingRecipe.Type.ID),
            new RecipeSerializer<>(TwoBlockAnvilPressingRecipe.CODEC, TwoBlockAnvilPressingRecipe.STREAM_CODEC)
    );

    public static final RecipeType<TwoBlockAnvilPressingRecipe> TWO_BLOCK_ANVIL_PRESSING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Francium.of(TwoBlockAnvilPressingRecipe.Type.ID),
            new RecipeType<TwoBlockAnvilPressingRecipe>() {
                @Override
                public String toString() {
                    return TwoBlockAnvilPressingRecipe.Type.ID;
                }
            }
    );

    public static final RecipeSerializer<GlueMixingRecipe> GLUE_MIXING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Francium.of(GlueMixingRecipe.Type.ID),
            new RecipeSerializer<>(GlueMixingRecipe.CODEC, GlueMixingRecipe.STREAM_CODEC)
    );

    public static final RecipeType<GlueMixingRecipe> GLUE_MIXING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Francium.of(GlueMixingRecipe.Type.ID),
            new RecipeType<GlueMixingRecipe>() {
                @Override
                public String toString() {
                    return GlueMixingRecipe.Type.ID;
                }
            }
    );

    public static final RecipeSerializer<ObsidianMixerRecipe> OBSIDIAN_MIXING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Francium.of(ObsidianMixerRecipe.Type.ID),
            new RecipeSerializer<>(ObsidianMixerRecipe.CODEC, ObsidianMixerRecipe.STREAM_CODEC)
    );

    public static final RecipeType<ObsidianMixerRecipe> OBSIDIAN_MIXING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Francium.of(ObsidianMixerRecipe.Type.ID),
            new RecipeType<ObsidianMixerRecipe>() {
                @Override
                public String toString() {
                    return ObsidianMixerRecipe.Type.ID;
                }
            }
    );

    public static final RecipeSerializer<BedrockMixerRecipe> BEDROCK_MIXING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Francium.of(BedrockMixerRecipe.Type.ID),
            new RecipeSerializer<>(BedrockMixerRecipe.CODEC, BedrockMixerRecipe.STREAM_CODEC)
    );

    public static final RecipeType<BedrockMixerRecipe> BEDROCK_MIXING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Francium.of(BedrockMixerRecipe.Type.ID),
            new RecipeType<BedrockMixerRecipe>() {
                @Override
                public String toString() {
                    return BedrockMixerRecipe.Type.ID;
                }
            }
    );

    public static final RecipeSerializer<TradingRecipe> TRADING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Francium.of(TradingRecipe.Type.ID),
            new RecipeSerializer<>(TradingRecipe.CODEC, TradingRecipe.STREAM_CODEC)
    );

    public static final RecipeType<TradingRecipe> TRADING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Francium.of(TradingRecipe.Type.ID),
            new RecipeType<TradingRecipe>() {
                @Override
                public String toString() {
                    return TradingRecipe.Type.ID;
                }
            }
    );

    public static final RecipeSerializer<BurningRecipe> BURNING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Francium.of(BurningRecipe.Type.ID),
            new RecipeSerializer<>(BurningRecipe.CODEC, BurningRecipe.STREAM_CODEC)
    );

    public static final RecipeType<BurningRecipe> BURNING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Francium.of(BurningRecipe.Type.ID),
            new RecipeType<BurningRecipe>() {
                @Override
                public String toString() {
                    return BurningRecipe.Type.ID;
                }
            }
    );

    public static final RecipeSerializer<BlowingRecipe> BLOWING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Francium.of(BlowingRecipe.Type.ID),
            new RecipeSerializer<>(BlowingRecipe.CODEC, BlowingRecipe.STREAM_CODEC)
    );

    public static final RecipeType<BlowingRecipe> BLOWING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Francium.of(BlowingRecipe.Type.ID),
            new RecipeType<BlowingRecipe>() {
                @Override
                public String toString() {
                    return BlowingRecipe.Type.ID;
                }
            }
    );

    public static final RecipeType<BedrockCrushingRecipe> BEDROCK_CRUSHING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Francium.of(BedrockCrushingRecipe.Type.ID),
            new RecipeType<BedrockCrushingRecipe>() {
                @Override
                public String toString() {
                    return BedrockCrushingRecipe.Type.ID;
                }
            }
    );

    public static final RecipeSerializer<BedrockCrushingRecipe> BEDROCK_CRUSHING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Francium.of(BedrockCrushingRecipe.Type.ID),
            new RecipeSerializer<>(BedrockCrushingRecipe.CODEC, BedrockCrushingRecipe.STREAM_CODEC)
    );

    public static final RecipeType<ChiselingRecipe> CHISELING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Francium.of(ChiselingRecipe.Type.ID),
            new RecipeType<ChiselingRecipe>() {
                @Override
                public String toString() {
                    return ChiselingRecipe.Type.ID;
                }
            }
    );

    public static final RecipeSerializer<ChiselingRecipe> CHISELING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Francium.of(ChiselingRecipe.Type.ID),
            new RecipeSerializer<>(ChiselingRecipe.CODEC, ChiselingRecipe.STREAM_CODEC)
    );

    public static final RecipeType<BrickOvenRecipe> BRICK_OVEN = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Francium.of(BrickOvenRecipe.Type.ID),
            new RecipeType<BrickOvenRecipe>() {
                @Override
                public String toString() {
                    return BrickOvenRecipe.Type.ID;
                }
            }
    );

    public static final RecipeSerializer<BrickOvenRecipe> BRICK_OVEN_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Francium.of(BrickOvenRecipe.Type.ID),
            new RecipeSerializer<>(BrickOvenRecipe.CODEC, BrickOvenRecipe.STREAM_CODEC)
    );

    public static final RecipeType<PotCookingRecipe> POT_COOKING = Registry.register(
            BuiltInRegistries.RECIPE_TYPE,
            Francium.of(PotCookingRecipe.Type.ID),
            new RecipeType<PotCookingRecipe>() {
                @Override
                public String toString() {
                    return PotCookingRecipe.Type.ID;
                }
            }
    );

    public static final RecipeSerializer<PotCookingRecipe> POT_COOKING_SERIALIZER = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER,
            Francium.of(PotCookingRecipe.Type.ID),
            new RecipeSerializer<>(PotCookingRecipe.CODEC, PotCookingRecipe.STREAM_CODEC)
    );





    public static void registerRecipeTypes() {}

}
