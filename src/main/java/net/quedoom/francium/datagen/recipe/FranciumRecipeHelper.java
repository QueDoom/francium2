package net.quedoom.francium.datagen.recipe;

import net.minecraft.advancements.Criterion;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.init.ModItems;
import net.quedoom.francium.recipe.BrickOvenRecipe;
import net.quedoom.francium.util.soup.Soup;
import net.quedoom.quet.misc.GetPath;

import java.util.Arrays;
import java.util.Optional;

public record FranciumRecipeHelper(RecipeProvider provider, RecipeOutput output, String namespace) {
    public void anvilCompacting(ItemLike item, int xByX, Block block, ItemLike result) {
        new BasicPressingRecipeBuilder(RecipeCategory.MISC, Ingredient.of(item), xByX * xByX, block, new ItemStackTemplate(result.asItem()))
                .unlockedBy(RecipeProvider.getHasName(block.asItem()), provider.has(block.asItem()))
                .save(output, namespace + ":anvil_pressing/basic/" + GetPath.get(result.asItem()))
        ;
    }
    public void anvilCompacting(ItemLike item, int xByX, Block block, ItemLike result, String suffix) {
        new BasicPressingRecipeBuilder(RecipeCategory.MISC, Ingredient.of(item), xByX * xByX, block, new ItemStackTemplate(result.asItem()))
                .unlockedBy(RecipeProvider.getHasName(block.asItem()), provider.has(block.asItem()))
                .save(output, namespace + ":anvil_pressing/basic/" + GetPath.get(result.asItem()) + '_' + suffix)
        ;
    }
    public void anvilWoodenCompacting(ItemLike item, int xByX, ItemLike result) {
        anvilCompacting(item, xByX, ModBlocks.WOODEN_CASING, result);
    }
    public void anvilWoodenCompacting2x2(ItemLike item, ItemLike result) {
        anvilWoodenCompacting(item, 2, result);
    }
    public void anvilWoodenCompacting(ItemLike item, int xByX, ItemLike result, String suffix) {
        anvilCompacting(item, xByX, ModBlocks.WOODEN_CASING, result, suffix);
    }
    public void anvilWoodenCompacting2x2(ItemLike item, ItemLike result, String suffix) {
        anvilWoodenCompacting(item, 2, result, suffix);
    }

    public void blocksAnvilPressing(ItemLike item, int count, Block topBlock, Block bottomBlock, ItemLike result) {
        new TwoBlockPressingRecipeBuilder(RecipeCategory.MISC, Optional.of(Ingredient.of(item)), count, topBlock, bottomBlock, new ItemStackTemplate(result.asItem()))
                .unlockedBy(RecipeProvider.getHasName(item), provider.has(item))
                .save(output, namespace + ":anvil_pressing/twoblock/" + GetPath.get(result.asItem()))
        ;
    }
    public void blocksAnvilPressing(ItemLike item, int count, Block topBlock, Block bottomBlock, ItemLike result, String suffix) {
        new TwoBlockPressingRecipeBuilder(RecipeCategory.MISC, Optional.of(Ingredient.of(item)), count, topBlock, bottomBlock, new ItemStackTemplate(result.asItem()))
                .unlockedBy(RecipeProvider.getHasName(item), provider.has(item))
                .save(output, namespace + ":anvil_pressing/twoblock/" + GetPath.get(result.asItem()) + '_' + suffix)
        ;
    }
    public void blocksAnvilPressing(ItemLike item, Block topBlock, Block bottomBlock, ItemLike result) {
        blocksAnvilPressing(item, 1, topBlock, bottomBlock, result);
    }
    public void blocksAnvilPressing(Block topBlock, Block bottomBlock, ItemLike result) {
        blocksAnvilPressing(ModItems.UNUSED_ITEM_BECAUSE_I_CANT_FIGURE_OUT_HOW_TO_MAKE_OPTIONAL_ITEMS_BECAUSE_IM_STUPID, 1, topBlock, bottomBlock, result);
    }
    public void blocksAnvilPressing(ItemLike item, Block topBlock, Block bottomBlock, ItemLike result, String suffix) {
        blocksAnvilPressing(item, 1, topBlock, bottomBlock, result, suffix);
    }
    public void blocksAnvilPressing(Block topBlock, Block bottomBlock, ItemLike result, String suffix) {
        blocksAnvilPressing(ModItems.UNUSED_ITEM_BECAUSE_I_CANT_FIGURE_OUT_HOW_TO_MAKE_OPTIONAL_ITEMS_BECAUSE_IM_STUPID, 1, topBlock, bottomBlock, result, suffix);
    }

