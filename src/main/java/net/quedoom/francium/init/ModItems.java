package net.quedoom.francium.init;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.*;
import net.quedoom.francium.Francium;
import net.quedoom.francium.item.*;
import net.quedoom.francium.util.multiblock.KilnMultiblock;
import net.quedoom.francium.util.multiblock.MEGACampfireMultiblock;
import net.quedoom.francium.util.mega_mixing.MEGAMixerMultiblock;
import net.quedoom.quet.datagen.lang.QTTranslationBuilder;
import net.quedoom.quet.init.QueTItem;

public class ModItems {
    static {
        QTTranslationBuilder.SHOULD_AUTO_TRANSLATE_BY_DEFAULT = true;
    }

    public static QueTItem Q = new QueTItem(Francium.MOD_ID);
    
    public static Item DIRT_PILE = Q.register("dirt_pile", false);
    public static Item CLAY_PILE = Q.register("clay_pile", false);
    public static Item MUD_PILE = Q.register("mud_pile", false);
    public static Item DRIED_MUD_PILE = Q.register("dried_mud_pile", false);
    public static Item BROKEN_STICK = Q.register("broken_stick");
    public static Item SAWDUST = Q.register("sawdust");
    public static Item GRAVEL_PILE = Q.register("gravel_pile", false);
    public static Item SAND_PILE = Q.register("sand_pile", false);
    public static Item RED_SAND_PILE = Q.register("red_sand_pile", false);
    public static Item ANDESITE_PILE = Q.register("andesite_pile", false);
    public static Item DIORITE_PILE = Q.register("diorite_pile", false);
    public static Item GRANITE_PILE = Q.register("granite_pile", false);
    public static Item END_STONE_PILE = Q.register("end_stone_pile", false);
    public static Item PURPUR_PILE = Q.register("purpur_pile", false);

    public static Item GOLD_ORE_PILE = Q.register("gold_ore_pile", false);
    public static Item DEEPSLATE_GOLD_ORE_PILE = Q.register("deepslate_gold_ore_pile", false);
    public static Item GOLD_DUST = Q.register("gold_dust");
    public static Item IRON_ORE_PILE = Q.register("iron_ore_pile", false);
    public static Item DEEPSLATE_IRON_ORE_PILE = Q.register("deepslate_iron_ore_pile", false);
    public static Item IRON_DUST = Q.register("iron_dust");
    public static Item COPPER_ORE_PILE = Q.register("copper_ore_pile", false);
    public static Item DEEPSLATE_COPPER_ORE_PILE = Q.register("deepslate_copper_ore_pile", false);
    public static Item COPPER_DUST = Q.register("copper_dust");
    public static Item RAW_COPPER_CLUMP = Q.register("raw_copper_clump", false);
    public static Item DIAMOND_ORE_PILE = Q.register("diamond_ore_pile", false);
    public static Item DEEPSLATE_DIAMOND_ORE_PILE = Q.register("deepslate_diamond_ore_pile", false);
    public static Item DIAMOND_DUST = Q.register("diamond_dust");
    public static Item COAL_DUST = Q.register("coal_dust");
    public static Item COAL_LUMP = Q.register("coal_lump", false);

    public static Item OFF_BLUE_DYE = Q.register("off_blue_dye", false);
    public static Item ANOTHER_OFF_BLUE_DYE = Q.register("another_off_blue_dye", false);
    public static Item LAPIS_ESSENCE = Q.register("lapis_essence");
    public static Item EMERALD_SHARD = Q.register("emerald_shard");
    public static Item DIAMOND_INGOT = Q.register("diamond_ingot");

