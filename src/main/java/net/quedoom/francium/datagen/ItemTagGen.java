package net.quedoom.francium.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.*;
import net.quedoom.quet.init.ModRegistrator;
import net.quedoom.quet.init.QueTTag;
import net.quedoom.quet.misc.TagSet;
import net.quedoom.quet.misc.TagSets;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ItemTagGen extends FabricTagsProvider.ItemTagsProvider {
    private final BlockTagsProvider blockTags;

    public ItemTagGen(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture, BlockTagsProvider blockTags) {
        super(output, registryLookupFuture, blockTags);
        this.blockTags = blockTags;
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        //input tags
        generateItemTagsFromBlockTags(getItemTagsFromBlockTags(ModTags.Blocks.class, Francium.MOD_ID));

        conventional();

        valueLookupBuilder(ModTags.Items.ADDITIVE_ECHO)
                .addOptionalTag(
                        ModTags.Items.SMALL_ECHO
                );
        valueLookupBuilder(ModTags.Items.ADDITIVE_VEGO)
                .addOptionalTag(
                        ModTags.Items.SMALL_VEGETATION
                );
        valueLookupBuilder(ModTags.Items.ADDITIVE_NETHER)
                .add(
                        Items.MAGMA_CREAM,
                        ModItems.FIRE_ESSENCE
                );
        valueLookupBuilder(ModTags.Items.RENDERS_UPRIGHT_IN_FRYING_PAN)
                .add(
                        ModItems.FRYING_PAN,
                        ModItems.POT
                );
        valueLookupBuilder(ModTags.Items.LEVER_BASE)
                .addOptionalTag(ItemTags.STONE_TOOL_MATERIALS);
        valueLookupBuilder(ModTags.Items.LEVER_TOP)
                .add(Items.STICK);
        valueLookupBuilder(ItemTags.STONE_TOOL_MATERIALS)
                .add(ModBlocks.COBBLED_TUFF.asItem());
        valueLookupBuilder(ItemTags.REPAIRS_DIAMOND_ARMOR)
                .remove(Items.DIAMOND)
                .add(ModItems.DIAMOND_INGOT);
        valueLookupBuilder(ItemTags.DIAMOND_TOOL_MATERIALS)
                .remove(Items.DIAMOND)
                .add(ModItems.DIAMOND_INGOT);
        valueLookupBuilder(ModTags.Items.OFF_BLUE_DYES)
                .add(
                        ModItems.OFF_BLUE_DYE,
                        ModItems.ANOTHER_OFF_BLUE_DYE
                );
        valueLookupBuilder(ModTags.Items.STEEL_TOOL_MATERIALS)
                .addOptionalTag(FranciumConventionalTags.Items.STEEL_INGOTS);
        valueLookupBuilder(ModTags.Items.CLEAVERS)
                .add(
                    ModItems.STEEL_CLEAVER,
                    ModItems.BEDROCK_CLEAVER
                );
        valueLookupBuilder(ModTags.Items.ITEMS_TO_THICKABLE_CROPS)
                .add(
                        Items.POTATO,
                        Items.CARROT,
                        Items.BEETROOT
                );
        valueLookupBuilder(ItemTags.SHOVELS)
                .add(
                        ModItems.SHARP_STICK,
                        ModItems.SHARP_ROCK,
                        ModItems.SHARP_AMETHYST_ROCK,
                        ModItems.SHARP_DEEPSLATE_ROCK,
                        ModItems.SHARP_OBSIDIAN_ROCK,
                        ModItems.SHARP_BEDROCK_ROCK
                );

        valueLookupBuilder(ModTags.Items.DOESNT_PATH)
                .add(
                        ModItems.SHARP_STICK,
                        ModItems.SHARP_ROCK,
                        ModItems.SHARP_AMETHYST_ROCK,
                        ModItems.SHARP_DEEPSLATE_ROCK,
                        ModItems.SHARP_OBSIDIAN_ROCK,
                        ModItems.SHARP_BEDROCK_ROCK
                );

        valueLookupBuilder(ItemTags.PICKAXES)
                .add(
                        ModItems.SHARP_STICK,
                        ModItems.SHARP_ROCK,
                        ModItems.SHARP_AMETHYST_ROCK,
                        ModItems.SHARP_DEEPSLATE_ROCK,
                        ModItems.SHARP_OBSIDIAN_ROCK,
                        ModItems.SHARP_BEDROCK_ROCK
                );

        valueLookupBuilder(ItemTags.AXES)
                .add(
                        ModItems.SHARP_STICK,
                        ModItems.SHARP_ROCK,
                        ModItems.SHARP_AMETHYST_ROCK,
                        ModItems.SHARP_DEEPSLATE_ROCK,
                        ModItems.SHARP_OBSIDIAN_ROCK,
                        ModItems.SHARP_BEDROCK_ROCK
                );

        valueLookupBuilder(ModTags.Items.NO_HOE_MULTITOOL)
                .add(
                        ModItems.SHARP_STICK,
                        ModItems.SHARP_ROCK
                );

        valueLookupBuilder(ModTags.Items.WOODEN_MERGER_GLUE)
                .add(ModItems.GLUE)
                .add(ModItems.VEGAN_GLUE)
                .add(ModItems.WOODEN_PLATE)
        ;

        valueLookupBuilder(ModTags.Items.DEEP_MERGER_GLUE)
                .addTag(ModTags.Items.WOODEN_MERGER_GLUE)
                .add(ModItems.ECHO_GLUE)
                .add(ModItems.SUPER_GLUE)
        ;

        valueLookupBuilder(ModTags.Items.SMALL_VEGETATION)
                .add(ModItems.LEAF)
                .add(ModItems.GRASS)
                .add(Items.SHORT_GRASS);

        valueLookupBuilder(ModTags.Items.BIG_VEGETATION)
                .addOptionalTag(ItemTags.LEAVES);
        valueLookupBuilder(ModTags.Items.MEAT)
                .add(
                        Items.RABBIT,
                        Items.COOKED_RABBIT,
                        Items.BEEF,
                        Items.COOKED_BEEF,
                        Items.MUTTON,
                        Items.COOKED_MUTTON,
                        Items.PORKCHOP,
                        Items.COOKED_PORKCHOP,
                        Items.CHICKEN,
                        Items.COOKED_CHICKEN
                );
        valueLookupBuilder(ModTags.Items.FISH)
                .add(
                        Items.COD,
                        Items.COOKED_COD,
                        Items.SALMON,
                        Items.COOKED_SALMON,
                        Items.TROPICAL_FISH
                );
        valueLookupBuilder(ModTags.Items.SMALL_ECHO)
                .add(Items.ECHO_SHARD);

        valueLookupBuilder(ModTags.Items.BIG_ECHO)
                .add(ModBlocks.ECHO_BLOCK.asItem());

        valueLookupBuilder(ModTags.Items.AMETHYST_ROCK_MATERIALS)
                .add(
                        Items.AMETHYST_BLOCK,
                        Items.AMETHYST_SHARD,
                        Items.AMETHYST_CLUSTER
                );
        valueLookupBuilder(ModTags.Items.OBSIDIAN_ROCK_MATERIALS)
                .add(
                        Items.OBSIDIAN
                );

        valueLookupBuilder(ModTags.Items.BEDROCK_ROCK_MATERIALS)
                .add(
                        ModItems.BEDROCK_PEBBLES,
                        ModItems.BEDROCK_FLAKE
                );
        valueLookupBuilder(ModTags.Items.VOIDSTONE_TOOL_MATERIALS)
                .add(
                        ModItems.VOIDSTONE_GEM
                );

        valueLookupBuilder(ModTags.Items.LEAF_ITEMS)
                .add(ModItems.LEAF)
                .addOptionalTag(ItemTags.LEAVES);

        valueLookupBuilder(ModTags.Items.ECHO_ITEMS)
                .add(
                        Items.ECHO_SHARD,
                        ModBlocks.ECHO_BLOCK.asItem()
                );

        valueLookupBuilder(ModTags.Items.PACKED_BLOCKS)
                .add(
                        ModItems.PACKED_CALCITE,
                        ModItems.PACKED_BASALT,
                        ModItems.PACKED_DEEPSLATE,
                        ModItems.PACKED_NETHERRACK,
                        ModItems.PACKED_DIRT,
                        ModItems.PACKED_PLANKS
                );
        valueLookupBuilder(ModTags.Items.MAKES_PAPER)
                .add(
                        ModItems.SAWDUST,
                        ModItems.BARK,
                        ModItems.HUSK
                );


    }

    private void conventional() {
        pilesAndDustsConventional();
        valueLookupBuilder(ModTags.Items.FORBIDDEN_ITEMS)
                .add(
                        ModBlocks.FORBIDDEN_DUST.asItem(),
                        ModBlocks.FORBIDDEN_FLAKE.asItem()
                );
        valueLookupBuilder(FranciumConventionalTags.Items.TUFF_COBBLESTONES)
                .add(
                        ModBlocks.COBBLED_TUFF.asItem()
                );
        valueLookupBuilder(FranciumConventionalTags.Items.COBBLESTONES)
                .addOptionalTag(FranciumConventionalTags.Items.TUFF_COBBLESTONES);

        valueLookupBuilder(ConventionalItemTags.COPPER_RAW_MATERIALS)
                .add(
                        ModItems.COPPER_DUST,
                        ModItems.DEEPSLATE_COPPER_ORE_PILE
                );
        valueLookupBuilder(ConventionalItemTags.IRON_RAW_MATERIALS)
                .add(
                        ModItems.IRON_ORE_PILE,
                        ModItems.DEEPSLATE_IRON_ORE_PILE
                );
        valueLookupBuilder(ConventionalItemTags.COPPER_RAW_MATERIALS)
                .add(
                        ModItems.COPPER_ORE_PILE,
                        ModItems.DEEPSLATE_COPPER_ORE_PILE
                );
        valueLookupBuilder(FranciumConventionalTags.Items.STEEL_INGOTS)
                .add(
                        ModItems.STEEL_INGOT
                );
        valueLookupBuilder(FranciumConventionalTags.Items.RAW_DIAMONDS)
                .add(
                        ModItems.DIAMOND_ORE_PILE,
                        ModItems.DEEPSLATE_DIAMOND_ORE_PILE
                );
        valueLookupBuilder(FranciumConventionalTags.Items.RAW_MATERIALS)
                .addOptionalTag(FranciumConventionalTags.Items.RAW_DIAMONDS);
        valueLookupBuilder(ConventionalItemTags.RAW_MATERIALS)
                .add(ModItems.RAW_COPPER_CLUMP);

        valueLookupBuilder(FranciumConventionalTags.Items.DRINKS_MILK)
                .add(
                        Items.MILK_BUCKET
                );
    }

    private void pilesAndDustsConventional() {
        // sands
        valueLookupBuilder(FranciumConventionalTags.Piles.RED_SAND)
                .add(ModItems.RED_SAND_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.COLORLESS_SAND)
                .add(ModItems.SAND_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.SANDS)
                .addOptionalTag(FranciumConventionalTags.Piles.COLORLESS_SAND)
                .addOptionalTag(FranciumConventionalTags.Piles.RED_SAND);

        // dirt-like
        valueLookupBuilder(FranciumConventionalTags.Piles.DIRTS)
                .add(ModItems.DIRT_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.CLAYS)
                .add(ModItems.CLAY_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.DRIED_MUDS)
                .add(ModItems.DRIED_MUD_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.MUDS)
                .add(ModItems.MUD_PILE)
                .addOptionalTag(FranciumConventionalTags.Piles.DRIED_MUDS);
        valueLookupBuilder(FranciumConventionalTags.Piles.GRAVELS)
                .add(ModItems.GRAVEL_PILE);

        // stones
        valueLookupBuilder(FranciumConventionalTags.Piles.ANDESITE).add(ModItems.ANDESITE_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.DIORITE).add(ModItems.DIORITE_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.GRANITE).add(ModItems.GRANITE_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.DEEPSLATE).add(ModItems.DEEPSLATE_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.TUFF).add(ModItems.TUFF_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.CALCITE).add(ModItems.CALCITE_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.DRIPSTONE).add(ModItems.DRIPSTONE_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.AMETHYST).add(ModItems.AMETHYST_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.END_STONE).add(ModItems.END_STONE_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.PURPUR).add(ModItems.PURPUR_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.NETHERRACK).add(ModItems.NETHERRACK_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.BLACKSTONE).add(ModItems.BLACKSTONE_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.BASALT).add(ModItems.BASALT_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.SOUL).add(ModItems.SOUL_PILE);

        valueLookupBuilder(FranciumConventionalTags.Piles.STONES)
                .addOptionalTag(FranciumConventionalTags.Piles.ANDESITE)
                .addOptionalTag(FranciumConventionalTags.Piles.DIORITE)
                .addOptionalTag(FranciumConventionalTags.Piles.GRANITE)
                .addOptionalTag(FranciumConventionalTags.Piles.DEEPSLATE)
                .addOptionalTag(FranciumConventionalTags.Piles.TUFF)
                .addOptionalTag(FranciumConventionalTags.Piles.CALCITE)
                .addOptionalTag(FranciumConventionalTags.Piles.DRIPSTONE)
                .addOptionalTag(FranciumConventionalTags.Piles.AMETHYST)
                .addOptionalTag(FranciumConventionalTags.Piles.END_STONE)
                .addOptionalTag(FranciumConventionalTags.Piles.PURPUR)
                .addOptionalTag(FranciumConventionalTags.Piles.NETHERRACK)
                .addOptionalTag(FranciumConventionalTags.Piles.BLACKSTONE)
                .addOptionalTag(FranciumConventionalTags.Piles.BASALT);

        // ores
        valueLookupBuilder(FranciumConventionalTags.Piles.GOLD_ORES)
                .add(ModItems.GOLD_ORE_PILE)
                .add(ModItems.DEEPSLATE_GOLD_ORE_PILE)
                .add(ModItems.NETHER_GOLD_ORE_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.IRON_ORES)
                .add(ModItems.IRON_ORE_PILE)
                .add(ModItems.DEEPSLATE_IRON_ORE_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.COPPER_ORES)
                .add(ModItems.COPPER_ORE_PILE)
                .add(ModItems.DEEPSLATE_COPPER_ORE_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.DIAMOND_ORES)
                .add(ModItems.DIAMOND_ORE_PILE)
                .add(ModItems.DEEPSLATE_DIAMOND_ORE_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.QUARTZ_ORES)
                .add(ModItems.NETHER_QUARTZ_ORE_PILE);
        valueLookupBuilder(FranciumConventionalTags.Piles.ORES)
                .addOptionalTag(FranciumConventionalTags.Piles.GOLD_ORES)
                .addOptionalTag(FranciumConventionalTags.Piles.IRON_ORES)
                .addOptionalTag(FranciumConventionalTags.Piles.COPPER_ORES)
                .addOptionalTag(FranciumConventionalTags.Piles.DIAMOND_ORES)
                .addOptionalTag(FranciumConventionalTags.Piles.QUARTZ_ORES);

        // dusts
        valueLookupBuilder(FranciumConventionalTags.Dusts.GOLD).add(ModItems.GOLD_DUST);
        valueLookupBuilder(FranciumConventionalTags.Dusts.IRON).add(ModItems.IRON_DUST);
        valueLookupBuilder(FranciumConventionalTags.Dusts.COPPER).add(ModItems.COPPER_DUST);
        valueLookupBuilder(FranciumConventionalTags.Dusts.DIAMOND).add(ModItems.DIAMOND_DUST);
        valueLookupBuilder(FranciumConventionalTags.Dusts.COAL).add(ModItems.COAL_DUST);
        valueLookupBuilder(FranciumConventionalTags.Dusts.QUARTZ).add(ModItems.NETHER_QUARTZ_DUST);
        valueLookupBuilder(FranciumConventionalTags.Dusts.ANCIENT).add(ModItems.ANCIENT_DUST);
        valueLookupBuilder(FranciumConventionalTags.Dusts.NETHERITE).add(ModItems.NETHERITE_DUST);
        valueLookupBuilder(FranciumConventionalTags.Dusts.STEEL).add(ModItems.STEEL_DUST);

        valueLookupBuilder(FranciumConventionalTags.Items.DUSTS)
                .addOptionalTag(FranciumConventionalTags.Dusts.GOLD)
                .addOptionalTag(FranciumConventionalTags.Dusts.IRON)
                .addOptionalTag(FranciumConventionalTags.Dusts.COPPER)
                .addOptionalTag(FranciumConventionalTags.Dusts.DIAMOND)
                .addOptionalTag(FranciumConventionalTags.Dusts.COAL)
                .addOptionalTag(FranciumConventionalTags.Dusts.QUARTZ)
                .addOptionalTag(FranciumConventionalTags.Dusts.ANCIENT)
                .addOptionalTag(FranciumConventionalTags.Dusts.NETHERITE)
                .addOptionalTag(FranciumConventionalTags.Dusts.STEEL);

        valueLookupBuilder(FranciumConventionalTags.Items.PILES)
                .addOptionalTag(FranciumConventionalTags.Piles.SANDS)
                .addOptionalTag(FranciumConventionalTags.Piles.DIRTS)
                .addOptionalTag(FranciumConventionalTags.Piles.CLAYS)
                .addOptionalTag(FranciumConventionalTags.Piles.MUDS)
                .addOptionalTag(FranciumConventionalTags.Piles.GRAVELS)
                .addOptionalTag(FranciumConventionalTags.Piles.STONES)
                .addOptionalTag(FranciumConventionalTags.Piles.SOUL)
                .addOptionalTag(FranciumConventionalTags.Piles.ORES);
    }


    public static TagSets getItemTagsFromBlockTags(Class<?> tagsClass, String namespace) {
        return getItemTagsFromBlockTags(tagsClass, namespace, false);
    }

    public static TagSets getItemTagsFromBlockTags(Class<?> tagsClass, String namespace, boolean addToSets) {
        final ModRegistrator modRegistrator = new ModRegistrator(namespace);
        final QueTTag.QTItemTags Q = QueTTag.builder(namespace).item();
        final List<TagKey<Item>> output = new ArrayList<>();
        final List<TagKey<Block>> blocks = new ArrayList<>();
        for (Field field : tagsClass.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers())) continue;
            try {
                field.setAccessible(true);
                if (field.get(null) instanceof TagKey<?> tag && tag.isFor(Registries.BLOCK)) {
                    output.add(Q.create(tag.location().getPath()));
                    blocks.add(((TagKey<Block>) tag));
                }
            } catch (IllegalAccessException e) {
                modRegistrator.LOGGER.error("Could not read tag field {}", field.getName(), e);
            }
        }
        final List<TagSet> sets = new ArrayList<>();
        int i = 0;
        for (TagKey<Item> itemTag : output) {
            sets.add(new TagSet(itemTag, blocks.get(i)));
            i += 1;
        }
        TagSets tagSets = new TagSets(sets, modRegistrator);
        if (addToSets)
            TagSets.addTags(tagSets);
        return tagSets;
    }

    protected void generateItemTagsFromBlockTags(TagSets sets) {
        for (TagSet set : sets.sets()) {
            valueLookupBuilder(set.item())
                    .addAll(set.toItemArray());
        }
    }


}