    private void twoBlockCore(Optional<Ingredient> ingredient, int count,
                              Block topBlock, Block bottomBlock, Block bottomBlockStorage,
                              ItemLike result, int countResult,
                              String unlockName, Criterion<?> criterion, String suffixx) {
        String base = namespace + ":anvil_pressing/twoblock/" + GetPath.get(result.asItem());
        String suffix = suffixx == null ? "" : "_" + suffixx;

        TwoBlockPressingRecipeBuilder normal = new TwoBlockPressingRecipeBuilder(
                RecipeCategory.MISC, ingredient, count, topBlock, bottomBlock,
                new ItemStackTemplate(result.asItem(), countResult));
        TwoBlockPressingRecipeBuilder container = new TwoBlockPressingRecipeBuilder(
                RecipeCategory.MISC, ingredient, count, topBlock, bottomBlockStorage,
                new ItemStackTemplate(result.asItem(), countResult));

        if (criterion == null) {
            unlockName = RecipeProvider.getHasName(topBlock);
            criterion = provider.has(topBlock);
        }
        normal.unlockedBy(unlockName, criterion);
        container.unlockedBy(unlockName, criterion);

        normal.save(output, base + suffix);
        container.save(output, base + "_container" + suffix);
    }

    public void itemsBlocksAnvilPressing(ItemLike item, int count, Block topBlock, Block bottomBlock,
                                         Block bottomBlockStorage, ItemLike result, int countResult, String suffix) {
        twoBlockCore(Optional.of(Ingredient.of(item)), count, topBlock, bottomBlock, bottomBlockStorage,
                result, countResult, RecipeProvider.getHasName(item), provider.has(item), suffix);
    }

    public void itemsBlocksAnvilPressing(ItemLike item, int count, Block topBlock, Block bottomBlock,
                                         Block bottomBlockStorage, ItemLike result, int countResult) {
        itemsBlocksAnvilPressing(item, count, topBlock, bottomBlock, bottomBlockStorage, result, countResult, null);
    }

    public void itemsBlocksAnvilPressing(ItemLike item, int count, Block topBlock, Block bottomBlock,
                                         Block bottomBlockStorage, ItemLike result, String suffix) {
        itemsBlocksAnvilPressing(item, count, topBlock, bottomBlock, bottomBlockStorage, result, 1, suffix);
    }

    public void itemsBlocksAnvilPressing(ItemLike item, int count, Block topBlock, Block bottomBlock,
                                         Block bottomBlockStorage, ItemLike result) {
        itemsBlocksAnvilPressing(item, count, topBlock, bottomBlock, bottomBlockStorage, result, 1, null);
    }

    public void itemsBlocksAnvilPressing(ItemLike item, Block topBlock, Block bottomBlock,
                                         Block bottomBlockStorage, ItemLike result, int countResult, String suffix) {
        itemsBlocksAnvilPressing(item, 1, topBlock, bottomBlock, bottomBlockStorage, result, countResult, suffix);
    }

    public void itemsBlocksAnvilPressing(ItemLike item, Block topBlock, Block bottomBlock,
                                         Block bottomBlockStorage, ItemLike result, int countResult) {
        itemsBlocksAnvilPressing(item, 1, topBlock, bottomBlock, bottomBlockStorage, result, countResult, null);
    }