    public static Item DEEPSLATE_PILE = Q.register("deepslate_pile", false);
    public static Item TUFF_PILE = Q.register("tuff_pile", false);
    public static Item TUFF_ZONG = Q.register("tuff_zong");
    public static Item CALCITE_PILE = Q.register("calcite_pile", false);
    public static Item AMETHYST_PILE = Q.register("amethyst_pile", false);
    public static Item DRIPSTONE_PILE = Q.register("dripstone_pile", false);
    public static Item NETHERRACK_PILE = Q.register("netherrack_pile", false);
    public static Item BLACKSTONE_PILE = Q.register("blackstone_pile", false);
    public static Item SOUL_PILE = Q.register("soul_pile", false);
    public static Item BASALT_PILE = Q.register("basalt_pile", false);
    public static Item NETHER_GOLD_ORE_PILE = Q.register("nether_gold_ore_pile", false);
    public static Item NETHER_QUARTZ_ORE_PILE = Q.register("nether_quartz_ore_pile", false);
    public static Item NETHER_QUARTZ_DUST = Q.register("quartz_dust");
    public static Item ANCIENT_DUST = Q.register("ancient_dust");
    public static Item ANCIENT_BUN = Q.register("ancient_bun");
    public static Item ANCIENT_ROD = Q.register("ancient_rod");
    public static Item NETHERITE_DUST = Q.register("netherite_dust");

    public static Item STEEL_IN_A_BOTTLE = Q.register("steel_in_a_bottle", SteelInABottleItem::new);
    public static Item STEEL_DUST = Q.register("steel_dust");
    public static Item STEEL_INGOT = Q.register("steel_ingot");

    public static Item BAT_MEMBRANE = Q.registerFlatItem("bat_membrane");

    public static Item SHARP_ROCK = Q.register("sharp_rock", new Item.Properties().tool(ModToolMaterials.SHARP_ROCK, ModTags.Blocks.SHARP_STICK_MINES_FAST, 1.4F, 0.9F, 0F));
    public static Item ROCK = Q.register(Q.create("rock"), p -> new RockItem(p, SHARP_ROCK), new Item.Properties());
    public static Item SHARP_DEEPSLATE_ROCK = Q.register("sharp_deepslate_rock", new Item.Properties().tool(ModToolMaterials.SHARP_DEEPSLATE_ROCK, ModTags.Blocks.SHARP_STICK_MINES_FAST, 1.4F, 0.9F, 0F));
    public static Item DEEPSLATE_ROCK = Q.register(Q.create("deepslate_rock"), p -> new RockItem(p, SHARP_DEEPSLATE_ROCK), new Item.Properties());
    public static Item SHARP_AMETHYST_ROCK = Q.register("sharp_amethyst_rock", new Item.Properties().tool(ModToolMaterials.SHARP_AMETHYST_ROCK, ModTags.Blocks.SHARP_STICK_MINES_FAST, 1.4F, 0.9F, 0F));
    public static Item AMETHYST_ROCK = Q.register(Q.create("amethyst_rock"), p -> new RockItem(p, SHARP_AMETHYST_ROCK), new Item.Properties());
    public static Item SHARP_OBSIDIAN_ROCK = Q.register("sharp_obsidian_rock", new Item.Properties().tool(ModToolMaterials.SHARP_OBSIDIAN_ROCK, ModTags.Blocks.SHARP_STICK_MINES_FAST, 1.4F, 0.9F, 0F));
    public static Item OBSIDIAN_ROCK = Q.register(Q.create("obsidian_rock"), p -> new RockItem(p, SHARP_OBSIDIAN_ROCK), new Item.Properties());
    public static Item SHARP_BEDROCK_ROCK = Q.register("sharp_bedrock_rock", new Item.Properties().tool(ModToolMaterials.SHARP_BEDROCK_ROCK, ModTags.Blocks.SHARP_STICK_MINES_FAST, 1.4F, 0.9F, 0F));
    public static Item BEDROCK_ROCK = Q.register(Q.create("bedrock_rock"), p -> new RockItem(p, SHARP_BEDROCK_ROCK), new Item.Properties());

    public static Item TOOLBOX = Q.register("toolbox");
    public static Item WET_BRICK = Q.register("wet_brick");

    public static Item GLUE_BOTTLE = Q.register("glue_bottle");
    public static Item GLUE = Q.register("glue");
    public static Item VEGAN_GLUE = Q.register("vegan_glue");
    public static Item SUPER_GLUE = Q.register("super_glue");
    public static Item ECHO_GLUE = Q.register("echo_glue");
    public static Item GLUE_MIX = Q.register("glue_mix");
    public static Item NETHER_GLUE = Q.register("nether_glue");

