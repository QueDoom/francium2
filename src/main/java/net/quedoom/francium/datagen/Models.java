package net.quedoom.francium.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.*;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.quedoom.francium.Francium;
import net.quedoom.francium.datagen.model.FranciumBlockModelGenerators;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.init.ModItems;
import net.quedoom.francium.datagen.model.ThiccModelGenerators;
import net.quedoom.quet.datagen.models.QTBlockModelGenerators;
import net.quedoom.quet.datagen.models.QTItemModelGenerators;
import net.quedoom.quet.datagen.models.QueTModelProvider;

import java.util.Optional;

public class Models extends QueTModelProvider {
    public Models(FabricPackOutput output) {
        super(output);
    }

    @Override
    protected String namespace() {
        return Francium.MOD_ID;
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockModelGenerators, QTBlockModelGenerators qtBlockModelGenerators) {
        ThiccModelGenerators thiccF = new ThiccModelGenerators(blockModelGenerators, qtBlockModelGenerators);
        FranciumBlockModelGenerators franciumGen = new FranciumBlockModelGenerators(blockModelGenerators, qtBlockModelGenerators);

        blockModelGenerators.family(ModBlocks.STONE_CASING);
        blockModelGenerators.family(ModBlocks.OBSIDIAN_CASING);
        blockModelGenerators.family(ModBlocks.ECHO_BLOCK);
        blockModelGenerators.family(ModBlocks.RUBBER_BLOCK);
        blockModelGenerators.family(ModBlocks.STEEL_BLOCK);

        blockModelGenerators.family(ModBlocks.INFUSED_BEDROCK);
        blockModelGenerators.family(ModBlocks.VOIDSTONE);
        blockModelGenerators.family(ModBlocks.SMALL_RIP_IN_REALITY);

        blockModelGenerators.family(ModBlocks.COBBLED_TUFF);
        blockModelGenerators.family(ModBlocks.COAL_TUFF_ORE);
        blockModelGenerators.family(ModBlocks.COPPER_TUFF_ORE);

        Identifier woodenCasingModel = ModelLocationUtils.getModelLocation(ModBlocks.WOODEN_CASING);
        Identifier stoneCasingModel = ModelLocationUtils.getModelLocation(ModBlocks.STONE_CASING);
        Identifier obsidianCasingModel = ModelLocationUtils.getModelLocation(ModBlocks.OBSIDIAN_CASING);
        Identifier bedrockCasingModel = ModelLocationUtils.getModelLocation(ModBlocks.BEDROCK_CASING);

        // region slabs

        slab(blockModelGenerators, Blocks.COARSE_DIRT, ModBlocks.COARSE_DIRT_SLAB);
        slab(blockModelGenerators, Blocks.DIRT, ModBlocks.DIRT_SLAB);
        slab(blockModelGenerators, Blocks.SAND, ModBlocks.SAND_SLAB);
        slab(blockModelGenerators, Blocks.RED_SAND, ModBlocks.RED_SAND_SLAB);
        slab(blockModelGenerators, Blocks.CLAY, ModBlocks.CLAY_SLAB);
        slab(blockModelGenerators, Blocks.GRAVEL, ModBlocks.GRAVEL_SLAB);
        slab(blockModelGenerators, Blocks.SOUL_SAND, ModBlocks.SOUL_SLAB);

        // endregion slabs

        thiccF.thickCrop(ModBlocks.THICK_POTATO);
        thiccF.thickCropFoliage(ModBlocks.THICK_POTATO_FOLIAGE);
        thiccF.thickCropWithMultibleFaceTextures(ModBlocks.THICK_CARROT);
        thiccF.thickCropFoliage(ModBlocks.THICK_CARROT_FOLIAGE);
        thiccF.thickCrop(ModBlocks.THICK_BEETROOT);
        thiccF.thickCropFoliage(ModBlocks.THICK_BEETROOT_FOLIAGE);
        thiccF.thickCropWithoutItem(Blocks.MELON);
        thiccF.thickCropWithoutItem(Blocks.PUMPKIN);
        thiccF.rotatableThickCropWithFaceWithoutItem(Blocks.CARVED_PUMPKIN, Blocks.PUMPKIN);
        thiccF.thickApple(ModBlocks.THICK_APPLE);

        blockModelGenerators.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.WOODEN_CASING_CONTAINING_BLOCK, BlockModelGenerators.plainVariant(woodenCasingModel)));
        blockModelGenerators.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.STONE_CASING_CONTAINING_BLOCK, BlockModelGenerators.plainVariant(stoneCasingModel)));
        blockModelGenerators.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.OBSIDIAN_CASING_CONTAINING_BLOCK, BlockModelGenerators.plainVariant(obsidianCasingModel)));
        blockModelGenerators.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.BEDROCK_CASING_CONTAINING_BLOCK, BlockModelGenerators.plainVariant(bedrockCasingModel)));
        blockModelGenerators.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.WOODEN_CASING_CONTAINING_ITEMS, BlockModelGenerators.plainVariant(woodenCasingModel)));
        blockModelGenerators.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.STONE_CASING_CONTAINING_ITEMS, BlockModelGenerators.plainVariant(stoneCasingModel)));
        blockModelGenerators.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.OBSIDIAN_CASING_CONTAINING_ITEMS, BlockModelGenerators.plainVariant(obsidianCasingModel)));
        blockModelGenerators.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(ModBlocks.BEDROCK_CASING_CONTAINING_ITEMS, BlockModelGenerators.plainVariant(bedrockCasingModel)));

        // region Allowed

        blockModelGenerators.family(ModBlocks.ALLOWED_GOLD_BLOCK);

        blockModelGenerators.family(ModBlocks.ALLOWED_COPPER_BLOCK)
                .donateModelTo(ModBlocks.ALLOWED_COPPER_BLOCK, ModBlocks.ALLOWED_WAXED_COPPER_BLOCK);
        blockModelGenerators.family(ModBlocks.ALLOWED_EXPOSED_COPPER)
                .donateModelTo(ModBlocks.ALLOWED_EXPOSED_COPPER, ModBlocks.ALLOWED_WAXED_EXPOSED_COPPER);
        blockModelGenerators.family(ModBlocks.ALLOWED_WEATHERED_COPPER)
                .donateModelTo(ModBlocks.ALLOWED_WEATHERED_COPPER, ModBlocks.ALLOWED_WAXED_WEATHERED_COPPER);
        blockModelGenerators.family(ModBlocks.ALLOWED_OXIDIZED_COPPER)
                .donateModelTo(ModBlocks.ALLOWED_OXIDIZED_COPPER, ModBlocks.ALLOWED_WAXED_OXIDIZED_COPPER);

        blockModelGenerators.family(ModBlocks.ALLOWED_CUT_COPPER)
                .stairs(ModBlocks.ALLOWED_CUT_COPPER_STAIRS)
                .slab(ModBlocks.ALLOWED_CUT_COPPER_SLAB)
                .donateModelTo(ModBlocks.ALLOWED_CUT_COPPER, ModBlocks.ALLOWED_WAXED_CUT_COPPER)
                .donateModelTo(ModBlocks.ALLOWED_CUT_COPPER_STAIRS, ModBlocks.ALLOWED_WAXED_CUT_COPPER_STAIRS)
                .donateModelTo(ModBlocks.ALLOWED_CUT_COPPER_SLAB, ModBlocks.ALLOWED_WAXED_CUT_COPPER_SLAB);

        blockModelGenerators.family(ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER)
                .stairs(ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER_STAIRS)
                .slab(ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER_SLAB)
                .donateModelTo(ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER, ModBlocks.ALLOWED_WAXED_OXIDIZED_CUT_COPPER)
                .donateModelTo(ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER_STAIRS, ModBlocks.ALLOWED_WAXED_OXIDIZED_CUT_COPPER_STAIRS)
                .donateModelTo(ModBlocks.ALLOWED_OXIDIZED_CUT_COPPER_SLAB, ModBlocks.ALLOWED_WAXED_OXIDIZED_CUT_COPPER_SLAB);

        blockModelGenerators.family(ModBlocks.ALLOWED_WEATHERED_CUT_COPPER)
                .stairs(ModBlocks.ALLOWED_WEATHERED_CUT_COPPER_STAIRS)
                .slab(ModBlocks.ALLOWED_WEATHERED_CUT_COPPER_SLAB)
                .donateModelTo(ModBlocks.ALLOWED_WEATHERED_CUT_COPPER, ModBlocks.ALLOWED_WAXED_WEATHERED_CUT_COPPER)
                .donateModelTo(ModBlocks.ALLOWED_WEATHERED_CUT_COPPER_STAIRS, ModBlocks.ALLOWED_WAXED_WEATHERED_CUT_COPPER_STAIRS)
                .donateModelTo(ModBlocks.ALLOWED_WEATHERED_CUT_COPPER_SLAB, ModBlocks.ALLOWED_WAXED_WEATHERED_CUT_COPPER_SLAB);

        blockModelGenerators.family(ModBlocks.ALLOWED_EXPOSED_CUT_COPPER)
                .stairs(ModBlocks.ALLOWED_EXPOSED_CUT_COPPER_STAIRS)
                .slab(ModBlocks.ALLOWED_EXPOSED_CUT_COPPER_SLAB)
                .donateModelTo(ModBlocks.ALLOWED_EXPOSED_CUT_COPPER, ModBlocks.ALLOWED_WAXED_EXPOSED_CUT_COPPER)
                .donateModelTo(ModBlocks.ALLOWED_EXPOSED_CUT_COPPER_STAIRS, ModBlocks.ALLOWED_WAXED_EXPOSED_CUT_COPPER_STAIRS)
                .donateModelTo(ModBlocks.ALLOWED_EXPOSED_CUT_COPPER_SLAB, ModBlocks.ALLOWED_WAXED_EXPOSED_CUT_COPPER_SLAB);

        blockModelGenerators.family(ModBlocks.ALLOWED_CHISELED_COPPER)
                .donateModelTo(ModBlocks.ALLOWED_CHISELED_COPPER, ModBlocks.ALLOWED_WAXED_CHISELED_COPPER);
        blockModelGenerators.family(ModBlocks.ALLOWED_OXIDIZED_CHISELED_COPPER)
                .donateModelTo(ModBlocks.ALLOWED_OXIDIZED_CHISELED_COPPER, ModBlocks.ALLOWED_WAXED_OXIDIZED_CHISELED_COPPER);
        blockModelGenerators.family(ModBlocks.ALLOWED_WEATHERED_CHISELED_COPPER)
                .donateModelTo(ModBlocks.ALLOWED_WEATHERED_CHISELED_COPPER, ModBlocks.ALLOWED_WAXED_WEATHERED_CHISELED_COPPER);
        blockModelGenerators.family(ModBlocks.ALLOWED_EXPOSED_CHISELED_COPPER)
                .donateModelTo(ModBlocks.ALLOWED_EXPOSED_CHISELED_COPPER, ModBlocks.ALLOWED_WAXED_EXPOSED_CHISELED_COPPER);
        //endregion Allowed
    }

    private static void slab(BlockModelGenerators gen, Block fullBlock, Block slab) {
        if (fullBlock == null) {
            throw new IllegalStateException("Full input not generated yet");
        }

        TextureMapping mapping = TextureMapping.cube(fullBlock);

        Identifier bottom = ModelTemplates.SLAB_BOTTOM.create(slab, mapping, gen.modelOutput);
        Identifier top = ModelTemplates.SLAB_TOP.create(slab, mapping, gen.modelOutput);
        Identifier full = ModelLocationUtils.getModelLocation(fullBlock);

        gen.blockStateOutput.accept(BlockModelGenerators.createSlab(
                slab,
                BlockModelGenerators.plainVariant(bottom),
                BlockModelGenerators.plainVariant(top),
                BlockModelGenerators.plainVariant(full)));

        gen.registerSimpleItemModel(slab, bottom);
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerators, QTItemModelGenerators qtItemModelGenerators) {
        qtItemModelGenerators.addFlatItems();

        itemModelGenerators.generateFlatItem(ModItems.DIRT_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CLAY_PILE, PILE_FLAT_ITEM);
        qtItemModelGenerators.generateGenerated(ModItems.WET_BRICK);
        itemModelGenerators.generateFlatItem(ModItems.MUD_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DRIED_MUD_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SAWDUST, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BROKEN_STICK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GRAVEL_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SAND_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RED_SAND_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GLASS_SHARDS, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ANDESITE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIORITE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GRANITE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COAL_DUST, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLD_ORE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DEEPSLATE_GOLD_ORE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GOLD_DUST, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IRON_ORE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DEEPSLATE_IRON_ORE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.IRON_DUST, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COPPER_ORE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DEEPSLATE_COPPER_ORE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.COPPER_DUST, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIAMOND_ORE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DEEPSLATE_DIAMOND_ORE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIAMOND_DUST, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DEEPSLATE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TUFF_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.TUFF_ZONG, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CALCITE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AMETHYST_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DRIPSTONE_PILE, PILE_FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.NETHERRACK_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BLACKSTONE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SOUL_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BASALT_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.NETHER_GOLD_ORE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.NETHER_QUARTZ_ORE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.NETHER_QUARTZ_DUST, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ANCIENT_DUST, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.NETHERITE_DUST, PILE_FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.END_STONE_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PURPUR_PILE, PILE_FLAT_ITEM);

        qtItemModelGenerators.generateGenerated(ModItems.OBSIDIAN_COATED_LEATHER);

        itemModelGenerators.generateFlatItem(ModItems.STEEL_IN_A_BOTTLE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STEEL_DUST, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STEEL_BOWL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STEEL_INGOT, ModelTemplates.FLAT_ITEM);

        qtItemModelGenerators.generate(ModItems.OBSIDIAN_CHISEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        qtItemModelGenerators.generate(ModItems.BEDROCK_CHISEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        qtItemModelGenerators.generate(ModItems.VOIDSTONE_CHISEL, ModelTemplates.FLAT_HANDHELD_ITEM);
        qtItemModelGenerators.generate(ModItems.STEEL_CLEAVER, ModelTemplates.FLAT_HANDHELD_ITEM);
        qtItemModelGenerators.generate(ModItems.BEDROCK_CLEAVER, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.BEDROCK_PILE, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BEDROCK_PEBBLES, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BEDROCK_FLAKE, FLAKE_FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.VOIDSTONE_GEM, FLAKE_FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.BARK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.LEAF, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GRASS, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.WOODEN_SHEARS, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.ROCK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SHARP_ROCK, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DEEPSLATE_ROCK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SHARP_DEEPSLATE_ROCK, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AMETHYST_ROCK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SHARP_AMETHYST_ROCK, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.OBSIDIAN_ROCK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SHARP_OBSIDIAN_ROCK, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.BEDROCK_ROCK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SHARP_BEDROCK_ROCK, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.GLUE_BOTTLE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GLUE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.VEGAN_GLUE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SUPER_GLUE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.ECHO_GLUE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GLUE_MIX, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.NETHER_GLUE, ModelTemplates.FLAT_ITEM);
        qtItemModelGenerators.generateGenerated(ModItems.FIRE_ESSENCE);

        itemModelGenerators.generateFlatItem(ModItems.COAL_LUMP, PILE_FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.RAW_COPPER_CLUMP, PILE_FLAT_ITEM);
        qtItemModelGenerators.generateGenerated(ModItems.OFF_BLUE_DYE);
        qtItemModelGenerators.generateGenerated(ModItems.ANOTHER_OFF_BLUE_DYE);
        qtItemModelGenerators.generateGenerated(ModItems.LAPIS_ESSENCE);
        qtItemModelGenerators.generateGenerated(ModItems.EMERALD_SHARD);
        qtItemModelGenerators.generateGenerated(ModItems.DIAMOND_INGOT);

        itemModelGenerators.generateFlatItem(ModItems.SHARP_STICK, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STRENGTHENED_SHAFT, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.TOOLBOX, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.FLATTENED_ENDER_PEARL, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DASH_ORB, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.ANDESITE_COATED_ROCK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIORITE_COATED_ROCK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GRANITE_COATED_ROCK, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.ANDESITE_ALLOY, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DIORITE_ALLOY, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.GRANITE_ALLOY, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.FAN_BLADE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MINERAL_MIX, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DRIPSTONE_PASTE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AMETHYST_PASTE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.OBSIDIAN_PASTE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.DRIPSTONE_COATED_MINERAL_MIX, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.AMETHYST_COATED_DIAMOND, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.OBSIDIAN_INFUSED_DIAMOND, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModBlocks.STRIPPED_SUGAR_CANE.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModBlocks.STRIPPED_BAMBOO_ITEM, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.HUSK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PULP, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.CACTUS_PAPER, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.OBSIDIAN_BOOK, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.RAW_SLOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STACKED_RAW_SLOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SLOT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.STACKED_SLOT, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.CRAFTING_TOKEN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SMELTING_TOKEN, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.SMITHING_TOKEN, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.PACKED_BASALT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PACKED_CALCITE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PACKED_DEEPSLATE, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PACKED_NETHERRACK, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PACKED_DIRT, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PACKED_PLANKS, ModelTemplates.FLAT_ITEM);

        itemModelGenerators.generateFlatItem(ModItems.DENCHO_SHARD, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.CHEWING_GUM, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.MICROPLASTIC, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PLASTIC_SHEET, ModelTemplates.FLAT_ITEM);
        itemModelGenerators.generateFlatItem(ModItems.PLASTIC_CHARM, ModelTemplates.FLAT_ITEM);

    }

    public static final ModelTemplate PILE_FLAT_ITEM = createItem("pile_generated", TextureSlot.LAYER0);
    public static final ModelTemplate FLAKE_FLAT_ITEM = createItem("flake_generated", TextureSlot.LAYER0);

    private static ModelTemplate createItem(final String id, final TextureSlot... slots) {
        return new ModelTemplate(Optional.of(Francium.of("item/" + id)), Optional.empty(), slots);
    }
    
    
}