    public void itemsBlocksAnvilPressing(ItemLike item, Block topBlock, Block bottomBlock,
                                         Block bottomBlockStorage, ItemLike result, String suffix) {
        itemsBlocksAnvilPressing(item, 1, topBlock, bottomBlock, bottomBlockStorage, result, 1, suffix);
    }

    public void itemsBlocksAnvilPressing(ItemLike item, Block topBlock, Block bottomBlock,
                                         Block bottomBlockStorage, ItemLike result) {
        itemsBlocksAnvilPressing(item, 1, topBlock, bottomBlock, bottomBlockStorage, result, 1, null);
    }

    public void itemsBlocksAnvilPressing(TagKey<Item> items, int count, Block topBlock, Block bottomBlock,
                                         Block bottomBlockStorage, ItemLike result, int countResult, String suffix) {
        twoBlockCore(Optional.of(provider.tag(items)), count, topBlock, bottomBlock, bottomBlockStorage,
                result, countResult, "has_" + GetPath.get(result.asItem()), provider.has(items), suffix);
    }

    public void itemsBlocksAnvilPressing(TagKey<Item> items, int count, Block topBlock, Block bottomBlock,
                                         Block bottomBlockStorage, ItemLike result, int countResult) {
        itemsBlocksAnvilPressing(items, count, topBlock, bottomBlock, bottomBlockStorage, result, countResult, null);
    }

    public void itemsBlocksAnvilPressing(TagKey<Item> items, int count, Block topBlock, Block bottomBlock,
                                         Block bottomBlockStorage, ItemLike result, String suffix) {
        itemsBlocksAnvilPressing(items, count, topBlock, bottomBlock, bottomBlockStorage, result, 1, suffix);
    }

    public void itemsBlocksAnvilPressing(TagKey<Item> items, int count, Block topBlock, Block bottomBlock,
                                         Block bottomBlockStorage, ItemLike result) {
        itemsBlocksAnvilPressing(items, count, topBlock, bottomBlock, bottomBlockStorage, result, 1, null);
    }

    public void itemsBlocksAnvilPressing(Block topBlock, Block bottomBlock, Block bottomBlockStorage,
                                         ItemLike result, int countResult, String suffix) {
        twoBlockCore(Optional.empty(), 1, topBlock, bottomBlock, bottomBlockStorage,
                result, countResult, null, null, suffix);
    }

    public void itemsBlocksAnvilPressing(Block topBlock, Block bottomBlock, Block bottomBlockStorage,
                                         ItemLike result, int countResult) {
        itemsBlocksAnvilPressing(topBlock, bottomBlock, bottomBlockStorage, result, countResult, null);
    }

    public void itemsBlocksAnvilPressing(Block topBlock, Block bottomBlock, Block bottomBlockStorage,
                                         ItemLike result, String suffix) {
        itemsBlocksAnvilPressing(topBlock, bottomBlock, bottomBlockStorage, result, 1, suffix);
    }

    public void itemsBlocksAnvilPressing(Block topBlock, Block bottomBlock, Block bottomBlockStorage,
                                         ItemLike result) {
        itemsBlocksAnvilPressing(topBlock, bottomBlock, bottomBlockStorage, result, 1, null);
    }

    public void itemsAnvilPressing(ItemLike item, int count, Block block, Block containerBlock, ItemLike result) {
        new BasicPressingRecipeBuilder(RecipeCategory.MISC, Ingredient.of(item), count, block, new ItemStackTemplate(result.asItem()))
                .unlockedBy(RecipeProvider.getHasName(item), provider.has(item))
                .save(output, namespace + ":anvil_pressing/basic/" + GetPath.get(result.asItem()));
        new BasicPressingRecipeBuilder(RecipeCategory.MISC, Ingredient.of(item), count, containerBlock, new ItemStackTemplate(result.asItem()))
                .unlockedBy(RecipeProvider.getHasName(item), provider.has(item))
                .save(output, namespace + ":anvil_pressing/basic/" + GetPath.get(result.asItem()) + "_container");
    }

