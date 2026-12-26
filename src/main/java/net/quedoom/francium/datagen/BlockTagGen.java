package net.quedoom.francium.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.quedoom.francium.init.FranciumConventionalTags;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.init.ModTags;
import net.quedoom.quet.datagen.tag.QueTBlockTagProvider;

import java.util.concurrent.CompletableFuture;

public class BlockTagGen extends QueTBlockTagProvider {
    public BlockTagGen(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {

        valueLookupBuilder(ModTags.Blocks.KILN_BLOCKS)
                .add(
                        Blocks.BRICKS
                );
        valueLookupBuilder(ModTags.Blocks.MEGA_CAMPFIRE_COALS)
                .add(
                        Blocks.COAL_BLOCK,
                        ModBlocks.MEGA_CAMPFIRE_COALS
                );
        valueLookupBuilder(ModTags.Blocks.MEGA_CAMPFIRE_FIRES)
                .add(
                        Blocks.FIRE,
                        ModBlocks.MEGA_CAMPFIRE_FIRE
                );
        // region conventional
        valueLookupBuilder(FranciumConventionalTags.Blocks.TUFF_COBBLESTONES)
                .add(
                        ModBlocks.COBBLED_TUFF
                );
        valueLookupBuilder(FranciumConventionalTags.Blocks.COBBLESTONES)
                .addOptionalTag(FranciumConventionalTags.Blocks.TUFF_COBBLESTONES);

        // endregion conventional

        valueLookupBuilder(BlockTags.CAMPFIRES)
                .add(
                        ModBlocks.FRYING_PAN_CAMPFIRE,
                        ModBlocks.POT_CAMPFIRE
                );

        valueLookupBuilder(ModTags.Blocks.CHISEL_MINES_EFFICIENTLY);

        valueLookupBuilder(ModTags.Blocks.OBSIDIAN_CHISEL_CAN_ALSO_BREAK)
                .add(
                        ModBlocks.BEDROCK_CHUNK,
                        ModBlocks.INFUSED_BEDROCK_CHUNK,
                        ModBlocks.BEDROCK_CRUSHER
                );
        valueLookupBuilder(ModTags.Blocks.INCORRECT_FOR_BEDROCK_TOOLS);
        valueLookupBuilder(ModTags.Blocks.INCORRECT_FOR_VOIDSTONE_TOOLS);
        valueLookupBuilder(ModTags.Blocks.THICK_CROP_FOLIAGE)
                .add(
                        ModBlocks.THICK_BEETROOT_FOLIAGE,
                        ModBlocks.THICK_CARROT_FOLIAGE,
                        ModBlocks.THICK_POTATO_FOLIAGE
                );
        valueLookupBuilder(ModTags.Blocks.THICK_CROPS)
                .add(
                        ModBlocks.THICK_BEETROOT,
                        ModBlocks.THICK_CARROT,
                        ModBlocks.THICK_BEETROOT,
                        ModBlocks.THICK_APPLE,
                        Blocks.PUMPKIN,
                        Blocks.CARVED_PUMPKIN,
                        Blocks.MELON
                );
        valueLookupBuilder(ModTags.Blocks.THICKABLE_CROPS)
                .add(
                        Blocks.POTATOES,
                        Blocks.CARROTS,
                        Blocks.BEETROOTS,
                        Blocks.MELON_STEM,
                        Blocks.PUMPKIN_STEM
                );
        valueLookupBuilder(ModTags.Blocks.FAN_BLOWS_THROUGH)
                .add(
                        ModBlocks.STOKED_FIRE,
                        Blocks.FIRE,
                        ModBlocks.STOKED_CAMPFIRE,
                        Blocks.CAMPFIRE
                )
                        .addOptionalTag(BlockTags.AIR);

        valueLookupBuilder(ModTags.Blocks.CRUSHED_BY_HEAVY_ANVIL)
                .addOptionalTag(BlockTags.WOODEN_BUTTONS)
                .addOptionalTag(BlockTags.WOODEN_DOORS)
                .addOptionalTag(BlockTags.WOODEN_FENCES)
                .addOptionalTag(BlockTags.WOODEN_PRESSURE_PLATES)
                .addOptionalTag(BlockTags.WOODEN_SHELVES)
                .addOptionalTag(BlockTags.WOODEN_SLABS)
                .addOptionalTag(BlockTags.WOODEN_STAIRS)
                .addOptionalTag(BlockTags.WOODEN_TRAPDOORS)
                .addOptionalTag(BlockTags.LOGS)
                .addOptionalTag(BlockTags.PLANKS)
                .add(ModBlocks.WOODEN_CASING)
                .add(ModBlocks.WOODEN_CASING_CONTAINING_BLOCK)
                .add(ModBlocks.WOODEN_CASING_CONTAINING_ITEMS)
                .add(ModBlocks.WOODEN_MERGER)
                .add(ModBlocks.GLUE_MIXER)
        ;

        valueLookupBuilder(ModTags.Blocks.GROWS_INTO_THICK)
                .add(
                        Blocks.POTATOES,
                        Blocks.CARROTS,
                        Blocks.BEETROOTS
                );
        valueLookupBuilder(BlockTags.SUPPORTS_CACTUS)
                .add(ModBlocks.SMOOTH_CACTUS);

        valueLookupBuilder(ModTags.Blocks.STONE_ORES)
                .add(Blocks.COAL_ORE)
                .add(Blocks.IRON_ORE)
                .add(Blocks.GOLD_ORE)
                .add(Blocks.COPPER_ORE)
                .add(Blocks.LAPIS_ORE)
                .add(Blocks.EMERALD_ORE)
                .add(Blocks.REDSTONE_ORE)
                .add(Blocks.DIAMOND_ORE);
        valueLookupBuilder(ModTags.Blocks.TUFF_ORES)
                .add(
                        ModBlocks.COPPER_TUFF_ORE,
                        ModBlocks.COAL_TUFF_ORE
                );


        valueLookupBuilder(ModTags.Blocks.DEEPSLATE_ORES)
                .add(Blocks.DEEPSLATE_COAL_ORE)
                .add(Blocks.DEEPSLATE_IRON_ORE)
                .add(Blocks.DEEPSLATE_GOLD_ORE)
                .add(Blocks.DEEPSLATE_COPPER_ORE)
                .add(Blocks.DEEPSLATE_LAPIS_ORE)
                .add(Blocks.DEEPSLATE_DIAMOND_ORE)
                .add(Blocks.DEEPSLATE_REDSTONE_ORE)
                .add(Blocks.DEEPSLATE_EMERALD_ORE);

        valueLookupBuilder(ModTags.Blocks.NETHER_ORES)
                .add(Blocks.NETHER_QUARTZ_ORE)
                .add(Blocks.NETHER_GOLD_ORE);

        valueLookupBuilder(ModTags.Blocks.FORCE_REQUIRE_TOOL)
                .addOptionalTag(BlockTags.LOGS)
                .addOptionalTag(BlockTags.PLANKS)
                .addOptionalTag(ModTags.Blocks.TILLS)
                .add(
                        Blocks.FARMLAND,
                        Blocks.HEAVY_CORE
                );

        valueLookupBuilder(ModTags.Blocks.HARD_BLOCKS)
                .addOptionalTag(BlockTags.MINEABLE_WITH_PICKAXE)
                .addOptionalTag(ConventionalBlockTags.GLASS_BLOCKS);

        valueLookupBuilder(BlockTags.MINEABLE_WITH_HOE)
                .add(
                        ModBlocks.HEAVY_SCULK,
                        ModBlocks.THICK_POTATO,
                        ModBlocks.THICK_CARROT,
                        ModBlocks.THICK_BEETROOT,
                        ModBlocks.THICK_APPLE
                );

        valueLookupBuilder(ModTags.Blocks.SHARP_STICK_MINES_FAST)
                .addOptionalTag(BlockTags.MINEABLE_WITH_PICKAXE)
                .addOptionalTag(BlockTags.MINEABLE_WITH_AXE)
                .addOptionalTag(BlockTags.MINEABLE_WITH_SHOVEL);

        valueLookupBuilder(BlockTags.MINEABLE_WITH_AXE)
                .add(
                        ModBlocks.WOODEN_CASING,
                        ModBlocks.WOODEN_CASING_CONTAINING_BLOCK,
                        ModBlocks.WOODEN_CASING_CONTAINING_ITEMS,
                        ModBlocks.WOODEN_MERGER,
                        ModBlocks.GLUE_MIXER,
                        ModBlocks.BUNDLE_TABLE,
                        ModBlocks.TRADER_BENCH,
                        ModBlocks.STRIPPED_SUGAR_CANE,
                        Blocks.BAMBOO,
                        ModBlocks.STRIPPED_BAMBOO
                );

        valueLookupBuilder(BlockTags.SWORD_INSTANTLY_MINES)
                .remove(Blocks.BAMBOO);

        valueLookupBuilder(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.OBSIDIAN_CASING);

        valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(
                        ModBlocks.STONE_CASING,
                        ModBlocks.OBSIDIAN_CASING,
                        ModBlocks.DRIPSTONE_SPIKES,
                        ModBlocks.DEEP_MERGER,
                        ModBlocks.MINERAL_MIX_BLOCK,
                        ModBlocks.STONE_CASING_CONTAINING_BLOCK,
                        ModBlocks.OBSIDIAN_CASING_CONTAINING_BLOCK,
                        ModBlocks.STONE_CASING_CONTAINING_ITEMS,
                        ModBlocks.OBSIDIAN_CASING_CONTAINING_ITEMS,
                        ModBlocks.ANCIENT_BUNS,
                        ModBlocks.FRYING_PAN_CAMPFIRE,
                        ModBlocks.POT_CAMPFIRE,

                        ModBlocks.STEEL_BLOCK,
                        ModBlocks.HEAVY_ANVIL,

                        ModBlocks.COBBLED_TUFF,
                        ModBlocks.COAL_TUFF_ORE,
                        ModBlocks.COPPER_TUFF_ORE,

                        ModBlocks.ALLOWED_COPPER_BLOCK,
                        ModBlocks.ALLOWED_EXPOSED_COPPER,
                        ModBlocks.ALLOWED_WEATHERED_COPPER,
                        ModBlocks.ALLOWED_OXIDIZED_COPPER,
                        ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER,
                        ModBlocks.ALLOWED_WEATHERED_CUT_COPPER,
                        ModBlocks.ALLOWED_EXPOSED_CUT_COPPER,
                        ModBlocks.ALLOWED_CUT_COPPER,
                        ModBlocks.ALLOWED_OXIDIZED_CHISELED_COPPER,
                        ModBlocks.ALLOWED_WEATHERED_CHISELED_COPPER,
                        ModBlocks.ALLOWED_EXPOSED_CHISELED_COPPER,
                        ModBlocks.ALLOWED_CHISELED_COPPER,
                        ModBlocks.ALLOWED_WAXED_OXIDIZED_CHISELED_COPPER,
                        ModBlocks.ALLOWED_WAXED_WEATHERED_CHISELED_COPPER,
                        ModBlocks.ALLOWED_WAXED_EXPOSED_CHISELED_COPPER,
                        ModBlocks.ALLOWED_WAXED_CHISELED_COPPER,
                        ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER_STAIRS,
                        ModBlocks.ALLOWED_WEATHERED_CUT_COPPER_STAIRS,
                        ModBlocks.ALLOWED_EXPOSED_CUT_COPPER_STAIRS,
                        ModBlocks.ALLOWED_CUT_COPPER_STAIRS,
                        ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER_SLAB,
                        ModBlocks.ALLOWED_WEATHERED_CUT_COPPER_SLAB,
                        ModBlocks.ALLOWED_EXPOSED_CUT_COPPER_SLAB,
                        ModBlocks.ALLOWED_CUT_COPPER_SLAB,
                        ModBlocks.ALLOWED_WAXED_COPPER_BLOCK,
                        ModBlocks.ALLOWED_WAXED_WEATHERED_COPPER,
                        ModBlocks.ALLOWED_WAXED_EXPOSED_COPPER,
                        ModBlocks.ALLOWED_WAXED_OXIDIZED_COPPER,
                        ModBlocks.ALLOWED_WAXED_OXIDIZED_CUT_COPPER,
                        ModBlocks.ALLOWED_WAXED_WEATHERED_CUT_COPPER,
                        ModBlocks.ALLOWED_WAXED_EXPOSED_CUT_COPPER,
                        ModBlocks.ALLOWED_WAXED_CUT_COPPER,
                        ModBlocks.ALLOWED_WAXED_OXIDIZED_CUT_COPPER_STAIRS,
                        ModBlocks.ALLOWED_WAXED_WEATHERED_CUT_COPPER_STAIRS,
                        ModBlocks.ALLOWED_WAXED_EXPOSED_CUT_COPPER_STAIRS,
                        ModBlocks.ALLOWED_WAXED_CUT_COPPER_STAIRS,
                        ModBlocks.ALLOWED_WAXED_OXIDIZED_CUT_COPPER_SLAB,
                        ModBlocks.ALLOWED_WAXED_WEATHERED_CUT_COPPER_SLAB,
                        ModBlocks.ALLOWED_WAXED_EXPOSED_CUT_COPPER_SLAB,
                        ModBlocks.ALLOWED_WAXED_CUT_COPPER_SLAB,
                        ModBlocks.ALLOWED_GOLD_BLOCK
                );

//        valueLookupBuilder(ModTags.Blocks.DROPS_FORBIDDEN_DUST);

        valueLookupBuilder(ModTags.Blocks.DROPS_FORBIDDEN_FLAKE)
                .addOptionalTag(BlockTags.COPPER)
                .add(
                        Blocks.CUT_COPPER,
                        Blocks.CUT_COPPER_SLAB,
                        Blocks.CUT_COPPER_STAIRS,
                        Blocks.WAXED_CUT_COPPER,
                        Blocks.WAXED_CUT_COPPER_SLAB,
                        Blocks.WAXED_CUT_COPPER_STAIRS,
                        Blocks.EXPOSED_CUT_COPPER,
                        Blocks.EXPOSED_CUT_COPPER_SLAB,
                        Blocks.EXPOSED_CUT_COPPER_STAIRS,
                        Blocks.WAXED_EXPOSED_CUT_COPPER,
                        Blocks.WAXED_EXPOSED_CUT_COPPER_SLAB,
                        Blocks.WAXED_EXPOSED_CUT_COPPER_STAIRS,
                        Blocks.WEATHERED_CUT_COPPER,
                        Blocks.WEATHERED_CUT_COPPER_SLAB,
                        Blocks.WEATHERED_CUT_COPPER_STAIRS,
                        Blocks.WAXED_WEATHERED_CUT_COPPER,
                        Blocks.WAXED_WEATHERED_CUT_COPPER_SLAB,
                        Blocks.WAXED_WEATHERED_CUT_COPPER_STAIRS,
                        Blocks.OXIDIZED_CUT_COPPER,
                        Blocks.OXIDIZED_CUT_COPPER_SLAB,
                        Blocks.OXIDIZED_CUT_COPPER_STAIRS,
                        Blocks.WAXED_OXIDIZED_CUT_COPPER,
                        Blocks.WAXED_OXIDIZED_CUT_COPPER_SLAB,
                        Blocks.WAXED_OXIDIZED_CUT_COPPER_STAIRS,
                        Blocks.CHISELED_COPPER,
                        Blocks.WAXED_CHISELED_COPPER,
                        Blocks.EXPOSED_CHISELED_COPPER,
                        Blocks.WAXED_EXPOSED_CHISELED_COPPER,
                        Blocks.WEATHERED_CHISELED_COPPER,
                        Blocks.WAXED_WEATHERED_CHISELED_COPPER,
                        Blocks.OXIDIZED_CHISELED_COPPER,
                        Blocks.WAXED_OXIDIZED_CHISELED_COPPER,
                        Blocks.GOLD_BLOCK
        );

        valueLookupBuilder(ModTags.Blocks.SMALL_DROPS_FORBIDDEN_FLAKE)
                .add(
                        Blocks.COPPER_GRATE,
                        Blocks.WAXED_COPPER_GRATE,
                        Blocks.EXPOSED_COPPER_GRATE,
                        Blocks.WAXED_EXPOSED_COPPER_GRATE,
                        Blocks.WEATHERED_COPPER_GRATE,
                        Blocks.WAXED_WEATHERED_COPPER_GRATE,
                        Blocks.OXIDIZED_COPPER_GRATE,
                        Blocks.WAXED_OXIDIZED_COPPER_GRATE,
                        Blocks.COPPER_CHAIN.unaffected(),
                        Blocks.COPPER_BARS.waxed(),
                        Blocks.COPPER_CHAIN.exposed(),
                        Blocks.COPPER_BARS.waxedExposed(),
                        Blocks.COPPER_CHAIN.weathered(),
                        Blocks.COPPER_BARS.weathered(),
                        Blocks.COPPER_CHAIN.oxidized(),
                        Blocks.COPPER_BARS.waxedOxidized(),
                        Blocks.COPPER_CHAIN.unaffected(),
                        Blocks.COPPER_CHAIN.waxed(),
                        Blocks.COPPER_BARS.exposed(),
                        Blocks.COPPER_CHAIN.waxedExposed(),
                        Blocks.COPPER_BARS.weathered(),
                        Blocks.COPPER_CHAIN.weathered(),
                        Blocks.COPPER_BARS.oxidized(),
                        Blocks.COPPER_CHAIN.waxedOxidized()
                );

        valueLookupBuilder(ModTags.Blocks.TILLS)
                .add(
                        Blocks.DIRT,
                        Blocks.DIRT_PATH,
                        Blocks.COARSE_DIRT,
                        Blocks.ROOTED_DIRT,
                        Blocks.GRASS_BLOCK,
                        Blocks.PODZOL,
                        Blocks.MYCELIUM
                );

        valueLookupBuilder(ModTags.Blocks.TUFF_ROCKS_REPLACEABLE)
                .add(
                        Blocks.GRASS_BLOCK,
                        Blocks.SHORT_GRASS,
                        Blocks.TALL_GRASS
                );
    }
}

