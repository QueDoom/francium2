package net.quedoom.francium.datagen;

import net.darkhax.pricklemc.common.api.annotations.Value;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.prickle.FranciumConfigs;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.init.ModCreativeModeTabs;
import net.quedoom.francium.init.ModItems;
import net.quedoom.francium.init.ModTags;
import net.quedoom.francium.recipe.BedrockCrushingRecipe;
import net.quedoom.francium.recipe.BrickOvenRecipe;
import net.quedoom.quet.datagen.lang.QTTranslationBuilder;
import net.quedoom.quet.datagen.lang.QueTLanguageProvider;

import java.lang.reflect.Field;
import java.util.concurrent.CompletableFuture;

public class Francium2LanguageProvider extends QueTLanguageProvider {
    public Francium2LanguageProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(packOutput, registryLookup);
    }

    @Override
    protected String getNamespace() {
        return Francium.MOD_ID;
    }

    @Override
    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder, QTTranslationBuilder qtTranslationBuilder) {
        pileTranslate(qtTranslationBuilder, ModItems.DIRT_PILE, "Dirt");
        pileTranslate(qtTranslationBuilder, ModItems.CLAY_PILE, "Clay");
        pileTranslate(qtTranslationBuilder, ModItems.MUD_PILE, "Mud");
        pileTranslate(qtTranslationBuilder, ModItems.DRIED_MUD_PILE, "Dried Mud");
        pileTranslate(qtTranslationBuilder, ModItems.GRAVEL_PILE, "Gravel");
        pileTranslate(qtTranslationBuilder, ModItems.SAND_PILE, "Sand");
        pileTranslate(qtTranslationBuilder, ModItems.RED_SAND_PILE, "Red Sand");
        pileTranslate(qtTranslationBuilder, ModItems.DIORITE_PILE, "Diorite");
        pileTranslate(qtTranslationBuilder, ModItems.GRANITE_PILE, "Granite");
        pileTranslate(qtTranslationBuilder, ModItems.ANDESITE_PILE, "Andesite");
        pileTranslate(qtTranslationBuilder, ModItems.TUFF_PILE, "Tuff");
        pileTranslate(qtTranslationBuilder, ModItems.GOLD_ORE_PILE, "Gold Ore");
        pileTranslate(qtTranslationBuilder, ModItems.DEEPSLATE_GOLD_ORE_PILE, "Deepslate Gold Ore");
        pileTranslate(qtTranslationBuilder, ModItems.IRON_ORE_PILE, "Iron Ore");
        pileTranslate(qtTranslationBuilder, ModItems.DEEPSLATE_IRON_ORE_PILE, "Deepslate Iron Ore");
        pileTranslate(qtTranslationBuilder, ModItems.COPPER_ORE_PILE, "Copper Ore");
        pileTranslate(qtTranslationBuilder, ModItems.DEEPSLATE_COPPER_ORE_PILE, "Deepslate Copper Ore");
        pileTranslate(qtTranslationBuilder, ModItems.DIAMOND_ORE_PILE, "Diamond Ore");
        pileTranslate(qtTranslationBuilder, ModItems.DEEPSLATE_DIAMOND_ORE_PILE, "Deepslate Diamond Ore");
        pileTranslate(qtTranslationBuilder, ModItems.DEEPSLATE_PILE, "Deepslate");
        pileTranslate(qtTranslationBuilder, ModItems.CALCITE_PILE, "Calcite");
        pileTranslate(qtTranslationBuilder, ModItems.AMETHYST_PILE, "Amethyst");
        pileTranslate(qtTranslationBuilder, ModItems.DRIPSTONE_PILE, "Dripstone");
        pileTranslate(qtTranslationBuilder, ModItems.NETHERRACK_PILE, "Netherrack");
        pileTranslate(qtTranslationBuilder, ModItems.BLACKSTONE_PILE, "Blackstone");
        pileTranslate(qtTranslationBuilder, ModItems.SOUL_PILE, "Soul");
        pileTranslate(qtTranslationBuilder, ModItems.BASALT_PILE, "Basalt");
        pileTranslate(qtTranslationBuilder, ModItems.NETHER_GOLD_ORE_PILE, "Nether Gold Ore");
        pileTranslate(qtTranslationBuilder, ModItems.NETHER_QUARTZ_ORE_PILE, "Nether Quartz Ore");
        pileTranslate(qtTranslationBuilder, ModItems.END_STONE_PILE, "End Stone");
        pileTranslate(qtTranslationBuilder, ModItems.PURPUR_PILE, "Purpur");

        translationBuilder.add(ModItems.COAL_LUMP, "Lump of Coal");
        translationBuilder.add(ModItems.RAW_COPPER_CLUMP, "Clump of Raw Copper");
        translationBuilder.add(ModItems.OFF_BLUE_DYE, "Off Blue Dye");
        translationBuilder.add(ModItems.ANOTHER_OFF_BLUE_DYE, "Off Blue Dye");

        qtTranslationBuilder.auto(ModBlocks.FORBIDDEN_DUST);
        qtTranslationBuilder.auto(ModBlocks.FORBIDDEN_FLAKE);
        qtTranslationBuilder.auto(ModBlocks.ANCIENT_BUNS);

        qtTranslationBuilder.auto(ModBlocks.POT_CAMPFIRE);
        qtTranslationBuilder.auto(ModBlocks.FRYING_PAN_CAMPFIRE);

        qtTranslationBuilder.auto(ModBlocks.RUBBER_BLOCK);

        pileTranslate(qtTranslationBuilder, ModItems.BEDROCK_PILE, "Bedrock");
        qtTranslationBuilder.auto(ModBlocks.INTERACTIONAL_SHIFTER);
        qtTranslationBuilder.auto(ModBlocks.SMALL_RIP_IN_REALITY);

        translationBuilder.add(ModBlocks.PILE_OF_LEAVES, "Leaf");

        translationBuilder.add(ModBlocks.GLUE_MIXER, "Glue Mixer");
        translationBuilder.add(ModItems.MEGA_MIXER_ITEM, "Mega Mixer (Multiblock)");
        qtTranslationBuilder.auto(ModBlocks.MEGA_MIXER_ADDITIVES);
        qtTranslationBuilder.auto(ModBlocks.MEGA_MIXER_CENTER);
        qtTranslationBuilder.auto(ModBlocks.MEGA_MIXER_GHOST);
        translationBuilder.add(ModItems.MEGA_CAMPFIRE_ITEM, "Mega Campfire (Multiblock)");
        translationBuilder.add(ModItems.KILN_ITEM, "Kiln (Multiblock)");

        qtTranslationBuilder.auto(ModBlocks.WOODEN_MERGER);
        qtTranslationBuilder.auto(ModBlocks.DRIPSTONE_SPIKES);
        qtTranslationBuilder.auto(ModBlocks.DEEP_MERGER);
        qtTranslationBuilder.auto(ModBlocks.BUNDLE_TABLE);
        translationBuilder.add(ModBlocks.TRADER_BENCH, "Trader's Bench");

        qtTranslationBuilder.auto(ModBlocks.HEAVY_SCULK);
        qtTranslationBuilder.auto(ModBlocks.SMOOTH_CACTUS);
        qtTranslationBuilder.auto(ModBlocks.BEDROCK_CHUNK);
        qtTranslationBuilder.auto(ModBlocks.INFUSED_BEDROCK);
        qtTranslationBuilder.auto(ModBlocks.INFUSED_BEDROCK_CHUNK);
        qtTranslationBuilder.auto(ModBlocks.OBSIDIAN_MIXER);
        qtTranslationBuilder.auto(ModBlocks.BEDROCK_MIXER);
        qtTranslationBuilder.addTooltip(ModBlocks.BEDROCK_PLATEAU_ITEM, "To hard to be broken with Obsidian.");
        qtTranslationBuilder.auto(ModBlocks.BEDROCK_PLATEAU);
        qtTranslationBuilder.auto(ModBlocks.BEDROCK_CRUSHER);
        translationBuilder.add(ModItems.RRV_AIR, "Air");
        qtTranslationBuilder.auto(ModBlocks.VOIDSTONE);

        qtTranslationBuilder.auto(ModBlocks.WOODEN_CASING_WITH_HEAVY_ANVIL);

        qtTranslationBuilder.auto(ModBlocks.BELLOW);
        qtTranslationBuilder.auto(ModBlocks.FAN);
        qtTranslationBuilder.auto(ModBlocks.STOKED_FIRE);
        qtTranslationBuilder.auto(ModBlocks.STOKED_CAMPFIRE);
        qtTranslationBuilder.auto(ModBlocks.BRICK_OVEN);

        qtTranslationBuilder.auto(ModBlocks.WOODEN_CASING);
        qtTranslationBuilder.auto(ModBlocks.WOODEN_CASING_CONTAINING_BLOCK);
        qtTranslationBuilder.auto(ModBlocks.STONE_CASING_CONTAINING_BLOCK);
        translationBuilder.add(ModBlocks.MINERAL_MIX_BLOCK, "Block of Mineral Mix");
        qtTranslationBuilder.auto(ModBlocks.STONE_CASING);
        qtTranslationBuilder.auto(ModBlocks.OBSIDIAN_CASING);
        qtTranslationBuilder.auto(ModBlocks.BEDROCK_CASING);
        qtTranslationBuilder.auto(ModBlocks.ECHO_BLOCK);
        qtTranslationBuilder.auto(ModBlocks.ECHO_BLOCK.asItem());
        qtTranslationBuilder.auto(ModBlocks.STEEL_BLOCK);
        qtTranslationBuilder.auto(ModBlocks.STEEL_WEDGE);
        qtTranslationBuilder.auto(ModBlocks.STRIPPED_SUGAR_CANE);
        qtTranslationBuilder.auto(ModBlocks.STRIPPED_BAMBOO);
        qtTranslationBuilder.auto(ModBlocks.STRIPPED_BAMBOO_ITEM);
        qtTranslationBuilder.auto(ModBlocks.THICK_POTATO);
        qtTranslationBuilder.auto(ModBlocks.THICK_POTATO_FOLIAGE);
        qtTranslationBuilder.auto(ModBlocks.THICK_CARROT);
        qtTranslationBuilder.auto(ModBlocks.THICK_CARROT_FOLIAGE);
        qtTranslationBuilder.auto(ModBlocks.THICK_BEETROOT);
        qtTranslationBuilder.auto(ModBlocks.THICK_BEETROOT_FOLIAGE);
        qtTranslationBuilder.auto(ModBlocks.THICK_APPLE);

        qtTranslationBuilder.auto(ModBlocks.COBBLED_TUFF);
        qtTranslationBuilder.auto(ModBlocks.COAL_TUFF_ORE);
        qtTranslationBuilder.auto(ModBlocks.COPPER_TUFF_ORE);

        qtTranslationBuilder.auto(ModBlocks.HEAVY_ANVIL);

        // region slabs

        qtTranslationBuilder.auto(ModBlocks.COARSE_DIRT_SLAB);
        qtTranslationBuilder.auto(ModBlocks.DIRT_SLAB);
        qtTranslationBuilder.auto(ModBlocks.SAND_SLAB);
        qtTranslationBuilder.auto(ModBlocks.RED_SAND_SLAB);
        qtTranslationBuilder.auto(ModBlocks.CLAY_SLAB);
        qtTranslationBuilder.auto(ModBlocks.GRAVEL_SLAB);
        qtTranslationBuilder.auto(ModBlocks.SOUL_SLAB);

        // endregion slabs

        qtTranslationBuilder.auto(ModTags.Items.AMETHYST_ROCK_MATERIALS);
        qtTranslationBuilder.auto(ModTags.Items.BEDROCK_ROCK_MATERIALS);
        qtTranslationBuilder.auto(ModTags.Items.BIG_VEGETATION);
        qtTranslationBuilder.auto(ModTags.Items.DEEP_MERGER_GLUE);
        qtTranslationBuilder.auto(ModTags.Items.ECHO_ITEMS);
        qtTranslationBuilder.auto(ModTags.Items.LEAF_ITEMS);
        qtTranslationBuilder.auto(ModTags.Items.NO_HOE_MULTITOOL);
        qtTranslationBuilder.auto(ModTags.Items.OBSIDIAN_ROCK_MATERIALS);
        qtTranslationBuilder.auto(ModTags.Items.BIG_ECHO);
        qtTranslationBuilder.auto(ModTags.Items.SMALL_ECHO);
        qtTranslationBuilder.auto(ModTags.Items.SMALL_VEGETATION);
        qtTranslationBuilder.auto(ModTags.Items.WOODEN_MERGER_GLUE);

        qtTranslationBuilder.auto(ModTags.Entities.DOES_NOT_DROP_SLIME);

        qtTranslationBuilder.auto(ModTags.Blocks.DEEPSLATE_ORES);
        qtTranslationBuilder.auto(ModTags.Blocks.DROPS_FORBIDDEN_DUST);
        qtTranslationBuilder.auto(ModTags.Blocks.DROPS_FORBIDDEN_FLAKE);
        qtTranslationBuilder.auto(ModTags.Blocks.FORCE_REQUIRE_TOOL);
        qtTranslationBuilder.auto(ModTags.Blocks.HARD_BLOCKS);
        qtTranslationBuilder.auto(ModTags.Blocks.NETHER_ORES);
        qtTranslationBuilder.auto(ModTags.Blocks.SHARP_STICK_MINES_FAST);
        qtTranslationBuilder.auto(ModTags.Blocks.SMALL_DROPS_FORBIDDEN_FLAKE);
        qtTranslationBuilder.auto(ModTags.Blocks.STONE_ORES);
        qtTranslationBuilder.auto(ModTags.Blocks.TILLS);

        translationBuilder.add(Francium.translationString("rrv", "wooden_merging"), "Wooden Merging");
        translationBuilder.add(Francium.translationString("rrv", "deep_merging"), "Deep Merging");
        translationBuilder.add(Francium.translationString("rrv", "glue_mixing"), "Glue Mixing");
        translationBuilder.add(Francium.translationString("rrv", "burning"), "Burning");
        translationBuilder.add(Francium.translationString("rrv", "blowing"), "Blowing");
        translationBuilder.add(Francium.translationString("rrv", "anvil_pressing"), "Anvil Pressing");
        translationBuilder.add(Francium.translationString("rrv", "two_block_anvil_pressing"), "BIIIG Anvil Pressing");
        translationBuilder.add(Francium.translationString("rrv", "mixing", "time"), "Time: %ss");
        translationBuilder.add(Francium.translationString("rrv", "obsidian_mixing"), "Obsidian Mixing");
        translationBuilder.add(Francium.translationString("rrv", "bedrock_mixing"), "Bedrock Mixing");
        translationBuilder.add(Francium.translationString("rrv", "casing_crafting"), "Casing Crafting");
        translationBuilder.add(Francium.translationString("rrv", "forbidden"), "Forbidden");
        translationBuilder.add(Francium.translationString("rrv", "use_in_order"), "Apply the items in-order");
        translationBuilder.add(Francium.translationString("rrv", BedrockCrushingRecipe.Type.ID), "Bedrock Crushing");
        translationBuilder.add(Francium.translationString("rrv", BedrockCrushingRecipe.Type.ID, "fall_distance", "line0"), "Minimum");
        translationBuilder.add(Francium.translationString("rrv", BedrockCrushingRecipe.Type.ID, "fall_distance", "line1"), "fall");
        translationBuilder.add(Francium.translationString("rrv", BedrockCrushingRecipe.Type.ID, "fall_distance", "line2"), "dist:");
        translationBuilder.add(Francium.translationString("rrv", BedrockCrushingRecipe.Type.ID, "fall_distance", "value"), "%s bl");
        translationBuilder.add(Francium.translationString("rrv", BrickOvenRecipe.Type.ID, "cookingTime"), "Time: %ss");

        translationBuilder.add(Francium.translationString("jade", "tooltip", "stoked_block", "burnTimeLeft"), "Stoked time left: %d (ticks)");

        translationBuilder.add(Francium.translationString("stackgroup", "piles"), "Piles");

        translationBuilder.add("menu.francium_2.merging", "Merging");
        translationBuilder.add("menu.francium_2.trader_bench", "Trading");
        translationBuilder.add("menu.francium_2.bundle_table", "Bundle Table");

        addChiselingTranslations(qtTranslationBuilder.builder());

        qtTranslationBuilder.autoTranslateAllAdvancements();

        translationBuilder.add(ModItems.UNUSED_ITEM_BECAUSE_I_CANT_FIGURE_OUT_HOW_TO_MAKE_OPTIONAL_ITEMS_BECAUSE_IM_STUPID, "No chisel");

        qtTranslationBuilder.auto(ModBlocks.ALLOWED_COPPER_BLOCK);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_EXPOSED_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WEATHERED_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_OXIDIZED_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WEATHERED_CUT_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_EXPOSED_CUT_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_CUT_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_OXIDIZED_CHISELED_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WEATHERED_CHISELED_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_EXPOSED_CHISELED_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_CHISELED_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_OXIDIZED_CHISELED_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_WEATHERED_CHISELED_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_EXPOSED_CHISELED_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_CHISELED_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER_STAIRS);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WEATHERED_CUT_COPPER_STAIRS);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_EXPOSED_CUT_COPPER_STAIRS);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_CUT_COPPER_STAIRS);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER_SLAB);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WEATHERED_CUT_COPPER_SLAB);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_EXPOSED_CUT_COPPER_SLAB);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_CUT_COPPER_SLAB);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_COPPER_BLOCK);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_WEATHERED_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_EXPOSED_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_OXIDIZED_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_OXIDIZED_CUT_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_WEATHERED_CUT_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_EXPOSED_CUT_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_CUT_COPPER);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_OXIDIZED_CUT_COPPER_STAIRS);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_WEATHERED_CUT_COPPER_STAIRS);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_EXPOSED_CUT_COPPER_STAIRS);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_CUT_COPPER_STAIRS);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_OXIDIZED_CUT_COPPER_SLAB);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_WEATHERED_CUT_COPPER_SLAB);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_EXPOSED_CUT_COPPER_SLAB);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_WAXED_CUT_COPPER_SLAB);
        qtTranslationBuilder.auto(ModBlocks.ALLOWED_GOLD_BLOCK);

        qtTranslationBuilder.auto(ModCreativeModeTabs.FRANCIUM_TAB_KEY);
        qtTranslationBuilder.auto(ModCreativeModeTabs.ALLOWED_BLOCKS_TAB_KEY);
        qtTranslationBuilder.auto(ModCreativeModeTabs.OH_MY_METEORS_KEY);

        // API
        qtTranslationBuilder.builder().add(Francium.MOD_ID + ".options", "Options");
        translateOptions(qtTranslationBuilder);
        //qtTranslationBuilder.autoTranslatePrickleConfigs("francium", FranciumConfigs.class);
    }
    // sections
    private static void addChiselingTranslations(TranslationBuilder translationBuilder) {
        // actions
        translationBuilder.add(Francium.translationString("chiseling", "action", "drop_item"), "Drops %s");
        translationBuilder.add(Francium.translationString("chiseling", "action", "drop_items"), "Drops %1$s× %2$s");
        translationBuilder.add(Francium.translationString("chiseling", "action", "give_item"), "Gives %s to the player");
        translationBuilder.add(Francium.translationString("chiseling", "action", "place_block"), "Places %s");
        translationBuilder.add(Francium.translationString("chiseling", "action", "summon_entity"), "Summons %s");
        translationBuilder.add(Francium.translationString("chiseling", "action", "drop_loot_table"), "Drops loot from %s");
        translationBuilder.add(Francium.translationString("chiseling", "action", "play_sound"), "Plays %s");
        translationBuilder.add(Francium.translationString("chiseling", "action", "summon_particle"), "Summons %1$s particle(s) of type: %2$s");
        translationBuilder.add(Francium.translationString("chiseling", "action", "fail"), "Fails");
        translationBuilder.add(Francium.translationString("chiseling", "action", "special"), "Special behavior: %s");
        translationBuilder.add(Francium.translationString("chiseling", "action", "remove"), "Disables: %s");
        translationBuilder.add(Francium.translationString("chiseling", "action", "offset"), "Offsets the drop by %s, %s, %s");

        // options
        translationBuilder.add(Francium.translationString("chiseling", "option", "or"), "Any of: %s");
        translationBuilder.add(Francium.translationString("chiseling", "option", "can_break"), "Block must be breakable");
        translationBuilder.add(Francium.translationString("chiseling", "option", "chisel_everything"), "Chisel must be able to chisel everything");
        translationBuilder.add(Francium.translationString("chiseling", "option", "test_ingredient"), "Chisel must be %s");
        translationBuilder.add(Francium.translationString("chiseling", "option", "biome"), "Must be in biome %s");
        translationBuilder.add(Francium.translationString("chiseling", "option", "dimension"), "Must be in dimension %s");
        translationBuilder.add(Francium.translationString("chiseling", "option", "test_block"), "Block must be %s");
    }










    // helpers
    private void advancementTranslate(TranslationBuilder translationBuilder, String advancementName, String type, String name) {
        translationBuilder.add(Francium.MOD_ID + "." + type + "." + advancementName, name);
    }

    private void advancementTitleTranslate(TranslationBuilder translationBuilder, String advancementName, String name) {
        advancementTranslate(translationBuilder, advancementName, "advancementTitle", name);
    }

    private void advancementDescriptionTranslate(TranslationBuilder translationBuilder, String advancementName, String name) {
        advancementTranslate(translationBuilder, advancementName, "advancementDescription", name);
    }

    private void autoTranslateAdvancement(TranslationBuilder translationBuilder, String advancement, String description) {
        advancementTitleTranslate(translationBuilder, advancement, QTTranslationBuilder.snakeToTitleCase(advancement));
        advancementDescriptionTranslate(translationBuilder, advancement, description);
    }

    private void pileTranslate(QTTranslationBuilder builder, Item item, String material) {
        builder.builder().add(item, "Pile of " + material);
    }

    private void translateOptions(QTTranslationBuilder builder) {
        FranciumConfigs defaults = new FranciumConfigs(); // needs a no-arg constructor

        for (Field field : FranciumConfigs.class.getDeclaredFields()) {
            Value meta = field.getAnnotation(Value.class);
            if (meta == null) continue;

            String key = "options.francium_2." + field.getName();
            builder.builder().add(key, QTTranslationBuilder.snakeToTitleCase(field.getName()));

            String descRight = meta.comment();
            if (meta.writeDefault()) {
                try {
                    field.setAccessible(true);
                    descRight = descRight + " d=" + field.get(defaults);
                } catch (IllegalAccessException e) {
                    throw new RuntimeException("Could not read default for " + field.getName(), e);
                }
            }
            builder.builder().add(key + ".description", descRight);
        }
    }
}