    public void itemsAnvilPressing(ItemLike item, int count, Block block, Block containerBlock, ItemLike result, String suffix) {
        new BasicPressingRecipeBuilder(RecipeCategory.MISC, Ingredient.of(item), count, block, new ItemStackTemplate(result.asItem()))
                .unlockedBy(RecipeProvider.getHasName(item), provider.has(item))
                .save(output, namespace + ":anvil_pressing/basic/" + GetPath.get(result.asItem()) + '_' + suffix);
        new BasicPressingRecipeBuilder(RecipeCategory.MISC, Ingredient.of(item), count, containerBlock, new ItemStackTemplate(result.asItem()))
                .unlockedBy(RecipeProvider.getHasName(item), provider.has(item))
                .save(output, namespace + ":anvil_pressing/basic/" + GetPath.get(result.asItem()) + "_container_" + suffix);
    }
    public void burning(Block block, float chance, BlockState result, String suffix) {
        new BurningRecipeBuilder(RecipeCategory.MISC, block, chance, result)
                .unlockedBy(RecipeProvider.getHasName(block), provider.has(block))
                .save(output, namespace + ":burning/" + GetPath.get(result.getBlock()) + '_' + suffix);
    }
    public void burning(Block block, float chance, BlockState result) {
        new BurningRecipeBuilder(RecipeCategory.MISC, block, chance, result)
                .unlockedBy(RecipeProvider.getHasName(block), provider.has(block))
                .save(output, namespace + ":burning/" + GetPath.get(result.getBlock()));
    }
    public void blowing(Block block, BlockState result, String suffix) {
        new BlowingRecipeBuilder(RecipeCategory.MISC, block, result)
                .unlockedBy(RecipeProvider.getHasName(block), provider.has(block))
                .save(output, namespace + ":blowing/" + GetPath.get(result.getBlock()) + '_' + suffix);
    }
    public void blowing(Block block, BlockState result) {
        new BlowingRecipeBuilder(RecipeCategory.MISC, block, result)
                .unlockedBy(RecipeProvider.getHasName(block), provider.has(block))
                .save(output, namespace + ":blowing/" + GetPath.get(result.getBlock()));
    }
    public void obsidianMixing(ItemLike firstItem, ItemLike secondItem, ItemLike thirdItem, ItemLike fourthItem, int time, ItemLike result, String suffix) {
        obsidianMixing(firstItem, secondItem, thirdItem, fourthItem, time, result, 1, suffix);
    }
    public void obsidianMixing(ItemLike firstItem, ItemLike secondItem, ItemLike thirdItem, ItemLike fourthItem, int time, ItemLike result) {
        obsidianMixing(firstItem, secondItem, thirdItem, fourthItem, time, result, 1);
    }
    public void obsidianMixing(ItemLike firstItem, ItemLike secondItem, ItemLike thirdItem, ItemLike fourthItem, int time, ItemLike result, int count, String suffix) {
        new ObsidianMixingRecipeBuilder(RecipeCategory.MISC, Ingredient.of(firstItem), Ingredient.of(secondItem), Ingredient.of(thirdItem), Ingredient.of(fourthItem), time, new ItemStackTemplate(result.asItem(), count))
                .unlockedBy(RecipeProvider.getHasName(firstItem), provider.has(firstItem))
                .save(output, namespace + ":obsidian_mixing/" + GetPath.get(result.asItem()) + '_' + suffix);
    }
    public void obsidianMixing(ItemLike firstItem, ItemLike secondItem, ItemLike thirdItem, ItemLike fourthItem, int time, ItemLike result, int count) {
        new ObsidianMixingRecipeBuilder(RecipeCategory.MISC, Ingredient.of(firstItem), Ingredient.of(secondItem), Ingredient.of(thirdItem), Ingredient.of(fourthItem), time, new ItemStackTemplate(result.asItem(), count))
                .unlockedBy(RecipeProvider.getHasName(firstItem), provider.has(firstItem));
    }
    public void bedrockMixing(ItemLike firstItem, ItemLike secondItem, ItemLike thirdItem, ItemLike fourthItem, int time, ItemLike result, String suffix) {
        bedrockMixing(firstItem, secondItem, thirdItem, fourthItem, time, result, 1, suffix);
    }
    public void bedrockMixing(ItemLike firstItem, ItemLike secondItem, ItemLike thirdItem, ItemLike fourthItem, int time, ItemLike result) {
        bedrockMixing(firstItem, secondItem, thirdItem, fourthItem, time, result, 1);
    }
    public void bedrockMixing(ItemLike firstItem, ItemLike secondItem, ItemLike thirdItem, ItemLike fourthItem, int time, ItemLike result, int count, String suffix) {
        new BedrockMixingRecipeBuilder(RecipeCategory.MISC, Ingredient.of(firstItem), Ingredient.of(secondItem), Ingredient.of(thirdItem), Ingredient.of(fourthItem), time, new ItemStackTemplate(result.asItem(), count))
                .unlockedBy(RecipeProvider.getHasName(firstItem), provider.has(firstItem))
                .save(output, namespace + ":bedrock_mixing/" + GetPath.get(result.asItem()) + '_' + suffix);
    }
    public void bedrockMixing(ItemLike firstItem, ItemLike secondItem, ItemLike thirdItem, ItemLike fourthItem, int time, ItemLike result, int count) {
        new BedrockMixingRecipeBuilder(RecipeCategory.MISC, Ingredient.of(firstItem), Ingredient.of(secondItem), Ingredient.of(thirdItem), Ingredient.of(fourthItem), time, new ItemStackTemplate(result.asItem(), count))
                .unlockedBy(RecipeProvider.getHasName(firstItem), provider.has(firstItem))
                .save(output, namespace + ":bedrock_mixing/" + GetPath.get(result.asItem()));
    }