    public static Item MEGA_MIXER_ITEM = Q.register("mega_mixer_item", p -> new MultiblockStuctureItem(MEGAMixerMultiblock.INSTANCE::buildFromBottom, p), false);
    public static Item MEGA_CAMPFIRE_ITEM = Q.register("mega_campfire_item", p -> new MultiblockStuctureItem(MEGACampfireMultiblock.INSTANCE::buildRotated, p), false);
    public static Item KILN_ITEM = Q.register("kiln_item", p -> new MultiblockStuctureItem(KilnMultiblock.INSTANCE::buildFromBottomRotated, p), false);
    public static Item MEGA_BOTTLE = Q.register("mega_bottle", MEGABottleItem::new);

    public static Item STRENGTHENED_SHAFT = Q.register(Q.create("strengthened_shaft"));

    public static Item OBSIDIAN_CHISEL = Q.register(Q.create("obsidian_chisel"), p -> new ChiselItem(false, p), new Item.Properties().tool(ModToolMaterials.STEEL, ModTags.Blocks.CHISEL_MINES_EFFICIENTLY, -1, -0.5f, 0));
    public static Item BEDROCK_CHISEL = Q.register(Q.create("bedrock_chisel"), p -> new ChiselItem(true, p), new Item.Properties().tool(ModToolMaterials.BEDROCK, ModTags.Blocks.CHISEL_MINES_EFFICIENTLY, -1, -0.5f, 0));
    public static Item VOIDSTONE_CHISEL = Q.register(Q.create("voidstone_chisel"), p -> new ChiselItem(true, p), new Item.Properties().tool(ModToolMaterials.VOIDSTONE, ModTags.Blocks.CHISEL_MINES_EFFICIENTLY, -1, -0.5f, 0));

    public static Item STEEL_CLEAVER = Q.register(Q.create("steel_cleaver"), p -> new CleaverItem(ModToolMaterials.STEEL, 1.0F, 3.0F, p), new Item.Properties().durability(401));
    public static Item BEDROCK_CLEAVER = Q.register(Q.create("bedrock_cleaver"), p -> new CleaverItem(ModToolMaterials.BEDROCK, 1.0F, 3.0F, p), new Item.Properties().durability(1023));

    public static Item BEDROCK_PILE = Q.register("bedrock_pile", false);
    public static Item BEDROCK_PEBBLES = Q.register("bedrock_pebbles");
    public static Item BEDROCK_FLAKE = Q.register("bedrock_flake");

    public static Item RRV_AIR = Q.register("rrv_air", false);
    public static Item VOIDSTONE_GEM = Q.register("voidgem");

    public static Item BARK = Q.register("bark");
    public static Item LEAF = Q.register(Q.create("leaf"), LeafItem::new, new Item.Properties());
    public static Item GRASS = Q.register(Q.create("grass"));
    public static Item HUSK = Q.register(Q.create("husk"));
    public static Item PULP = Q.register(Q.create("pulp"));

    public static Item WOODEN_PLATE = Q.register("wooden_plate");

    public static Item ANDESITE_ALLOY = Q.register("andesite_alloy");
    public static Item DIORITE_ALLOY = Q.register("diorite_alloy");
    public static Item GRANITE_ALLOY = Q.register("granite_alloy");

    public static Item ANDESITE_COATED_ROCK = Q.register("andesite_coated_rock");
    public static Item DIORITE_COATED_ROCK = Q.register("diorite_coated_rock");
    public static Item GRANITE_COATED_ROCK = Q.register("granite_coated_rock");

    public static Item FAN_BLADE = Q.register("fan_blade");
    public static Item MINERAL_MIX = Q.register("mineral_mix");
    public static Item DRIPSTONE_PASTE = Q.register("dripstone_paste");
    public static Item AMETHYST_PASTE = Q.register("amethyst_paste");
    public static Item OBSIDIAN_PASTE = Q.register("obsidian_paste");
    public static Item DRIPSTONE_COATED_MINERAL_MIX = Q.register("dripstone_coated_mineral_mix");
    public static Item AMETHYST_COATED_DIAMOND = Q.register("amethyst_coated_diamond");
    public static Item OBSIDIAN_INFUSED_DIAMOND = Q.register("obsidian_infused_diamond");

