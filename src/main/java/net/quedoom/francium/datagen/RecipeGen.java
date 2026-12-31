package net.quedoom.francium.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.*;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.quedoom.francium.Francium;
import net.quedoom.francium.datagen.recipe.*;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.init.ModItems;
import net.quedoom.francium.init.ModParticles;
import net.quedoom.francium.init.ModTags;
import net.quedoom.francium.recipe.WoodenMixerGlueType;
import net.quedoom.francium.util.Glue;
import net.quedoom.francium.util.chiseling.Chisel;
import net.quedoom.francium.util.chiseling.SpecialActionType;
import net.quedoom.francium.util.soup.Soup;
import net.quedoom.quet.datagen.recipe.QueTRecipeProvider;
import net.quedoom.quet.misc.GetPath;
import net.quedoom.quet.misc.LocalizedGetPath;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class RecipeGen extends QueTRecipeProvider implements LocalizedGetPath {
    public RecipeGen(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        return new RecipeProvider(registries, output) {
            @Override
            public void buildRecipes() {
                FranciumRecipeHelper recipes = new FranciumRecipeHelper(this, output, Francium.MOD_ID);
                QTRecipeHelper qtRecipe = new QTRecipeHelper(this, output, Francium.MOD_ID);
                ChiselingRecipes chiseling = new ChiselingRecipes(this, output, Francium.MOD_ID);
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

                glueMixing(this, output, WoodenMixerGlueType.NORMAL, 0, Glue.NORMAL, 32);
                glueMixing(this, output, WoodenMixerGlueType.SUPER, 0, Glue.SUPER, 4);
                glueMixing(this, output, WoodenMixerGlueType.ECHO, 1, Glue.ECHO, 4, "2");
                glueMixing(this, output, WoodenMixerGlueType.ECHO, 2, Glue.ECHO, 6, "3");
                glueMixing(this, output, WoodenMixerGlueType.ECHO, 3, Glue.ECHO, 8, "4");
                glueMixing(this, output, WoodenMixerGlueType.VEGAN, 1, Glue.VEGAN, 6, "2");
                glueMixing(this, output, WoodenMixerGlueType.VEGAN, 2, Glue.VEGAN, 8, "3");
                glueMixing(this, output, WoodenMixerGlueType.VEGAN, 3, Glue.VEGAN, 16, "4");
                glueMixing(this, output, WoodenMixerGlueType.STEEL, 0, ModItems.STEEL_IN_A_BOTTLE, 2);

                woodenMerging(this, output, Items.CRAFTING_TABLE, Items.IRON_INGOT, ModItems.WOODEN_PLATE, ModItems.CRAFTING_TOKEN, 1);
                woodenMerging(this, output, Items.FURNACE, Items.IRON_INGOT, ModItems.WOODEN_PLATE, ModItems.SMELTING_TOKEN, 1);
                woodenMerging(this, output, Items.SMITHING_TABLE, Items.IRON_INGOT, ModItems.WOODEN_PLATE, ModItems.SMITHING_TOKEN, 1);
                woodenMerging(this, output, ModItems.TUFF_PILE, ModItems.TUFF_PILE, Glue.NORMAL, ModItems.TUFF_ZONG, 1);

                woodenMerging(this, output, ModItems.SLOT, ModItems.SLOT, Glue.VEGAN, ModItems.STACKED_SLOT, 1);
                woodenMerging(this, output, ModItems.SLOT, ModItems.IRON_ORE_PILE, Glue.VEGAN, ModItems.RAW_SLOT, 1);
                woodenMerging(this, output, ModItems.RAW_SLOT, ModItems.RAW_SLOT, Glue.VEGAN, ModItems.STACKED_RAW_SLOT, 1);

                woodenMerging(this, output, ModItems.CLAY_PILE, ModItems.CLAY_PILE, Glue.NORMAL, Items.CLAY_BALL, 1);
                deepMerging(this, output, Items.CLAY_BALL, ModItems.CLAY_PILE, Items.CLAY_BALL, Glue.NORMAL, Items.CLAY, 1);

                woodenMerging(this, output, ModItems.ANCIENT_ROD, ModItems.STEEL_BOWL, Glue.ECHO, ModItems.POT, 1);
                deepMerging(this, output, ModItems.STEEL_INGOT,  ModItems.STEEL_BOWL, ModItems.STEEL_INGOT, Glue.VEGAN, ModItems.ANCIENT_ROD, ModItems.FRYING_PAN, 1);

                woodenMerging(this, output, ModItems.ANDESITE_ALLOY,  ModItems.ROCK, Glue.VEGAN, ModItems.ANDESITE_COATED_ROCK,    1);
                woodenMerging(this, output, ModItems.DIORITE_ALLOY,   ModItems.ROCK, Glue.VEGAN, ModItems.DIORITE_COATED_ROCK,     1);
                woodenMerging(this, output, ModItems.GRANITE_ALLOY,   ModItems.ROCK, Glue.VEGAN, ModItems.GRANITE_COATED_ROCK,     1);
                woodenMerging(this, output, ModItems.AMETHYST_PASTE,  Items.DIAMOND, Glue.SUPER, ModItems.AMETHYST_COATED_DIAMOND, 1);

                woodenMerging(this, output, ModItems.IRON_DUST, ModItems.IRON_DUST, Glue.VEGAN, Items.IRON_NUGGET, 3);
                deepMerging(this, output, ModItems.COPPER_DUST, ModItems.COPPER_DUST, ModItems.COPPER_DUST, Glue.VEGAN, Items.COPPER_NUGGET, 2);

                deepMerging(this, output, ModItems.ANDESITE_ALLOY,        ModItems.DIORITE_ALLOY,       ModItems.GRANITE_ALLOY,         Glue.VEGAN, ModItems.MINERAL_MIX,                                                    1);
                deepMerging(this, output, ModItems.OBSIDIAN_PASTE,        Items.LEATHER,                ModItems.OBSIDIAN_PASTE,        Glue.SUPER, ModItems.OBSIDIAN_COATED_LEATHER,                                        1);
                deepMerging(this, output, ModItems.CACTUS_PAPER,          ModItems.CACTUS_PAPER,        ModItems.CACTUS_PAPER,          Glue.ECHO,  ModItems.OBSIDIAN_COATED_LEATHER, ModItems.OBSIDIAN_BOOK,                1);
                deepMerging(this, output, ModItems.DIAMOND_DUST,          ModItems.DIAMOND_DUST,        ModItems.DIAMOND_DUST,          Glue.SUPER, ModItems.OBSIDIAN_PASTE,          ModItems.OBSIDIAN_INFUSED_DIAMOND,     1);
                deepMerging(this, output, ModItems.SHARP_DEEPSLATE_ROCK,  ModItems.SHARP_AMETHYST_ROCK, Items.IRON_INGOT,               Glue.MIX,   ModItems.CRAFTING_TOKEN,          ModItems.TOOLBOX,                      1);
                deepMerging(this, output, ModItems.MINERAL_MIX,           ModItems.MINERAL_MIX,         ModItems.MINERAL_MIX,           Glue.SUPER, ModItems.DRIPSTONE_PASTE,         ModItems.DRIPSTONE_COATED_MINERAL_MIX, 2);
                deepMerging(this, output, ModItems.FLATTENED_ENDER_PEARL, ModItems.DENCHO_SHARD,        ModItems.FLATTENED_ENDER_PEARL, Glue.MIX,   ModItems.AMETHYST_PASTE,          ModItems.DASH_ORB,                     1);

                basicAnvilPressing(this, output, ModItems.DRIPSTONE_COATED_MINERAL_MIX, 4, ModBlocks.WOODEN_CASING, ModBlocks.MINERAL_MIX_BLOCK);
                recipes.itemsAnvilPressing(ModItems.CALCITE_PILE, 9, ModBlocks.WOODEN_CASING, ModBlocks.WOODEN_CASING_CONTAINING_ITEMS, ModItems.PACKED_CALCITE);
                recipes.anvilWoodenCompacting2x2(Items.SLIME_BALL, Items.SLIME_BLOCK);
                recipes.itemsAnvilPressing(ModItems.PULP, 1, ModBlocks.WOODEN_CASING, ModBlocks.WOODEN_CASING_CONTAINING_ITEMS, Items.PAPER);
                recipes.itemsBlocksAnvilPressing(ModItems.PULP, 2, ModBlocks.SMOOTH_CACTUS, ModBlocks.STONE_CASING, ModBlocks.STONE_CASING_CONTAINING_ITEMS, ModItems.CACTUS_PAPER);
                basicAnvilPressing(this, output, ModItems.STEEL_INGOT, 3, ModBlocks.STONE_CASING, ModItems.STEEL_BOWL);
                basicAnvilPressing(this, output, ModItems.STEEL_INGOT, 3, ModBlocks.STONE_CASING_CONTAINING_ITEMS, ModItems.STEEL_BOWL, "from_items_casing");
                basicAnvilPressing(this, output, ModBlocks.FORBIDDEN_DUST, 64, ModBlocks.STONE_CASING, ModItems.CORRUPTED_MODEL);
                basicAnvilPressing(this, output, ModBlocks.FORBIDDEN_DUST, 64, ModBlocks.STONE_CASING_CONTAINING_ITEMS, ModItems.CORRUPTED_MODEL, "from_items_casing");
                recipes.itemsAnvilPressing(Items.ENDER_PEARL, 1, ModBlocks.WOODEN_CASING, ModBlocks.WOODEN_CASING_CONTAINING_ITEMS, ModItems.FLATTENED_ENDER_PEARL);
                recipes.itemsAnvilPressing(ModBlocks.STRIPPED_SUGAR_CANE, 1, ModBlocks.WOODEN_CASING, ModBlocks.WOODEN_CASING_CONTAINING_ITEMS, Items.SUGAR);
                recipes.itemsAnvilPressing(ModBlocks.STRIPPED_SUGAR_CANE, 1, ModBlocks.STONE_CASING, ModBlocks.STONE_CASING_CONTAINING_ITEMS, Items.SUGAR, "_stone_casing");

                recipes.itemsBlocksAnvilPressing(ModTags.Items.MAKES_PAPER, 4, Blocks.WATER, ModBlocks.STONE_CASING, ModBlocks.STONE_CASING_CONTAINING_ITEMS, ModItems.PULP);
                recipes.blocksAnvilPressing(Items.HEAVY_CORE, Blocks.SCULK, ModBlocks.STONE_CASING, ModBlocks.HEAVY_SCULK);
                recipes.itemsBlocksAnvilPressing(Items.ECHO_SHARD, 3, ModBlocks.HEAVY_SCULK, ModBlocks.OBSIDIAN_CASING, ModBlocks.OBSIDIAN_CASING_CONTAINING_ITEMS, ModItems.DENCHO_SHARD, 6);
                recipes.blocksAnvilPressing(ModItems.STACKED_RAW_SLOT, 2, ModBlocks.DRIPSTONE_SPIKES, Blocks.DEEPSLATE, ModBlocks.DEEP_MERGER);
                recipes.blocksAnvilPressing(ModItems.STEEL_BOWL, 1, ModBlocks.STEEL_WEDGE, Blocks.OBSIDIAN, ModBlocks.OBSIDIAN_MIXER);

                // bedrock processing
                //recipes.itemsBlocksAnvilPressing(ModBlocks.BEDROCK_CHUNK, ModBlocks.OBSIDIAN_CASING, ModBlocks.OBSIDIAN_CASING_CONTAINING_ITEMS, Blocks.BEDROCK);
                recipes.bedrockCrushing(ModBlocks.BEDROCK_CHUNK, 200, Blocks.BEDROCK, 1);
                recipes.bedrockCrushing(ModBlocks.VOIDSTONE, 335, ModItems.VOIDSTONE_GEM, 3);

                recipes.burning(Blocks.CACTUS, 0.25f, ModBlocks.SMOOTH_CACTUS.defaultBlockState());

                recipes.obsidianMixing(Blocks.OBSIDIAN, Blocks.HONEY_BLOCK, Blocks.HONEY_BLOCK, Blocks.OBSIDIAN, 400, ModItems.OBSIDIAN_PASTE);
                recipes.obsidianMixing(Blocks.AMETHYST_BLOCK, Blocks.HONEY_BLOCK, Blocks.SLIME_BLOCK, Blocks.AMETHYST_BLOCK, 200, ModItems.AMETHYST_PASTE);
                recipes.obsidianMixing(Blocks.DRIPSTONE_BLOCK, Blocks.SLIME_BLOCK, Blocks.SLIME_BLOCK, Blocks.DRIPSTONE_BLOCK, 100, ModItems.DRIPSTONE_PASTE);
                recipes.obsidianMixing(Glue.NORMAL, Glue.VEGAN, Glue.ECHO, Glue.SUPER, 140, Glue.MIX);
                recipes.obsidianMixing(ModItems.ANCIENT_DUST, ModItems.ANCIENT_DUST, ModItems.GOLD_DUST, ModItems.GOLD_DUST, 260, ModItems.NETHERITE_DUST);
                recipes.obsidianMixing(ModItems.GLASS_SHARDS, ModItems.GLASS_SHARDS, ModItems.GLASS_SHARDS, ModItems.GLASS_SHARDS, 140, Items.GLASS);
                recipes.obsidianMixing(ModItems.FIRE_ESSENCE, Items.NETHERRACK, Items.NETHERRACK, ModItems.FIRE_ESSENCE, 60, Items.MAGMA_BLOCK);
                recipes.obsidianMixing(ModItems.GLASS_SHARDS, Items.MAGMA_CREAM, Items.MAGMA_CREAM, Items.MAGMA_BLOCK, 200, Glue.NETHER, 6);

                recipes.bedrockMixing(ModItems.LAPIS_ESSENCE, ModItems.FIRE_ESSENCE, ModItems.ANOTHER_OFF_BLUE_DYE, Glue.SUPER, 120, ModBlocks.MINERAL_MIX_BLOCK);

                // region chiseling
                chiseling.special(Chisel.CAN_BREAK_ALL.get(), ModBlocks.WOODEN_CASING_WITH_HEAVY_ANVIL, SpecialActionType.WOODEN_CASING_WITH_HEAVY_ANVIL).save();
                chiseling.special(Chisel.CAN_BREAK_ALL.get(), ModBlocks.THICK_APPLE, SpecialActionType.EIGHTHS_EATABLE_BLOCK).save();
                chiseling.special(Chisel.CAN_BREAK_ALL.get(), ModBlocks.THICK_BEETROOT, SpecialActionType.EIGHTHS_EATABLE_BLOCK).save();
                chiseling.special(Chisel.CAN_BREAK_ALL.get(), ModBlocks.THICK_CARROT, SpecialActionType.EIGHTHS_EATABLE_BLOCK).save();
                chiseling.special(Chisel.CAN_BREAK_ALL.get(), ModBlocks.THICK_POTATO, SpecialActionType.EIGHTHS_EATABLE_BLOCK).save();
                chiseling.special(Chisel.CAN_BREAK_ALL.get(), Blocks.PUMPKIN, SpecialActionType.EIGHTHS_EATABLE_BLOCK).save();
                chiseling.special(Chisel.CAN_BREAK_ALL.get(), Blocks.MELON, SpecialActionType.EIGHTHS_EATABLE_BLOCK).save();
                chiseling.special(Chisel.ALL.get(), ModBlocks.BEDROCK_PLATEAU, SpecialActionType.BEDROCK_PLATEAU).save();
                chiseling.special(Chisel.ALL.get(), ModBlocks.ANCIENT_BUNS, SpecialActionType.ANCIENT_BUNS).save();

                chiseling.special(Chisel.ALL.get(), ModBlocks.WOODEN_CASING_CONTAINING_BLOCK, SpecialActionType.BLOCK_CONTAINING_BLOCK).save();
                chiseling.special(Chisel.ALL.get(), ModBlocks.WOODEN_CASING_CONTAINING_ITEMS, SpecialActionType.BLOCK_CONTAINING_ITEMS).save();
                chiseling.special(Chisel.ALL.get(), ModBlocks.STONE_CASING_CONTAINING_BLOCK, SpecialActionType.BLOCK_CONTAINING_BLOCK).save();
                chiseling.special(Chisel.ALL.get(), ModBlocks.STONE_CASING_CONTAINING_ITEMS, SpecialActionType.BLOCK_CONTAINING_ITEMS).save();
                chiseling.special(Chisel.ALL.get(), ModBlocks.OBSIDIAN_CASING_CONTAINING_BLOCK, SpecialActionType.BLOCK_CONTAINING_BLOCK).save();
                chiseling.special(Chisel.ALL.get(), ModBlocks.OBSIDIAN_CASING_CONTAINING_ITEMS, SpecialActionType.BLOCK_CONTAINING_ITEMS).save();
                chiseling.special(Chisel.CAN_BREAK_ALL.get(), ModBlocks.BEDROCK_CASING_CONTAINING_BLOCK, SpecialActionType.BLOCK_CONTAINING_BLOCK).save();
                chiseling.special(Chisel.CAN_BREAK_ALL.get(), ModBlocks.BEDROCK_CASING_CONTAINING_ITEMS, SpecialActionType.BLOCK_CONTAINING_ITEMS).save();

                chiseling.chisel(Chisel.CAN_BREAK_ALL.get(), Blocks.AIR)
                        .when(ChiselingRecipes.If.biome(Biomes.THE_END))
                        .onSuccess(ChiselingRecipes.Do.drop(ModBlocks.VOIDSTONE.asItem()), ChiselingRecipes.Do.place(ModBlocks.SMALL_RIP_IN_REALITY), ChiselingRecipes.Do.playCustomSound(SoundEvents.GENERIC_EXPLODE.value()),
                                ChiselingRecipes.Do.summonParticle(ModParticles.OPEN_RIFT_PARTICLE), ChiselingRecipes.Do.summonParticle(ParticleTypes.EXPLOSION, 0,0,0, 0.5d, 0.5d, 0.5d, 10, 0)).noSound()
                        .when(ChiselingRecipes.If.canChiselEverything())
                        .save();

                chiseling.chisel(Chisel.VOIDSTONE.get(), ModBlocks.SMALL_RIP_IN_REALITY)
                        .onSuccess(ChiselingRecipes.Do.place(ModBlocks.STEEL_BLOCK)).noDrop()
                        .onFailure().fail()
                        .when(ChiselingRecipes.If.canChiselEverything())
                        .save();

                chiseling.chisel(Chisel.ALL.get(), ModBlocks.BEDROCK_CHUNK)
                        .drop(ModBlocks.BEDROCK_CHUNK.asItem())
                        .onFailure().fail()
                        .save();
                // endregion chiseling

                recipes.brickOven(ModItems.SAND_PILE, 50, ModItems.GLASS_SHARDS);
                recipes.brickOven(ModItems.IRON_ORE_PILE, 200, ModItems.IRON_DUST);
                woodenMerging(this, output,
                        ModItems.IRON_DUST, ModItems.IRON_DUST, Glue.VEGAN.asItem(), Items.IRON_INGOT, 1);
                recipes.brickOven(ModItems.COPPER_ORE_PILE, 200, ModItems.COPPER_DUST);
                deepMerging(this, output,
                        ModItems.COPPER_DUST, ModItems.COPPER_DUST, ModItems.COPPER_DUST, Glue.VEGAN.asItem(), Items.COPPER_INGOT, 1);
                recipes.brickOven(ModItems.STEEL_DUST, 200, ModItems.STEEL_INGOT);

                registerMetalMixing(recipes, this,
                        Items.IRON_ORE, Items.DEEPSLATE_IRON_ORE, Items.RAW_IRON, Items.RAW_IRON_BLOCK,
                        ModItems.IRON_ORE_PILE, ModItems.DEEPSLATE_IRON_ORE_PILE, ModItems.IRON_DUST,
                        Items.IRON_INGOT, Items.IRON_BLOCK);

                registerMetalMixing(recipes, this,
                        Items.GOLD_ORE, Items.DEEPSLATE_GOLD_ORE, Items.RAW_GOLD, Items.RAW_GOLD_BLOCK,
                        ModItems.GOLD_ORE_PILE, ModItems.DEEPSLATE_GOLD_ORE_PILE, ModItems.GOLD_DUST,
                        Items.GOLD_INGOT, ModBlocks.ALLOWED_GOLD_BLOCK.asItem());

                registerMetalMixing(recipes, this,
                        Items.COPPER_ORE, Items.DEEPSLATE_COPPER_ORE, Items.RAW_COPPER, Items.RAW_COPPER_BLOCK,
                        ModItems.COPPER_ORE_PILE, ModItems.DEEPSLATE_COPPER_ORE_PILE, ModItems.COPPER_DUST,
                        Items.COPPER_INGOT, ModBlocks.ALLOWED_COPPER_BLOCK.asItem());
                recipes.obsidianMixing(ModItems.RAW_COPPER_CLUMP, ModItems.RAW_COPPER_CLUMP, ModItems.RAW_COPPER_CLUMP, ModItems.RAW_COPPER_CLUMP, 800, Items.RAW_COPPER_BLOCK, 2);

                // Lapis
                recipes.obsidianMixing(ModItems.OFF_BLUE_DYE, ModItems.ANOTHER_OFF_BLUE_DYE, ModItems.ANOTHER_OFF_BLUE_DYE, ModItems.OFF_BLUE_DYE, 50, ModItems.LAPIS_ESSENCE, 2);
                woodenMerging(this, output, ModItems.LAPIS_ESSENCE, ModItems.FIRE_ESSENCE, Glue.NORMAL, Items.LAPIS_LAZULI, 3);

//                registerOreMixing(recipes, Items.COAL_ORE, ModItems.COAL_ORE_PILE, ModItems.COAL_DUST, Items.COAL);
//                registerOreMixing(recipes, Items.REDSTONE_ORE, ModItems.REDSTONE_ORE_PILE, ModItems.REDSTONE_DUST, Items.REDSTONE);
                registerOreMixing(recipes, Items.LAPIS_ORE, Items.DEEPSLATE_LAPIS_ORE, Items.LAPIS_LAZULI, 0.8f);
                registerOreDustMixing(recipes, Items.DIAMOND_ORE, Items.DEEPSLATE_DIAMOND_ORE, ModItems.DIAMOND_ORE_PILE, ModItems.DEEPSLATE_DIAMOND_ORE_PILE, ModItems.DIAMOND_DUST, Items.DIAMOND);
//                registerOreMixing(recipes, Items.EMERALD_ORE, ModItems.EMERALD_ORE_PILE, ModItems.EMERALD_DUST, Items.EMERALD);
//                registerOreMixing(recipes, Items.NETHER_QUARTZ_ORE, ModItems.QUARTZ_ORE_PILE, ModItems.QUARTZ_DUST, Items.QUARTZ);

                potCooking(this, output, recipes);

                qtRecipe.shaped(ModItems.DIRT_PILE, ModBlocks.COARSE_DIRT_SLAB, "DG", "GD")
                                .define('D', ModItems.DIRT_PILE)
                                .define('G', ModItems.GRAVEL_PILE)
                                .save(output);
                qtRecipe.irreversible2x2Compacting(ModItems.DIRT_PILE, ModBlocks.DIRT_SLAB);
                qtRecipe.irreversible3x3Compacting(ModItems.DIRT_PILE, Blocks.DIRT);
                qtRecipe.irreversible2x2Compacting(ModItems.SAND_PILE, ModBlocks.SAND_SLAB);
                qtRecipe.irreversible3x3Compacting(ModItems.SAND_PILE, Blocks.SAND);
                qtRecipe.irreversible2x2Compacting(ModItems.RED_SAND_PILE, ModBlocks.RED_SAND_SLAB);
                qtRecipe.irreversible3x3Compacting(ModItems.RED_SAND_PILE, Blocks.RED_SAND);
                qtRecipe.shaped(ModItems.CLAY_PILE, ModBlocks.CLAY_SLAB, "CC", "  ")
                        .define('C', ModItems.CLAY_PILE)
                        .save(output);
                qtRecipe.irreversible3x3Compacting(ModItems.CLAY_PILE, Blocks.CLAY);
                qtRecipe.shaped(ModItems.GRAVEL_PILE, ModBlocks.GRAVEL_SLAB, "GG", "  ")
                        .define('G', ModItems.GRAVEL_PILE)
                        .save(output);
                qtRecipe.irreversible3x3Compacting(ModItems.GRAVEL_PILE, Blocks.GRAVEL);
                recipes.anvilCompacting(ModItems.GRAVEL_PILE, 4, ModBlocks.WOODEN_CASING, Blocks.STONE);
                qtRecipe.irreversible2x2Compacting(ModItems.SOUL_PILE, ModBlocks.SOUL_SLAB);
                qtRecipe.irreversible3x3Compacting(ModItems.SOUL_PILE, Blocks.SOUL_SAND);

                oreSmelting(List.of(ModItems.STEEL_DUST), RecipeCategory.MISC, CookingBookCategory.MISC,
                        ModItems.STEEL_INGOT, 2, 200, "steel_dust");
                oreBlasting(List.of(ModItems.STEEL_DUST), RecipeCategory.MISC, CookingBookCategory.MISC,
                        ModItems.STEEL_INGOT, 2, 100, "steel_dust");

                qtRecipe.shaped(ModItems.ANDESITE_ALLOY, ModItems.FAN_BLADE, " I ", "IAI", " I ")
                        .define('I', Items.IRON_INGOT)
                        .define('A', ModItems.ANDESITE_ALLOY)
                        .save(output);

                qtRecipe.shaped(ModItems.FAN_BLADE, ModBlocks.FAN, "BFB", " S ", "SRS")
                        .define('B', Items.IRON_BARS)
                        .define('F', ModItems.FAN_BLADE)
                        .define('S', ModItems.PLASTIC_SHEET)
                        .define('R', ModBlocks.RUBBER_BLOCK)
                        .save(output);

                qtRecipe.shaped(ModItems.WOODEN_PLATE, ModItems.FANNING_BOARD, "S", "W")
                        .define('S', Items.STICK)
                        .define('W', ModItems.WOODEN_PLATE)
                        .save(output);
                qtRecipe.irreversible2x2Compacting(ModItems.CLAY_PILE, ModItems.WET_BRICK);
                campfireSmelting(ModItems.WET_BRICK, Items.BRICK, RecipeCategory.MISC, 160, this, output);
                qtRecipe.shaped(Items.BRICK, ModBlocks.BRICK_OVEN, "CB", "BB")
                    .define('C', ModItems.COAL_DUST)
                    .define('B', Items.BRICK)
                    .save(output);

                qtRecipe.reversible3x3Compacting(ModItems.STEEL_INGOT, ModBlocks.STEEL_BLOCK);

                qtRecipe.shaped(ModBlocks.STEEL_BLOCK, ModBlocks.HEAVY_ANVIL, "SSS", " B ", "SSS")
                                .define('S', ModBlocks.STEEL_BLOCK)
                                .define('B', ModItems.ANCIENT_BUN)
                                .save(output);

                qtRecipe.shaped(ModBlocks.STRIPPED_BAMBOO_ITEM, ModItems.STRENGTHENED_SHAFT, " DE", "SBS", "CD ")
                                .define('D', ModItems.DRIPSTONE_PASTE)
                                .define('E', ModItems.EMERALD_SHARD)
                                .define('S', ModItems.PACKED_DEEPSLATE)
                                .define('B', ModBlocks.STRIPPED_BAMBOO_ITEM)
                                .define('C', ModItems.RAW_COPPER_CLUMP)
                                .save(output);

                qtRecipe.shaped(Items.TORCH, ModItems.COAL_LUMP, "C", "S")
                        .define('S', ModItems.BROKEN_STICK)
                        .define('C', ModItems.COAL_LUMP)
                        .save(output, Francium.of("torch_from_coal_lump").toString());

                qtRecipe.shaped(ModItems.STEEL_INGOT, ModItems.STEEL_CLEAVER, "SSS", "SH ", " H ")
                        .define('S', ModItems.STEEL_INGOT)
                        .define('H', ModItems.STRENGTHENED_SHAFT)
                        .save(output);

                qtRecipe.shaped(ModItems.BEDROCK_FLAKE, ModItems.BEDROCK_CHISEL, "F B", " OS", "S  ")
                        .define('S', ModItems.STRENGTHENED_SHAFT)
                        .define('B', Items.BEDROCK)
                        .define('F', ModItems.BEDROCK_FLAKE)
                        .define('O', ModItems.OBSIDIAN_CHISEL)
                        .save(output);

                shaped(RecipeCategory.MISC, ModItems.ANCIENT_ROD)
                        .pattern("D")
                        .pattern("D")
                        .pattern("D")
                        .define('D', ModItems.ANCIENT_DUST)
                        .unlockedBy(getHasName(ModItems.ANCIENT_DUST), has(ModItems.ANCIENT_DUST))
                        .save(output)
                ;

                shaped(RecipeCategory.MISC, ModItems.PACKED_BASALT)
                        .pattern("DDD")
                        .pattern("DPD")
                        .pattern("DDD")
                        .define('D', ModItems.BASALT_PILE)
                        .define('P', ModItems.PACKED_CALCITE)
                        .unlockedBy(getHasName(ModItems.PACKED_CALCITE), has(ModItems.PACKED_CALCITE))
                        .save(output)
                ;

                shaped(RecipeCategory.MISC, ModItems.PACKED_DEEPSLATE)
                        .pattern("DDD")
                        .pattern("DPD")
                        .pattern("DDD")
                        .define('D', ModItems.DEEPSLATE_PILE)
                        .define('P', ModItems.PACKED_BASALT)
                        .unlockedBy(getHasName(ModItems.PACKED_BASALT), has(ModItems.PACKED_BASALT))
                        .save(output)
                ;

                shaped(RecipeCategory.MISC, ModItems.PACKED_NETHERRACK)
                        .pattern("DDD")
                        .pattern("DPD")
                        .pattern("DDD")
                        .define('D', ModItems.NETHERRACK_PILE)
                        .define('P', ModItems.PACKED_DEEPSLATE)
                        .unlockedBy(getHasName(ModItems.PACKED_DEEPSLATE), has(ModItems.PACKED_DEEPSLATE))
                        .save(output)
                ;

                shaped(RecipeCategory.MISC, ModItems.PACKED_DIRT)
                        .pattern("DDD")
                        .pattern("DPD")
                        .pattern("DDD")
                        .define('D', ModItems.DIRT_PILE)
                        .define('P', ModItems.PACKED_NETHERRACK)
                        .unlockedBy(getHasName(ModItems.PACKED_NETHERRACK), has(ModItems.PACKED_NETHERRACK))
                        .save(output)
                ;

                shaped(RecipeCategory.MISC, ModItems.PACKED_PLANKS)
                        .pattern("DDD")
                        .pattern("DPD")
                        .pattern("DDD")
                        .define('D', ModItems.SAWDUST)
                        .define('P', ModItems.PACKED_NETHERRACK)
                        .unlockedBy(getHasName(ModItems.PACKED_NETHERRACK), has(ModItems.PACKED_NETHERRACK))
                        .save(output)
                ;

                shaped(RecipeCategory.MISC, ModItems.SLOT)
                        .pattern("TR")
                        .pattern("RT")
                        .define('T', ModItems.TUFF_ZONG)
                        .define('R', ModItems.ROCK)
                        .unlockedBy(getHasName(ModItems.ROCK), has(ModItems.ROCK))
                        .save(output)
                ;

                shaped(RecipeCategory.MISC, Glue.BOTTLE)
                        .pattern("GG")
                        .pattern("GG")
                        .define('G', ModItems.GLASS_SHARDS)
                        .unlockedBy(getHasName(ModItems.GLASS_SHARDS), has(ModItems.GLASS_SHARDS))
                        .save(output)
                ;

                shaped(RecipeCategory.MISC, Items.CAMPFIRE)
                        .pattern("CW")
                        .pattern("BB")
                        .define('B', ModItems.BARK)
                        .define('C', ModItems.COAL_DUST)
                        .define('W', ModItems.SAWDUST)
                        .unlockedBy(getHasName(ModItems.TUFF_PILE), has(ModItems.TUFF_PILE))
                        .save(output);
                ;

                shaped(RecipeCategory.MISC, ModItems.TUFF_ZONG)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModItems.TUFF_PILE)
                        .unlockedBy(getHasName(ModItems.TUFF_PILE), has(ModItems.TUFF_PILE))
                        .save(output);
                ;

                shaped(RecipeCategory.TOOLS, ModItems.WOODEN_SHEARS)
                        .pattern("S ")
                        .pattern("DS")
                        .define('S', ModItems.SHARP_STICK)
                        .define('D', ModItems.SAWDUST)
                        .unlockedBy(getHasName(ModItems.SHARP_STICK), has(ModItems.SHARP_STICK))
                        .save(output);
                ;

                shaped(RecipeCategory.TOOLS, ModItems.FIRE_STARTER)
                        .pattern("C ")
                        .pattern("SS")
                        .define('S', Items.STICK)
                        .define('C', ModItems.COAL_DUST)
                        .unlockedBy(getHasName(ModItems.SHARP_STICK), has(ModItems.SHARP_STICK))
                        .save(output);
                ;

                shaped(RecipeCategory.TOOLS, ModItems.WOODEN_PLATE)
                        .pattern("DD")
                        .define('D', ModItems.SAWDUST)
                        .unlockedBy(getHasName(ModItems.SAWDUST), has(ModItems.SAWDUST))
                        .save(output);
                ;

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GLUE_MIXER)
                        .pattern("PS")
                        .pattern("WB")
                        .define('P', ModItems.SAWDUST)
                        .define('S', Items.STICK)
                        .define('W', ModBlocks.WOODEN_CASING)
                        .define('B', Items.BOWL)
                        .unlockedBy(getHasName(ModItems.BROKEN_STICK), has(ModItems.BROKEN_STICK))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WOODEN_MERGER)
                        .pattern("SS")
                        .pattern("SW")
                        .define('S', ModItems.SLOT)
                        .define('W', ModBlocks.WOODEN_CASING)
                        .unlockedBy(getHasName(ModBlocks.WOODEN_CASING), has(ModBlocks.WOODEN_CASING))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRIPSTONE_SPIKES)
                        .pattern("DDD")
                        .pattern("DDD")
                        .pattern("MGM")
                        .define('D', Blocks.POINTED_DRIPSTONE)
                        .define('M', ModBlocks.MINERAL_MIX_BLOCK)
                        .define('G', Items.GOLD_INGOT)
                        .unlockedBy(getHasName(ModItems.DRIPSTONE_PILE), has(ModItems.DRIPSTONE_PILE))
                        .save(output);

                shapeless(RecipeCategory.BUILDING_BLOCKS, Blocks.GRAVEL)
                        .requires(ModItems.GRAVEL_PILE, 9)
                        .unlockedBy(getHasName(ModItems.GRAVEL_PILE), has(ModItems.GRAVEL_PILE))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModItems.ROCK)
                        .pattern("GG")
                        .pattern("GG")
                        .define('G', ModItems.GRAVEL_PILE)
                        .unlockedBy(getHasName(ModItems.GRAVEL_PILE), has(ModItems.GRAVEL_PILE))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, Items.STICK)
                        .pattern("S")
                        .pattern("S")
                        .define('S', ModItems.BROKEN_STICK)
                        .unlockedBy(getHasName(ModItems.BROKEN_STICK), has(ModItems.BROKEN_STICK))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WOODEN_CASING)
                        .pattern("SS")
                        .pattern("SS")
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, Blocks.OAK_LEAVES)
                        .pattern("LL")
                        .pattern("LL")
                        .define('L', ModItems.LEAF)
                        .unlockedBy(getHasName(ModItems.LEAF), has(ModItems.LEAF))
                        .save(output);
            }
        };
    }

    private void potCooking(RecipeProvider provider, RecipeOutput output, FranciumRecipeHelper recipes) {
        recipes.potCooking(Soup.BEETROOT_SOUP, Items.BEETROOT_SOUP, 200)
                .unlockedBy(RecipeProvider.getHasName(Items.BEETROOT), provider.has(Items.BEETROOT))
                .addIngredient(Items.BEETROOT)
                .addIngredient(Items.BEETROOT)
                .addIngredient(Items.BEETROOT)
                .addIngredient(Items.BEETROOT)
                .addIngredient(Items.BEETROOT)
                .addIngredient(Items.BEETROOT)
                .save(output, "beetroot_soup");

        recipes.potCooking(Soup.MUSHROOM_STEW, Items.MUSHROOM_STEW, 200)
                .unlockedBy(RecipeProvider.getHasName(Items.RED_MUSHROOM), provider.has(Items.RED_MUSHROOM))
                .addIngredient(Items.RED_MUSHROOM)
                .addIngredient(Items.BROWN_MUSHROOM)
                .save(output, "mushroom_stew");

        recipes.potCooking(Soup.RABBIT_STEW, Items.RABBIT_STEW, 200)
                .unlockedBy(RecipeProvider.getHasName(Items.COOKED_RABBIT), provider.has(Items.COOKED_RABBIT))
                .addIngredient(Items.COOKED_RABBIT)
                .addIngredient(Items.CARROT)
                .addIngredient(Items.BAKED_POTATO)
                .addIngredient(Ingredient.of(Items.BROWN_MUSHROOM, Items.RED_MUSHROOM))
                .save(output, "rabbit_stew");

        // region Suspicious Stew (10 recipes)
        recipes.potCooking(Soup.SUSPICIOUS_STEW_SATURATION, Items.SUSPICIOUS_STEW, 200)
                .unlockedBy(RecipeProvider.getHasName(Items.RED_MUSHROOM), provider.has(Items.RED_MUSHROOM))
                .addIngredient(Items.RED_MUSHROOM)
                .addIngredient(Items.BROWN_MUSHROOM)
                .addIngredient(Ingredient.of(Items.DANDELION, Items.GOLDEN_DANDELION, Items.BLUE_ORCHID))
                .save(output, "suspicious_stew_saturation");

        recipes.potCooking(Soup.SUSPICIOUS_STEW_NIGHT_VISION, Items.SUSPICIOUS_STEW, 200)
                .unlockedBy(RecipeProvider.getHasName(Items.RED_MUSHROOM), provider.has(Items.RED_MUSHROOM))
                .addIngredient(Items.RED_MUSHROOM)
                .addIngredient(Items.BROWN_MUSHROOM)
                .addIngredient(Ingredient.of(Items.POPPY, Items.TORCHFLOWER))
                .save(output, "suspicious_stew_night_vision");

        recipes.potCooking(Soup.SUSPICIOUS_STEW_FIRE_RESISTANCE, Items.SUSPICIOUS_STEW, 200)
                .unlockedBy(RecipeProvider.getHasName(Items.RED_MUSHROOM), provider.has(Items.RED_MUSHROOM))
                .addIngredient(Items.RED_MUSHROOM)
                .addIngredient(Items.BROWN_MUSHROOM)
                .addIngredient(Items.ALLIUM)
                .save(output, "suspicious_stew_fire_resistance");

        recipes.potCooking(Soup.SUSPICIOUS_STEW_BLINDNESS, Items.SUSPICIOUS_STEW, 200)
                .unlockedBy(RecipeProvider.getHasName(Items.RED_MUSHROOM), provider.has(Items.RED_MUSHROOM))
                .addIngredient(Items.RED_MUSHROOM)
                .addIngredient(Items.BROWN_MUSHROOM)
                .addIngredient(Ingredient.of(Items.AZURE_BLUET, Items.OPEN_EYEBLOSSOM))
                .save(output, "suspicious_stew_blindness");

        recipes.potCooking(Soup.SUSPICIOUS_STEW_WEAKNESS, Items.SUSPICIOUS_STEW, 200)
                .unlockedBy(RecipeProvider.getHasName(Items.RED_MUSHROOM), provider.has(Items.RED_MUSHROOM))
                .addIngredient(Items.RED_MUSHROOM)
                .addIngredient(Items.BROWN_MUSHROOM)
                .addIngredient(Ingredient.of(Items.RED_TULIP, Items.ORANGE_TULIP, Items.WHITE_TULIP, Items.PINK_TULIP))
                .save(output, "suspicious_stew_weakness");

        recipes.potCooking(Soup.SUSPICIOUS_STEW_REGENERATION, Items.SUSPICIOUS_STEW, 200)
                .unlockedBy(RecipeProvider.getHasName(Items.RED_MUSHROOM), provider.has(Items.RED_MUSHROOM))
                .addIngredient(Items.RED_MUSHROOM)
                .addIngredient(Items.BROWN_MUSHROOM)
                .addIngredient(Items.OXEYE_DAISY)
                .save(output, "suspicious_stew_regeneration");

        recipes.potCooking(Soup.SUSPICIOUS_STEW_JUMP_BOOST, Items.SUSPICIOUS_STEW, 200)
                .unlockedBy(RecipeProvider.getHasName(Items.RED_MUSHROOM), provider.has(Items.RED_MUSHROOM))
                .addIngredient(Items.RED_MUSHROOM)
                .addIngredient(Items.BROWN_MUSHROOM)
                .addIngredient(Items.CORNFLOWER)
                .save(output, "suspicious_stew_jump_boost");

        recipes.potCooking(Soup.SUSPICIOUS_STEW_POISON, Items.SUSPICIOUS_STEW, 200)
                .unlockedBy(RecipeProvider.getHasName(Items.RED_MUSHROOM), provider.has(Items.RED_MUSHROOM))
                .addIngredient(Items.RED_MUSHROOM)
                .addIngredient(Items.BROWN_MUSHROOM)
                .addIngredient(Items.LILY_OF_THE_VALLEY)
                .save(output, "suspicious_stew_poison");

        recipes.potCooking(Soup.SUSPICIOUS_STEW_WITHER, Items.SUSPICIOUS_STEW, 200)
                .unlockedBy(RecipeProvider.getHasName(Items.RED_MUSHROOM), provider.has(Items.RED_MUSHROOM))
                .addIngredient(Items.RED_MUSHROOM)
                .addIngredient(Items.BROWN_MUSHROOM)
                .addIngredient(Items.WITHER_ROSE)
                .save(output, "suspicious_stew_wither");

        recipes.potCooking(Soup.SUSPICIOUS_STEW_NAUSEA, Items.SUSPICIOUS_STEW, 200)
                .unlockedBy(RecipeProvider.getHasName(Items.RED_MUSHROOM), provider.has(Items.RED_MUSHROOM))
                .addIngredient(Items.RED_MUSHROOM)
                .addIngredient(Items.BROWN_MUSHROOM)
                .addIngredient(Items.CLOSED_EYEBLOSSOM)
                .save(output, "suspicious_stew_nausea");
        // endregion Suspicious Stew (10 recipes)
    }

    private void registerMetalMixing(
            FranciumRecipeHelper recipes, RecipeProvider provider,
            Item ore, Item deepslateOre, Item raw, Item rawBlock,
            Item orePile, Item deepslateOrePile, Item dust,
            Item ingot, Item block) {
        String ingotName = GetPath.get(ingot);
        String blockName = GetPath.get(block);

        // Smelting
        provider.oreSmelting(List.of(orePile), RecipeCategory.MISC, CookingBookCategory.MISC,
                dust, 2, 200, GetPath.get(dust));
        provider.oreBlasting(List.of(orePile), RecipeCategory.MISC, CookingBookCategory.MISC,
                dust, 2, 100, GetPath.get(dust));
        provider.oreSmelting(List.of(deepslateOrePile), RecipeCategory.MISC, CookingBookCategory.MISC,
                dust, 2, 200, GetPath.get(dust));
        provider.oreBlasting(List.of(deepslateOrePile), RecipeCategory.MISC, CookingBookCategory.MISC,
                dust, 2, 100, GetPath.get(dust));

        // Ore
        String orePrefix = GetPath.get(ore) + "_to_" + ingotName;
        recipes.obsidianMixing(ore, ore, ore, ore, 200, ingot, 4, orePrefix);
        recipes.obsidianMixing(ore, ore, ore, Glue.ECHO, 250, ingot, 6, orePrefix + "_with_echo_glue");
        String deepslateOrePrefix = GetPath.get(deepslateOre) + "_to_" + ingotName;
        recipes.obsidianMixing(deepslateOre, deepslateOre, deepslateOre, deepslateOre, 200, ingot, 4, deepslateOrePrefix);
        recipes.obsidianMixing(deepslateOre, deepslateOre, deepslateOre, Glue.ECHO, 250, ingot, 6, deepslateOrePrefix + "_with_echo_glue");

        // Raw
        String rawPrefix = GetPath.get(raw) + "_to_" + ingotName;
        recipes.obsidianMixing(raw, raw, raw, raw, 200, ingot, 4, rawPrefix);
        recipes.obsidianMixing(raw, raw, raw, Glue.ECHO, 250, ingot, 6, rawPrefix + "_with_echo_glue");
        recipes.obsidianMixing(rawBlock, Glue.ECHO, Glue.NETHER, Glue.NETHER, 500, block, 2,
                GetPath.get(raw) + "_to_" + blockName);

        // Ore pile
        recipes.obsidianMixing(orePile, orePile, orePile, orePile, 300, ingot, 4,
                GetPath.get(orePile) + "_to_" + ingotName);
        recipes.obsidianMixing(deepslateOrePile, deepslateOrePile, deepslateOrePile, deepslateOrePile, 300, ingot, 4,
                GetPath.get(deepslateOrePile) + "_to_" + ingotName);

        // Dust
        recipes.obsidianMixing(dust, dust, dust, dust, 700, ingot, 5,
                GetPath.get(dust) + "_to_" + ingotName);
    }

    private void registerOreDustMixing(
            FranciumRecipeHelper recipes,
            Item ore, Item deepslateOre, Item orePile, Item deepslateOrePile, Item dust,
            Item output) {
        String outputName = GetPath.get(output);

        // Ore
        String orePrefix = GetPath.get(ore) + "_to_" + outputName;
        recipes.obsidianMixing(ore, ore, ore, ore, 200, output, 4, orePrefix);
        recipes.obsidianMixing(ore, ore, ore, Glue.ECHO, 250, output, 6, orePrefix + "_with_echo_glue");
        String deepslateOrePrefix = GetPath.get(deepslateOre) + "_to_" + outputName;
        recipes.obsidianMixing(deepslateOre, deepslateOre, deepslateOre, deepslateOre, 200, output, 4, deepslateOrePrefix);
        recipes.obsidianMixing(deepslateOre, deepslateOre, deepslateOre, Glue.ECHO, 250, output, 6, deepslateOrePrefix + "_with_echo_glue");

        // Ore pile
        recipes.obsidianMixing(orePile, orePile, orePile, orePile, 300, output, 4,
                GetPath.get(orePile) + "_to_" + outputName);
        recipes.obsidianMixing(deepslateOrePile, deepslateOrePile, deepslateOrePile, deepslateOrePile, 300, output, 4,
                GetPath.get(deepslateOrePile) + "_to_" + outputName);

        // Dust
        recipes.obsidianMixing(dust, dust, dust, dust, 700, output, 5,
                GetPath.get(dust) + "_to_" + outputName);
    }

    private void registerOreMixing(
            FranciumRecipeHelper recipes,
            Item ore, Item deepslateOre, Item output, double timeMultiplier) {
        registerOreMixing(recipes, ore, deepslateOre, output, ((float) timeMultiplier));
    }

    private void registerOreMixing(
            FranciumRecipeHelper recipes,
            Item ore, Item deepslateOre, Item output, float timeMultiplier) {
        String outputName = GetPath.get(output);

        String orePrefix = GetPath.get(ore) + "_to_" + outputName;
        recipes.obsidianMixing(ore, ore, ore, ore, ((int) (200 * timeMultiplier)), output, 4, orePrefix);
        recipes.obsidianMixing(ore, ore, ore, Glue.ECHO, ((int) (250 * timeMultiplier)), output, 6, orePrefix + "_with_echo_glue");
        String deepslateOrePrefix = GetPath.get(deepslateOre) + "_to_" + outputName;
        recipes.obsidianMixing(deepslateOre, deepslateOre, deepslateOre, deepslateOre, ((int) (200 * timeMultiplier)), output, 4, deepslateOrePrefix);
        recipes.obsidianMixing(deepslateOre, deepslateOre, deepslateOre, Glue.ECHO, ((int) (250 * timeMultiplier)), output, 6, deepslateOrePrefix + "_with_echo_glue");
    }

    private void glueMixing(RecipeProvider provider, RecipeOutput output, WoodenMixerGlueType gType, int strength, ItemLike result, int count) {
        GlueMixerRecipeBuilder.glueMixerRecipe(RecipeCategory.MISC, gType, strength, result, count)
                .unlockedBy(RecipeProvider.getHasName(Glue.BOTTLE), provider.has(Glue.BOTTLE))
                .group(getPath(result.asItem()))
                .save(output, "francium_2:wooden_mixing/" + GetPath.get(result.asItem()))
        ;
    }

    private void glueMixing(RecipeProvider provider, RecipeOutput output, WoodenMixerGlueType gType, int strength, ItemLike result, int count, String id) {
        GlueMixerRecipeBuilder.glueMixerRecipe(RecipeCategory.MISC, gType, strength, result, count)
                .unlockedBy(RecipeProvider.getHasName(Glue.BOTTLE), provider.has(Glue.BOTTLE))
                .group(getPath(result.asItem()))
                .save(output, "francium_2:wooden_mixing/" + GetPath.get(result.asItem()) + "_" + id)
        ;
    }

    private void woodenMerging(RecipeProvider provider, RecipeOutput output, ItemLike firstItem, ItemLike secondItem, ItemLike glue, ItemLike result, int count) {
        WoodenMergerRecipeBuilder.woodenMergerRecipe(RecipeCategory.MISC, firstItem, secondItem, glue, result, count)
                .unlockedBy(RecipeProvider.getHasName(firstItem), provider.has(firstItem))
                .group(getPath(result.asItem()))
                .save(output, "francium_2:wooden_merging/" + GetPath.get(result.asItem()))
        ;
    }

    private void woodenMerging(RecipeProvider provider, RecipeOutput output, ItemLike firstItem, ItemLike secondItem, ItemLike glue, ItemLike result, int count, String id) {
        WoodenMergerRecipeBuilder.woodenMergerRecipe(RecipeCategory.MISC, firstItem, secondItem, glue, result, count)
                .unlockedBy(RecipeProvider.getHasName(firstItem), provider.has(firstItem))
                .group(getPath(result.asItem()))
                .save(output, "francium_2:wooden_merging/" + GetPath.get(result.asItem()) + "_" + id)
        ;
    }

    private void deepMerging(RecipeProvider provider, RecipeOutput output, ItemLike firstItem, ItemLike secondItem, ItemLike thirdItem, ItemLike glue, ItemLike wildcard, ItemLike result, int count) {
        DeepMergerRecipeBuilder.deepMergerRecipe(RecipeCategory.MISC, firstItem, secondItem, thirdItem, glue, wildcard, result, count)
                .unlockedBy(RecipeProvider.getHasName(firstItem), provider.has(firstItem))
                .group(getPath(result.asItem()))
                .save(output, "francium_2:deep_merging/" + GetPath.get(result.asItem()))
        ;
    }

    private void deepMerging(RecipeProvider provider, RecipeOutput output, ItemLike firstItem, ItemLike secondItem, ItemLike thirdItem, ItemLike glue, ItemLike wildcard, ItemLike result, int count, String id) {
        DeepMergerRecipeBuilder.deepMergerRecipe(RecipeCategory.MISC, firstItem, secondItem, thirdItem, glue, wildcard, result, count)
                .unlockedBy(RecipeProvider.getHasName(firstItem), provider.has(firstItem))
                .group(getPath(result.asItem()))
                .save(output, "francium_2:deep_merging/" + GetPath.get(result.asItem()) + "_" + id)
        ;
    }

    private void deepMerging(RecipeProvider provider, RecipeOutput output, ItemLike firstItem, ItemLike secondItem, ItemLike thirdItem, ItemLike glue, ItemLike result, int count) {
        DeepMergerRecipeBuilder.deepMergerRecipe(RecipeCategory.MISC, firstItem, secondItem, thirdItem, glue, result, count)
                .unlockedBy(RecipeProvider.getHasName(firstItem), provider.has(firstItem))
                .group(getPath(result.asItem()))
                .save(output, "francium_2:deep_merging/" + GetPath.get(result.asItem()))
        ;
    }

    private void deepMerging(RecipeProvider provider, RecipeOutput output, ItemLike firstItem, ItemLike secondItem, ItemLike thirdItem, ItemLike glue, ItemLike result, int count, String id) {
        DeepMergerRecipeBuilder.deepMergerRecipe(RecipeCategory.MISC, firstItem, secondItem, thirdItem, glue, result, count)
                .unlockedBy(RecipeProvider.getHasName(firstItem), provider.has(firstItem))
                .group(getPath(result.asItem()))
                .save(output, "francium_2:deep_merging/" + GetPath.get(result.asItem()) + "_" + id)
        ;
    }

    private void basicAnvilPressing(RecipeProvider provider, RecipeOutput output, ItemLike item, int count, Block block, ItemLike result, String id) {
        new BasicPressingRecipeBuilder(RecipeCategory.MISC, Ingredient.of(item), count, block, new ItemStackTemplate(result.asItem()))
                .unlockedBy(RecipeProvider.getHasName(item), provider.has(item))
                .group(getPath(result.asItem()))
                .save(output, "francium_2:anvil_pressing/basic/" + GetPath.get(result.asItem()) + '_' + id);
    }

    private void basicAnvilPressing(RecipeProvider provider, RecipeOutput output, ItemLike item, int count, Block block, ItemLike result) {
        new BasicPressingRecipeBuilder(RecipeCategory.MISC, Ingredient.of(item), count, block, new ItemStackTemplate(result.asItem()))
                .unlockedBy(RecipeProvider.getHasName(item), provider.has(item))
                .group(getPath(result.asItem()))
                .save(output, "francium_2:anvil_pressing/basic/" + GetPath.get(result.asItem()));
    }

    private void campfireSmelting(ItemLike in, ItemLike out, RecipeCategory category, int cookingTime, RecipeProvider provider, RecipeOutput output) {
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(in), category, out, 0, cookingTime)
                .unlockedBy(RecipeProvider.getHasName(in), provider.has(in))
                .group(GetPath.get(out.asItem()))
                .save(output, out + "_from_campfire");
    }

    @Override
    public String getName() {
        return "RecipeGen";
    }
}