    public void bedrockMixing(Ingredient firstItem, Ingredient secondItem, Ingredient thirdItem, Ingredient fourthItem, int time, ItemLike result, String suffix) {
        bedrockMixing(firstItem, secondItem, thirdItem, fourthItem, time, result, 1, suffix);
    }
    public void bedrockMixing(Ingredient firstItem, Ingredient secondItem, Ingredient thirdItem, Ingredient fourthItem, int time, ItemLike result) {
        bedrockMixing(firstItem, secondItem, thirdItem, fourthItem, time, result, 1);
    }
    public void bedrockMixing(Ingredient firstItem, Ingredient secondItem, Ingredient thirdItem, Ingredient fourthItem, int time, ItemLike result, int count, String suffix) {
        new BedrockMixingRecipeBuilder(RecipeCategory.MISC, firstItem, secondItem, thirdItem, fourthItem, time, new ItemStackTemplate(result.asItem(), count))
                .unlockedBy(RecipeProvider.getHasName(firstItem.values.get(0).value()), provider.has(firstItem.values.get(0).value()))
                .save(output, namespace + ":bedrock_mixing/" + GetPath.get(result.asItem()) + '_' + suffix);
    }
    public void bedrockMixing(Ingredient firstItem, Ingredient secondItem, Ingredient thirdItem, Ingredient fourthItem, int time, ItemLike result, int count) {
        new BedrockMixingRecipeBuilder(RecipeCategory.MISC, firstItem, secondItem, thirdItem, fourthItem, time, new ItemStackTemplate(result.asItem(), count))
                .unlockedBy(RecipeProvider.getHasName(firstItem.values.get(0).value()), provider.has(firstItem.values.get(0).value()))
                .save(output, namespace + ":bedrock_mixing/" + GetPath.get(result.asItem()));
    }