    public static Item CACTUS_PAPER = Q.register("cactus_paper");
    public static Item OBSIDIAN_COATED_LEATHER = Q.register("obsidian_coated_leather");
    public static Item OBSIDIAN_BOOK = Q.register("obsidian_book");

    public static Item RAW_SLOT = Q.register("raw_slot");
    public static Item STACKED_RAW_SLOT = Q.register("stacked_raw_slot");
    public static Item SLOT = Q.register("slot");
    public static Item STACKED_SLOT = Q.register("stacked_slot");

    public static Item CRAFTING_TOKEN = Q.register("crafting_token", new Item.Properties().stacksTo(1));
    public static Item SMELTING_TOKEN = Q.register("smelting_token", new Item.Properties().stacksTo(1));
    public static Item SMITHING_TOKEN = Q.register("smithing_token", new Item.Properties().stacksTo(1));

    public static Item SHARP_STICK = Q.register("sharp_stick", new Item.Properties().tool(ModToolMaterials.SHARP_STICK, ModTags.Blocks.SHARP_STICK_MINES_FAST, 0.5F, 3F, 0F));
    public static Item WOODEN_SHEARS = Q.register(Q.create("wooden_shears"), ShearsItem::new, new Item.Properties().durability(283).component(DataComponents.TOOL, ShearsItem.createToolProperties()));
    public static Item FIRE_STARTER = Q.register(Q.create("fire_starter"), FireStarterItem::new, new Item.Properties().durability(127));
    public static Item FANNING_BOARD = Q.register("fanning_board", FanningBoardItem::new);
    public static Item GLASS_SHARDS = Q.register("glass_shards");

    public static Item FLATTENED_ENDER_PEARL = Q.register("flattened_ender_pearl");
    public static Item DASH_ORB = Q.register(Q.create("dash_orb"), DashOrbItem::new, new Item.Properties().stacksTo(16));
    public static Item STEEL_BOWL = Q.register("steel_bowl");

    public static Item PACKED_CALCITE = Q.register("packed_calcite");
    public static Item PACKED_BASALT = Q.register("packed_basalt");
    public static Item PACKED_DEEPSLATE = Q.register("packed_deepslate");
    public static Item PACKED_NETHERRACK = Q.register("packed_netherrack");
    public static Item FIRE_ESSENCE = Q.register("fire_essence");
    public static Item PACKED_DIRT = Q.register("packed_dirt");
    public static Item PACKED_PLANKS = Q.register("packed_planks");

    public static Item CHEWING_GUM = Q.register("chewing_gum");
    public static Item MICROPLASTIC = Q.register("microplastic");
    public static Item PLASTIC_SHEET = Q.register("plastic_sheet");
    public static Item PLASTIC_CHARM = Q.register("plastic_charm");
    public static Item DENCHO_SHARD = Q.register("dencho_shard", new Item.Properties().rarity(Rarity.RARE));
    public static Item CORRUPTED_MODEL = Q.register("corrupted_model");

    public static Item FRYING_PAN = Q.register(Q.create("frying_pan"), p -> new RightClickCampfireItem(p, ModBlocks.FRYING_PAN_CAMPFIRE), new Item.Properties().sword(ToolMaterial.IRON, 6, 0.3f));
    public static Item POT = Q.register(Q.create("pot"), p -> new RightClickCampfireItem(p, ModBlocks.POT_CAMPFIRE), new Item.Properties().sword(ToolMaterial.IRON, 3, 0.25f));

    public static Item UNUSED_ITEM_BECAUSE_I_CANT_FIGURE_OUT_HOW_TO_MAKE_OPTIONAL_ITEMS_BECAUSE_IM_STUPID = Q.register("unused_item", new Item.Properties(), false);

    public static void registerItem() {
    }

}
