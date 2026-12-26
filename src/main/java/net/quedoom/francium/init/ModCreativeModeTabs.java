package net.quedoom.francium.init;

import me.emafire003.dev.ohmymeteors.blocks.OMMBlocks;
import me.emafire003.dev.ohmymeteors.items.OMMItems;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.quedoom.francium.Francium;
import net.quedoom.quet.init.QueTCreativeTab;

public class  ModCreativeModeTabs {
    private static final QueTCreativeTab Q = new QueTCreativeTab(Francium.MOD_ID);

    public static final ResourceKey<CreativeModeTab> FRANCIUM_TAB_KEY = Q.create("francium");

  public static final CreativeModeTab FRANCIUM_TAB = Q.register(ModItems.DIRT_PILE, "francium", (parameters, output) -> {
      output.accept(ModItems.BROKEN_STICK);
      output.accept(ModItems.SAWDUST);
      output.accept(ModItems.SHARP_STICK);
      output.accept(ModItems.WOODEN_SHEARS);
      output.accept(ModItems.FIRE_STARTER);
      output.accept(ModItems.FANNING_BOARD);
      output.accept(ModItems.BARK);
      output.accept(ModItems.LEAF);
      output.accept(ModItems.GRASS);
      output.accept(ModItems.HUSK);

      output.accept(ModItems.WOODEN_PLATE);

      output.accept(ModBlocks.ECHO_BLOCK);

      output.accept(ModItems.ROCK);
      output.accept(ModItems.SHARP_ROCK);
      output.accept(ModItems.DEEPSLATE_ROCK);
      output.accept(ModItems.SHARP_DEEPSLATE_ROCK);
      output.accept(ModItems.AMETHYST_ROCK);
      output.accept(ModItems.SHARP_AMETHYST_ROCK);
      output.accept(ModItems.OBSIDIAN_ROCK);
      output.accept(ModItems.SHARP_OBSIDIAN_ROCK);
      output.accept(ModItems.BEDROCK_ROCK);
      output.accept(ModItems.SHARP_BEDROCK_ROCK);

      output.accept(Blocks.CAMPFIRE);
      output.accept(ModItems.WET_BRICK);
      output.accept(ModBlocks.BRICK_OVEN);

      output.accept(ModBlocks.OBSIDIAN_MIXER);
      output.accept(ModBlocks.BEDROCK_MIXER);
      output.accept(ModBlocks.GLUE_MIXER);
      output.accept(ModItems.GLUE_BOTTLE);
      output.accept(ModItems.GLUE);
      output.accept(ModItems.VEGAN_GLUE);
      output.accept(ModItems.SUPER_GLUE);
      output.accept(ModItems.ECHO_GLUE);
      output.accept(ModItems.GLUE_MIX);
      output.accept(ModItems.NETHER_GLUE);
      output.accept(ModItems.FIRE_ESSENCE);
      output.accept(ModItems.MEGA_BOTTLE);

      output.accept(ModItems.TOOLBOX);
      output.accept(ModItems.FLATTENED_ENDER_PEARL);
      output.accept(ModItems.DASH_ORB);

      output.accept(ModBlocks.BELLOW);
      output.accept(ModItems.FAN_BLADE);
      output.accept(ModBlocks.FAN);

      output.accept(ModItems.ANDESITE_COATED_ROCK);
      output.accept(ModItems.DIORITE_COATED_ROCK);
      output.accept(ModItems.GRANITE_COATED_ROCK);

      output.accept(ModItems.ANDESITE_ALLOY);
      output.accept(ModItems.DIORITE_ALLOY);
      output.accept(ModItems.GRANITE_ALLOY);

      output.accept(ModItems.MINERAL_MIX);
      output.accept(ModItems.DRIPSTONE_PASTE);
      output.accept(ModItems.AMETHYST_PASTE);
      output.accept(ModItems.OBSIDIAN_PASTE);
      output.accept(ModItems.DRIPSTONE_COATED_MINERAL_MIX);
      output.accept(ModBlocks.MINERAL_MIX_BLOCK);
      output.accept(ModItems.AMETHYST_COATED_DIAMOND);
      output.accept(ModItems.OBSIDIAN_INFUSED_DIAMOND);

      output.accept(ModItems.PULP);
      output.accept(ModBlocks.SMOOTH_CACTUS);
      output.accept(ModItems.CACTUS_PAPER);
      output.accept(ModItems.OBSIDIAN_BOOK);

      output.accept(ModItems.SLOT);
      output.accept(ModItems.STACKED_SLOT);
      output.accept(ModItems.RAW_SLOT);
      output.accept(ModItems.STACKED_RAW_SLOT);

      output.accept(ModBlocks.WOODEN_MERGER);
      output.accept(ModBlocks.DRIPSTONE_SPIKES);
      output.accept(ModBlocks.DEEP_MERGER);
      output.accept(ModItems.BAT_MEMBRANE);
      output.accept(ModBlocks.RUBBER_BLOCK);
      output.accept(ModItems.CHEWING_GUM);
      output.accept(ModItems.MICROPLASTIC);
      output.accept(ModItems.PLASTIC_SHEET);
      output.accept(ModItems.PLASTIC_CHARM);
      output.accept(ModBlocks.TRADER_BENCH);
      output.accept(ModBlocks.BUNDLE_TABLE);

      output.accept(Blocks.ANVIL);
      output.accept(ModBlocks.HEAVY_ANVIL);

      output.accept(ModItems.CRAFTING_TOKEN);
      output.accept(ModItems.SMELTING_TOKEN);
      output.accept(ModItems.SMITHING_TOKEN);

      output.accept(ModBlocks.WOODEN_CASING);
      output.accept(ModBlocks.STONE_CASING);
      output.accept(ModBlocks.OBSIDIAN_CASING);
      output.accept(ModBlocks.BEDROCK_CASING);

      output.accept(ModItems.OBSIDIAN_CHISEL);
      output.accept(ModItems.BEDROCK_CHISEL);
      output.accept(ModItems.VOIDSTONE_CHISEL);
      output.accept(ModBlocks.SMALL_RIP_IN_REALITY);

      output.accept(Blocks.SUGAR_CANE);
      output.accept(ModBlocks.STRIPPED_SUGAR_CANE);
      output.accept(Blocks.BAMBOO);
      output.accept(ModBlocks.STRIPPED_BAMBOO_ITEM);

      output.accept(ModItems.STRENGTHENED_SHAFT);
      output.accept(ModItems.STEEL_CLEAVER);
      output.accept(ModItems.BEDROCK_CLEAVER);
      output.accept(Blocks.MELON);
      output.accept(Blocks.PUMPKIN);
      output.accept(ModBlocks.THICK_POTATO);
      output.accept(ModBlocks.THICK_CARROT);
      output.accept(ModBlocks.THICK_BEETROOT);
      output.accept(ModBlocks.THICK_APPLE);

      output.accept(ModBlocks.BEDROCK_PLATEAU_ITEM);
      output.accept(ModBlocks.BEDROCK_CRUSHER);
      output.accept(ModBlocks.INTERACTIONAL_SHIFTER);
      output.accept(ModBlocks.VOIDSTONE);
      output.accept(ModItems.VOIDSTONE_GEM);

      output.accept(ModItems.PACKED_CALCITE);
      output.accept(ModItems.PACKED_BASALT);
      output.accept(ModItems.PACKED_DEEPSLATE);
      output.accept(ModItems.PACKED_NETHERRACK);
      output.accept(ModItems.PACKED_DIRT);
      output.accept(ModItems.PACKED_PLANKS);

      output.accept(ModBlocks.HEAVY_SCULK);
      output.accept(ModItems.DENCHO_SHARD);

      output.accept(ModItems.STEEL_IN_A_BOTTLE);
      output.accept(ModItems.STEEL_DUST);
      output.accept(ModItems.STEEL_INGOT);
      output.accept(ModBlocks.STEEL_BLOCK);
      output.accept(ModBlocks.STEEL_WEDGE);
      output.accept(ModItems.STEEL_BOWL);
      output.accept(ModItems.FRYING_PAN);
      output.accept(ModItems.POT);

      output.accept(ModBlocks.COARSE_DIRT_SLAB);
      output.accept(ModBlocks.DIRT_SLAB);
      output.accept(ModBlocks.SAND_SLAB);
      output.accept(ModBlocks.RED_SAND_SLAB);
      output.accept(ModBlocks.CLAY_SLAB);
      output.accept(ModBlocks.GRAVEL_SLAB);
      output.accept(ModBlocks.SOUL_SLAB);

      output.accept(ModBlocks.COBBLED_TUFF);
      output.accept(ModBlocks.COAL_TUFF_ORE);
      output.accept(ModBlocks.COPPER_TUFF_ORE);
      output.accept(ModItems.RAW_COPPER_CLUMP);
      output.accept(ModItems.COAL_LUMP);
      output.accept(ModItems.OFF_BLUE_DYE);
      output.accept(ModItems.ANOTHER_OFF_BLUE_DYE);
      output.accept(ModItems.LAPIS_ESSENCE);
      output.accept(ModItems.EMERALD_SHARD);
      output.accept(ModItems.DIAMOND_INGOT);

      output.accept(ModItems.DIRT_PILE);
      output.accept(ModItems.GRAVEL_PILE);
      output.accept(ModItems.SAND_PILE);
      output.accept(ModItems.RED_SAND_PILE);
      output.accept(ModItems.CLAY_PILE);
      output.accept(ModItems.MUD_PILE);
      output.accept(ModItems.DRIED_MUD_PILE);
      output.accept(ModItems.GLASS_SHARDS);
      output.accept(ModItems.ANDESITE_PILE);
      output.accept(ModItems.DIORITE_PILE );
      output.accept(ModItems.GRANITE_PILE);
      output.accept(ModItems.COAL_DUST);
      output.accept(ModItems.GOLD_ORE_PILE);
      output.accept(ModItems.DEEPSLATE_GOLD_ORE_PILE);
      output.accept(ModItems.GOLD_DUST);
      output.accept(ModItems.COPPER_ORE_PILE);
      output.accept(ModItems.DEEPSLATE_COPPER_ORE_PILE);
      output.accept(ModItems.COPPER_DUST);
      output.accept(ModItems.IRON_ORE_PILE);
      output.accept(ModItems.DEEPSLATE_IRON_ORE_PILE);
      output.accept(ModItems.IRON_DUST);
      output.accept(ModItems.DIAMOND_ORE_PILE);
      output.accept(ModItems.DEEPSLATE_DIAMOND_ORE_PILE);
      output.accept(ModItems.DIAMOND_DUST);
      output.accept(ModItems.DEEPSLATE_PILE);
      output.accept(ModItems.TUFF_PILE);
      output.accept(ModItems.TUFF_ZONG);
      output.accept(ModItems.CALCITE_PILE);
      output.accept(ModItems.AMETHYST_PILE);
      output.accept(ModItems.DRIPSTONE_PILE);
      output.accept(ModItems.NETHERRACK_PILE);
      output.accept(ModItems.BLACKSTONE_PILE);
      output.accept(ModItems.SOUL_PILE);
      output.accept(ModItems.BASALT_PILE);
      output.accept(ModItems.NETHER_GOLD_ORE_PILE);
      output.accept(ModItems.NETHER_QUARTZ_ORE_PILE);
      output.accept(ModItems.NETHER_QUARTZ_DUST);
      output.accept(ModItems.ANCIENT_DUST);
      output.accept(ModItems.ANCIENT_ROD);
      output.accept(ModItems.NETHERITE_DUST);
      output.accept(ModBlocks.ANCIENT_BUNS);
      output.accept(ModItems.ANCIENT_BUN);
      output.accept(ModItems.END_STONE_PILE);
      output.accept(ModItems.PURPUR_PILE);

      output.accept(ModBlocks.FORBIDDEN_DUST);
      output.accept(ModBlocks.FORBIDDEN_FLAKE);
      output.accept(ModItems.CORRUPTED_MODEL);

      output.accept(ModBlocks.BEDROCK_CHUNK);
      output.accept(ModBlocks.INFUSED_BEDROCK_CHUNK);
      output.accept(Blocks.BEDROCK);
      output.accept(ModItems.BEDROCK_PILE);
      output.accept(ModItems.BEDROCK_PEBBLES);
      output.accept(ModItems.BEDROCK_FLAKE);



  });