    public void bedrockCrushing(Ingredient item, ItemLike name, double fallDistance, ItemLike result, int count) {
        new BedrockCrushingRecipeBuilder(RecipeCategory.MISC, item, fallDistance, new ItemStackTemplate(result.asItem(), count))
                .unlockedBy(GetPath.get(name.asItem()), provider.has(name))
                .save(output, namespace + ":bedrock_crushing/" + GetPath.get(result.asItem()));
    }
    public void bedrockCrushing(Ingredient item, TagKey<Item> name, String has, double fallDistance, ItemLike result, int count) {
        new BedrockCrushingRecipeBuilder(RecipeCategory.MISC, item, fallDistance, new ItemStackTemplate(result.asItem(), count))
                .unlockedBy(has, provider.has(name))
                .save(output, namespace + ":bedrock_crushing/" + GetPath.get(result.asItem()));
    }
    public void bedrockCrushing(ItemLike item, double fallDistance, ItemLike result, int count) {
        bedrockCrushing(Ingredient.of(item), item, fallDistance, result, count);
    }
    public void bedrockCrushing(TagKey<Item> items, double fallDistance, ItemLike result, int count) {
        bedrockCrushing(provider.tag(items), items, "has", fallDistance, result, count);
    }

    public void brickOven(Ingredient ingredient, ItemLike name, int cookingTime, ItemStackTemplate result) {
        new BrickOvenRecipeBuilder(ingredient, cookingTime, result)
                .unlockedBy(GetPath.get(name.asItem()), provider.has(name))
                .save(output, namespace + ":brick_oven/" + GetPath.get(result.item().value()));
    }
    public void brickOven(TagKey<Item> tag, ItemLike name, int cookingTime, ItemStackTemplate result) {
        new BrickOvenRecipeBuilder(provider.tag(tag), cookingTime, result)
                .unlockedBy(GetPath.get(name.asItem()), provider.has(name))
                .save(output, namespace + ":brick_oven/" + GetPath.get(result.item().value()));
    }
    public void brickOven(ItemLike item, int cookingTime, ItemLike result) {
        brickOven(Ingredient.of(item), item, cookingTime, new ItemStackTemplate(result.asItem()));
    }
    public void brickOven(ItemLike result, int cookingTime, ItemLike... inputs) {
        brickOven(Ingredient.of(inputs), Arrays.asList(inputs).getFirst(), cookingTime, new ItemStackTemplate(result.asItem()));
    }
    public void brickOven(Ingredient ingredient, ItemLike name, int cookingTime, ItemStackTemplate result, String suffix) {
        new BrickOvenRecipeBuilder(ingredient, cookingTime, result)
                .unlockedBy(GetPath.get(name.asItem()), provider.has(name))
                .save(output, namespace + ":brick_oven/" + GetPath.get(result.item().value()) + "_" + suffix);
    }
    public void brickOven(TagKey<Item> tag, ItemLike name, int cookingTime, ItemStackTemplate result, String suffix) {
        new BrickOvenRecipeBuilder(provider.tag(tag), cookingTime, result)
                .unlockedBy(GetPath.get(name.asItem()), provider.has(name))
                .save(output, namespace + ":brick_oven/" + GetPath.get(result.item().value()) + "_" + suffix);
    }
    public void brickOven(ItemLike item, int cookingTime, ItemLike result, String suffix) {
        brickOven(Ingredient.of(item), item, cookingTime, new ItemStackTemplate(result.asItem()), suffix);
    }
    public void brickOven(ItemLike result, int cookingTime, String suffix, ItemLike... inputs) {
        brickOven(Ingredient.of(inputs), Arrays.asList(inputs).getFirst(), cookingTime, new ItemStackTemplate(result.asItem()), suffix);
    }
    public PotCookingRecipeBuilder potCooking(Soup result, ItemLike itemResult, int cookingTime) {
        return new PotCookingRecipeBuilder(itemResult, result, cookingTime, namespace);
    }
 }