    public static final ResourceKey<CreativeModeTab> ALLOWED_BLOCKS_TAB_KEY = Q.create("allowed_blocks_tab_key");

    public static final CreativeModeTab ALLOWED_BLOCKS_TAB = Q.register(ModBlocks.ALLOWED_COPPER_BLOCK.asItem(), "allowed_blocks", (parameters, output) -> {
        output.accept(ModBlocks.ALLOWED_GOLD_BLOCK);
        output.accept(ModBlocks.ALLOWED_COPPER_BLOCK);
        output.accept(ModBlocks.ALLOWED_EXPOSED_COPPER);
        output.accept(ModBlocks.ALLOWED_WEATHERED_COPPER);
        output.accept(ModBlocks.ALLOWED_OXIDIZED_COPPER);
        output.accept(ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER);
        output.accept(ModBlocks.ALLOWED_WEATHERED_CUT_COPPER);
        output.accept(ModBlocks.ALLOWED_EXPOSED_CUT_COPPER);
        output.accept(ModBlocks.ALLOWED_CUT_COPPER);
        output.accept(ModBlocks.ALLOWED_OXIDIZED_CHISELED_COPPER);
        output.accept(ModBlocks.ALLOWED_WEATHERED_CHISELED_COPPER);
        output.accept(ModBlocks.ALLOWED_EXPOSED_CHISELED_COPPER);
        output.accept(ModBlocks.ALLOWED_CHISELED_COPPER);
        output.accept(ModBlocks.ALLOWED_WAXED_OXIDIZED_CHISELED_COPPER);
        output.accept(ModBlocks.ALLOWED_WAXED_WEATHERED_CHISELED_COPPER);
        output.accept(ModBlocks.ALLOWED_WAXED_EXPOSED_CHISELED_COPPER);
        output.accept(ModBlocks.ALLOWED_WAXED_CHISELED_COPPER);
        output.accept(ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER_STAIRS);
        output.accept(ModBlocks.ALLOWED_WEATHERED_CUT_COPPER_STAIRS);
        output.accept(ModBlocks.ALLOWED_EXPOSED_CUT_COPPER_STAIRS);
        output.accept(ModBlocks.ALLOWED_CUT_COPPER_STAIRS);
        output.accept(ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER_SLAB);
        output.accept(ModBlocks.ALLOWED_WEATHERED_CUT_COPPER_SLAB);
        output.accept(ModBlocks.ALLOWED_EXPOSED_CUT_COPPER_SLAB);
        output.accept(ModBlocks.ALLOWED_CUT_COPPER_SLAB);
        output.accept(ModBlocks.ALLOWED_WAXED_COPPER_BLOCK);
        output.accept(ModBlocks.ALLOWED_WAXED_WEATHERED_COPPER);
        output.accept(ModBlocks.ALLOWED_WAXED_EXPOSED_COPPER);
        output.accept(ModBlocks.ALLOWED_WAXED_OXIDIZED_COPPER);
        output.accept(ModBlocks.ALLOWED_WAXED_OXIDIZED_CUT_COPPER);
        output.accept(ModBlocks.ALLOWED_WAXED_WEATHERED_CUT_COPPER);
        output.accept(ModBlocks.ALLOWED_WAXED_EXPOSED_CUT_COPPER);
        output.accept(ModBlocks.ALLOWED_WAXED_CUT_COPPER);
        output.accept(ModBlocks.ALLOWED_WAXED_OXIDIZED_CUT_COPPER_STAIRS);
        output.accept(ModBlocks.ALLOWED_WAXED_WEATHERED_CUT_COPPER_STAIRS);
        output.accept(ModBlocks.ALLOWED_WAXED_EXPOSED_CUT_COPPER_STAIRS);
        output.accept(ModBlocks.ALLOWED_WAXED_CUT_COPPER_STAIRS);
        output.accept(ModBlocks.ALLOWED_WAXED_OXIDIZED_CUT_COPPER_SLAB);
        output.accept(ModBlocks.ALLOWED_WAXED_WEATHERED_CUT_COPPER_SLAB);
        output.accept(ModBlocks.ALLOWED_WAXED_EXPOSED_CUT_COPPER_SLAB);
        output.accept(ModBlocks.ALLOWED_WAXED_CUT_COPPER_SLAB);
    });

    public static final ResourceKey<CreativeModeTab> OH_MY_METEORS_KEY = Q.create("oh_my_meteors");

    public static final CreativeModeTab OH_MY_METEORS = Q.register(OMMBlocks.BASIC_METEOR_LASER.asItem(), "oh_my_meteors", (parameters, output) -> {
        output.accept(OMMBlocks.BASIC_METEOR_LASER);
        output.accept(OMMBlocks.ADVANCED_METEOR_LASER);
        output.accept(OMMBlocks.METEORIC_ROCK);
        output.accept(OMMItems.METEORIC_CHUNK);
        output.accept(OMMItems.METEORIC_ALLOY);
        output.accept(OMMItems.FOCUSING_LENSES);
        output.accept(OMMItems.METEOR_CAT_SPAWN_EGG);
    });

    public static void registerTabs() {
        QueTCreativeTab.connectEntries(FRANCIUM_TAB, FRANCIUM_TAB_KEY);
        QueTCreativeTab.connectEntries(ALLOWED_BLOCKS_TAB, ALLOWED_BLOCKS_TAB_KEY);
        QueTCreativeTab.connectEntries(OH_MY_METEORS, OH_MY_METEORS_KEY);
    }

}
