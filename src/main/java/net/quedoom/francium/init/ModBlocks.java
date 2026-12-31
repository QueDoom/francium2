package net.quedoom.francium.init;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.quedoom.francium.Francium;
import net.quedoom.francium.block.*;
import net.quedoom.francium.block.thicc_farming.EighthsEatableBlockWithStem;
import net.quedoom.francium.block.thicc_farming.FallingEighthsEatableBlock;
import net.quedoom.francium.block.thicc_farming.ThickFoliageBlock;
import net.quedoom.quet.init.QueTBlock;
import net.quedoom.quet.init.QueTItem;
import net.quedoom.quet.item.QTTooltip;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;

public class ModBlocks  {
    private static final QueTBlock Q = new QueTBlock(Francium.MOD_ID);
    private static final QueTItem ITEMS = new QueTItem(Francium.MOD_ID);

    public static final Block GLUE_MIXER = Q.register("glue_mixer", WoodenMixerBlock::new, BlockBehaviour.Properties.of()
            .ignitedByLava().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS).noOcclusion()
            .strength(2.5F, 3.5F).sound(SoundType.WOOD));
    public static final Block OBSIDIAN_MIXER = Q.register("obsidian_mixer", ObsidianMixerBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN).noOcclusion().randomTicks());
    public static final Block BEDROCK_MIXER = Q.register("bedrock_mixer", MixerBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK).noOcclusion().randomTicks());

    public static final Block WOODEN_MERGER = Q.register("wooden_merger", WoodenMergerBlock::new, BlockBehaviour.Properties.of()
            .ignitedByLava().mapColor(Blocks.OAK_PLANKS.defaultMapColor()).instrument(NoteBlockInstrument.BASS)
            .strength(2.5F, 3.5F).sound(SoundType.WOOD));
    public static final Block DRIPSTONE_SPIKES = Q.register("dripstone_spikes", DripstoneSpikesBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.DRIPSTONE_BLOCK).noOcclusion());
    public static final Block DEEP_MERGER = Q.register("deep_merger", DeepMergerBlock::new, BlockBehaviour.Properties.of()
            .noOcclusion().mapColor(Blocks.DRIPSTONE_BLOCK.defaultMapColor()).instrument(NoteBlockInstrument.BASS)
            .strength(4.5F, 3.5F).sound(SoundType.DEEPSLATE).requiresCorrectToolForDrops());

    public static final Block BUNDLE_TABLE = Q.register("bundle_table", BundleTableBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion());
    public static final Block TRADER_BENCH = Q.register("trader_bench", TraderBenchBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion());

    public static final Block MEGA_MIXER_ADDITIVES = Q.register("mega_mixer_additives", MEGAMixerAdditivesBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BARRIER).noCollision().noOcclusion().mapColor(MapColor.NONE), false);
    public static final Block MEGA_MIXER_GHOST = Q.register("mega_mixer_ghost", MEGAMixerGhostBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BARRIER).mapColor(MapColor.NONE).noOcclusion(), false);
    public static final Block MEGA_MIXER_CENTER = Q.register("mega_mixer_center", MEGAMixerCenterBlock::new, BlockBehaviour.Properties.ofFullCopy(MEGA_MIXER_ADDITIVES), false);

    public static final Block MEGA_CAMPFIRE_COALS = Q.register("mega_campfire_coals", MEGACampfireCoals::new, BlockBehaviour.Properties.ofFullCopy(Blocks.COAL_BLOCK), false);
    public static final Block MEGA_CAMPFIRE_FIRE = Q.register("mega_campfire_fire", AirLikeBlock::new, BlockBehaviour.Properties.of().replaceable().noCollision().noLootTable(), false);

    public static final Block KILN = Q.register("kiln", KilnBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS), false);

    public static final Block BRICK_OVEN = Q.register("brick_oven", BrickOvenBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BRICKS).noOcclusion());

    public static final Block WOODEN_CASING = Q.register("wooden_casing", WoodenCasingBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_PLANKS).noOcclusion());
    public static final Block STONE_CASING = Q.register("stone_casing", StoneCasingBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.STONE).noOcclusion());
    public static final Block OBSIDIAN_CASING = Q.register("obsidian_casing", ObsidianCasingBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN).noOcclusion());
    public static final Block BEDROCK_CASING = Q.register("bedrock_casing", BedrockCasingBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK).noOcclusion());

    public static final Block PILE_OF_LEAVES = Q.register("pile_of_leaves", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES), false);

    public static final Block WOODEN_CASING_CONTAINING_BLOCK = Q.register("wooden_casing_containing_block", p -> new BlockContainingBlock(WOODEN_CASING, p),
            BlockBehaviour.Properties.ofFullCopy(WOODEN_CASING).noOcclusion(), false);
    public static final Block STONE_CASING_CONTAINING_BLOCK = Q.register("stone_casing_containing_block", p -> new BlockContainingBlock(STONE_CASING, p),
            BlockBehaviour.Properties.ofFullCopy(STONE_CASING).noOcclusion().requiresCorrectToolForDrops(), false);
    public static final Block OBSIDIAN_CASING_CONTAINING_BLOCK = Q.register("obsidian_casing_containing_block", p -> new BlockContainingBlock(OBSIDIAN_CASING, p),
            BlockBehaviour.Properties.ofFullCopy(OBSIDIAN_CASING).noOcclusion().requiresCorrectToolForDrops(), false);
    public static final Block BEDROCK_CASING_CONTAINING_BLOCK = Q.register("bedrock_casing_containing_block", p -> new BlockContainingBlock(BEDROCK_CASING, p),
            BlockBehaviour.Properties.ofFullCopy(OBSIDIAN_CASING).noOcclusion().requiresCorrectToolForDrops(), false);

    public static final Block WOODEN_CASING_CONTAINING_ITEMS = Q.register("wooden_casing_containing_items", p -> new BlockContainingItems(WOODEN_CASING, p),
            BlockBehaviour.Properties.ofFullCopy(WOODEN_CASING).noLootTable().noOcclusion(), false);
    public static final Block STONE_CASING_CONTAINING_ITEMS = Q.register("stone_casing_containing_items", p -> new BlockContainingItems(STONE_CASING, p),
            BlockBehaviour.Properties.ofFullCopy(STONE_CASING).noLootTable().noOcclusion().requiresCorrectToolForDrops(), false);
    public static final Block OBSIDIAN_CASING_CONTAINING_ITEMS = Q.register("obsidian_casing_containing_items", p -> new BlockContainingItems(OBSIDIAN_CASING, p),
            BlockBehaviour.Properties.ofFullCopy(OBSIDIAN_CASING).noLootTable().noOcclusion().requiresCorrectToolForDrops(), false);
    public static final Block BEDROCK_CASING_CONTAINING_ITEMS = Q.register("bedrock_casing_containing_items", p -> new BlockContainingItems(BEDROCK_CASING, p),
            BlockBehaviour.Properties.ofFullCopy(OBSIDIAN_CASING).noLootTable().noOcclusion().requiresCorrectToolForDrops(), false);
    public static final Block HEAVY_ANVIL = Q.register("heavy_anvil", HeavyAnvilBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.ANVIL).noOcclusion());
    public static final Block WOODEN_CASING_WITH_HEAVY_ANVIL = Q.register("wooden_casing_with_heavy_anvil", WoodenCasingWithHeavyAnvilBlock::new,
            BlockBehaviour.Properties.ofFullCopy(WOODEN_CASING).noOcclusion(), false);

    public static final Block BEDROCK_PLATEAU = Q.register("bedrock_plateau", BedrockPlateauBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK), false);
    public static final Item BEDROCK_PLATEAU_ITEM = ITEMS.register(ITEMS.create("bedrock_plateau"), p -> new BlockItem(BEDROCK_PLATEAU, p) {
        @Override
        public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
            super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
            QTTooltip.of(builder, this, Francium.MOD_ID).addStatic();
        }
    }, new Item.Properties());
    public static final Block BEDROCK_CRUSHER = Q.register("bedrock_crusher", BedrockCrusherBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK));
    public static final Block INTERACTIONAL_SHIFTER = Q.register("interactional_shifter", InteractionalShifterBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK));
    public static final Block VOIDSTONE = Q.register("voidstone", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK));
    public static final Block SMALL_RIP_IN_REALITY = Q.register("small_rip_in_reality", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK).noOcclusion().noCollision());

    // region slabs
    public static final Block COARSE_DIRT_SLAB = registerFallableSlab("coarse_dirt_slab", "minecraft:coarse_dirt", BlockBehaviour.Properties.ofFullCopy(Blocks.COARSE_DIRT));
    public static final Block DIRT_SLAB = registerFallableSlab("dirt_slab", "minecraft:dirt", BlockBehaviour.Properties.ofFullCopy(Blocks.DIRT));
    public static final Block SAND_SLAB = registerFallableSlab("sand_slab", "minecraft:sand", BlockBehaviour.Properties.ofFullCopy(Blocks.RED_SAND));
    public static final Block RED_SAND_SLAB = registerFallableSlab("red_sand_slab", "minecraft:red_sand", BlockBehaviour.Properties.ofFullCopy(Blocks.SAND));
    public static final Block CLAY_SLAB = registerFallableSlab("clay_slab", "minecraft:clay", BlockBehaviour.Properties.ofFullCopy(Blocks.CLAY));
    public static final Block GRAVEL_SLAB = registerFallableSlab("gravel_slab", "minecraft:gravel", BlockBehaviour.Properties.ofFullCopy(Blocks.GRAVEL));
    public static final Block SOUL_SLAB = registerFallableSlab("soul_slab", "minecraft:soul_sand", BlockBehaviour.Properties.ofFullCopy(Blocks.SOUL_SAND));

    // endregion slabs

    private static Block registerFallableSlab(String name, String fullBlock, BlockBehaviour.Properties properties) {
        return Q.register(name, p -> new FallingSlabBlock(fullBlock, p), properties);
    }

    // region packed blocks

    public static final Block MINERAL_MIX_BLOCK = Q.register("mineral_mix_block", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ANDESITE));
    public static final Block ECHO_BLOCK = Q.register("echo_block", Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.SCULK), false);
    public static final Block HEAVY_SCULK = Q.register("heavy_sculk", HeavySculkBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.SCULK));
    public static final Block RUBBER_BLOCK = Q.register("rubber_block", BlockBehaviour.Properties.ofFullCopy(Blocks.HONEYCOMB_BLOCK));
    public static final Block STEEL_BLOCK = Q.register("steel_block", BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK));
    public static final Block STEEL_WEDGE = Q.register("steel_wedge", SteelWedgeBlock::new, BlockBehaviour.Properties.ofFullCopy(STEEL_BLOCK).noOcclusion());

    public static final Block COBBLED_TUFF = Q.register("cobbled_tuff", BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF).strength(1.75F, 6.5F));
    public static final Block COAL_TUFF_ORE = Q.register("coal_tuff_ore", BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF).strength(2.25F, 7F));
    public static final Block COPPER_TUFF_ORE = Q.register("copper_tuff_ore", BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF).strength(2.25F, 7F));
    //endregion packed blocks

    public static final Block SMOOTH_CACTUS = Q.register("smooth_cactus", SmoothCactusBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noOcclusion().randomTicks().strength(0.4F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY));
    public static final Block BELLOW = Q.register("bellow", BellowBlock::new, BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noOcclusion().strength(0.9F).sound(SoundType.WOOD).pushReaction(PushReaction.BLOCK));
    public static final Block FAN = Q.register("fan", FanBlock::new, BlockBehaviour.Properties.of().mapColor(DyeColor.WHITE).noOcclusion().strength(0.9F).sound(SoundType.IRON).pushReaction(PushReaction.BLOCK));
    public static final Block STOKED_FIRE = Q.register("stoked_fire", StokedFireBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.FIRE), false);

    public static final Block BEDROCK_CHUNK = Q.register("bedrock_chunk", BlockBehaviour.Properties.of()
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
            .strength(-1.0F, 3600000.0F)
            .noLootTable()
            .isValidSpawn(Blocks::never));

    public static final Block INFUSED_BEDROCK_CHUNK = Q.register("infused_bedrock_chunk", BlockBehaviour.Properties.ofFullCopy(BEDROCK_CHUNK));
    public static final Block INFUSED_BEDROCK = Q.register("infused_bedrock", BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK));

    public static final Block FORBIDDEN_DUST = Q.register("forbidden_dust", DustBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_WIRE));
    public static final Block FORBIDDEN_FLAKE = Q.register("forbidden_flake", DustBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_WIRE));

    public static final Block SPECIAL_FORBIDDEN_DUST = Q.register("special_forbidden_dust", DustBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_WIRE), false);
    public static final Block SPECIAL_FORBIDDEN_FLAKE = Q.register("special_forbidden_flake", DustBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_WIRE), false);
    public static final Block SMALL_SPECIAL_FORBIDDEN_FLAKE = Q.register("small_special_forbidden_flake", DustBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.REDSTONE_WIRE), false);

    public static final Block ANCIENT_BUNS = Q.register("ancient_buns", AncientBunsBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.ANCIENT_DEBRIS));
    public static final Block STRIPPED_SUGAR_CANE = Q.register("stripped_sugar_cane", StrippedSugarCaneBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.SUGAR_CANE));
    public static final Block STRIPPED_BAMBOO = Q.register("stripped_bamboo", BambooStalkBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BAMBOO), false);
    public static final Item STRIPPED_BAMBOO_ITEM = registerItem(createItem("stripped_bamboo"), Item::new, new Item.Properties());

    public static final Block FRYING_PAN_CAMPFIRE = Q.register("frying_pan_campfire", p -> new FryingPanCampfireBlock(true, 1, p), BlockBehaviour.Properties.ofFullCopy(Blocks.CAMPFIRE).sound(SoundType.IRON), false);
    public static final Block POT_CAMPFIRE = Q.register("pot_campfire", p -> new PotCampfireBlock(true, 1, p), BlockBehaviour.Properties.ofFullCopy(Blocks.CAMPFIRE).sound(SoundType.IRON), false);
    public static final Block STOKED_CAMPFIRE = Q.register("stoked_campfire", p -> new StokedCampfireBlock(true, 2, p), BlockBehaviour.Properties.ofFullCopy(Blocks.CAMPFIRE), false);

    public static final Block SAWED_BLOCK = Q.register("sawed_block", SawedBlock::new, BlockBehaviour.Properties.of().noLootTable().strength(-1).noOcclusion(), false);

    public static final Block THICK_POTATO = Q.register("thick_potato", p -> new EighthsEatableBlockWithStem("minecraft:potato", 1, 0.15F, p), BlockBehaviour.Properties.ofFullCopy(Blocks.MELON).strength(-1f).noLootTable().noOcclusion().pushReaction(PushReaction.BLOCK));
    public static final Block THICK_POTATO_FOLIAGE = Q.register("thick_potato_foliage", p -> new ThickFoliageBlock(THICK_POTATO, Optional.of(Items.POTATO), p), thickFoliage(), false);
    public static final Block THICK_CARROT = Q.register("thick_carrot", p -> new EighthsEatableBlockWithStem("minecraft:carrot", p), BlockBehaviour.Properties.ofFullCopy(Blocks.MELON).strength(-1f).noLootTable().noOcclusion().pushReaction(PushReaction.BLOCK));
    public static final Block THICK_CARROT_FOLIAGE = Q.register("thick_carrot_foliage", p -> new ThickFoliageBlock(THICK_CARROT, Optional.of(Items.CARROT), p), thickFoliage(), false);
    public static final Block THICK_BEETROOT = Q.register("thick_beetroot", p -> new EighthsEatableBlockWithStem("minecraft:beetroot", 1, 0.05F, p), BlockBehaviour.Properties.ofFullCopy(Blocks.MELON).strength(-1f).noLootTable().noOcclusion().pushReaction(PushReaction.BLOCK));
    public static final Block THICK_BEETROOT_FOLIAGE = Q.register("thick_beetroot_foliage", p -> new ThickFoliageBlock(THICK_BEETROOT, Optional.of(Items.BEETROOT_SEEDS), p), thickFoliage(), false);
    public static final Block THICK_APPLE = Q.register("thick_apple",  p -> new FallingEighthsEatableBlock("minecraft:apple", p), BlockBehaviour.Properties.ofFullCopy(Blocks.MELON).strength(-1f).noLootTable().noOcclusion());

    private static BlockBehaviour.Properties thickFoliage() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollision().strength(-1).noLootTable().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY);
    }

    static {
        registerItem(createItem("echo_block"), p -> new BlockItem(ECHO_BLOCK, p), new Item.Properties().rarity(Rarity.UNCOMMON));
    }

    public static Item registerItem(ResourceKey<Item> key, Function<Item.Properties, Item> itemFactory, Item.Properties properties) {
        Item item = itemFactory.apply(properties.setId(key));
        if (item instanceof BlockItem blockItem) {
            blockItem.registerBlocks(Item.BY_BLOCK, item);
        }

        return Registry.register(BuiltInRegistries.ITEM, key, item);
    }

    public static ResourceKey<Item> createItem(String name) {
        // Create the chisel key.
        return ResourceKey.create(Registries.ITEM, Q.of(name));
    }


    // <editor-fold desc="Allowed Folding">
    // FORBIDDEN
    public static final Block ALLOWED_GOLD_BLOCK = Q.register(
            "allowed_gold_block",
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.GOLD)
                    .instrument(NoteBlockInstrument.BELL)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .sound(SoundType.METAL)
    );
    public static final Block ALLOWED_COPPER_BLOCK = Q.register(
            "allowed_copper_block",
            p -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.UNAFFECTED, p),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_ORANGE)
                    .requiresCorrectToolForDrops()
                    .strength(3.0F, 6.0F)
                    .instrument(NoteBlockInstrument.TRUMPET)
                    .sound(SoundType.COPPER)
    );
    public static final Block ALLOWED_EXPOSED_COPPER = Q.register(
            "allowed_exposed_copper",
            p -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.EXPOSED, p),
            BlockBehaviour.Properties.ofFullCopy(ALLOWED_COPPER_BLOCK).instrument(NoteBlockInstrument.TRUMPET_EXPOSED).mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
    );
    public static final Block ALLOWED_WEATHERED_COPPER = Q.register(
            "allowed_weathered_copper",
            p -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.WEATHERED, p),
            BlockBehaviour.Properties.ofFullCopy(ALLOWED_COPPER_BLOCK).instrument(NoteBlockInstrument.TRUMPET_WEATHERED).mapColor(MapColor.WARPED_STEM)
    );
    public static final Block ALLOWED_OXIDIZED_COPPER = Q.register(
            "allowed_oxidized_copper",
            p -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.OXIDIZED, p),
            BlockBehaviour.Properties.ofFullCopy(ALLOWED_COPPER_BLOCK).instrument(NoteBlockInstrument.TRUMPET_OXIDIZED).mapColor(MapColor.WARPED_NYLIUM)
    );
    public static final Block ALLOWED_OXIDIZED_CUT_COPPER = Q.register(
            "allowed_oxidized_cut_copper", p -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.OXIDIZED, p), BlockBehaviour.Properties.ofFullCopy(ALLOWED_OXIDIZED_COPPER)
    );
    public static final Block ALLOWED_WEATHERED_CUT_COPPER = Q.register(
            "allowed_weathered_cut_copper",
            p -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.WEATHERED, p),
            BlockBehaviour.Properties.ofFullCopy(ALLOWED_WEATHERED_COPPER)
    );
    public static final Block ALLOWED_EXPOSED_CUT_COPPER = Q.register(
            "allowed_exposed_cut_copper", p -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.EXPOSED, p), BlockBehaviour.Properties.ofFullCopy(ALLOWED_EXPOSED_COPPER)
    );
    public static final Block ALLOWED_CUT_COPPER = Q.register(
            "allowed_cut_copper", p -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.UNAFFECTED, p), BlockBehaviour.Properties.ofFullCopy(ALLOWED_COPPER_BLOCK)
    );
    public static final Block ALLOWED_OXIDIZED_CHISELED_COPPER = Q.register(
            "allowed_oxidized_chiseled_copper",
            p -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.OXIDIZED, p),
            BlockBehaviour.Properties.ofFullCopy(ALLOWED_OXIDIZED_COPPER)
    );
    public static final Block ALLOWED_WEATHERED_CHISELED_COPPER = Q.register(
            "allowed_weathered_chiseled_copper",
            p -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.WEATHERED, p),
            BlockBehaviour.Properties.ofFullCopy(ALLOWED_WEATHERED_COPPER)
    );
    public static final Block ALLOWED_EXPOSED_CHISELED_COPPER = Q.register(
            "allowed_exposed_chiseled_copper", p -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.EXPOSED, p), BlockBehaviour.Properties.ofFullCopy(ALLOWED_EXPOSED_COPPER)
    );
    public static final Block ALLOWED_CHISELED_COPPER = Q.register(
            "allowed_chiseled_copper", p -> new WeatheringCopperFullBlock(WeatheringCopper.WeatherState.UNAFFECTED, p), BlockBehaviour.Properties.ofFullCopy(ALLOWED_COPPER_BLOCK)
    );
    public static final Block ALLOWED_WAXED_OXIDIZED_CHISELED_COPPER = Q.register(
            "allowed_waxed_oxidized_chiseled_copper", BlockBehaviour.Properties.ofFullCopy(ALLOWED_OXIDIZED_CHISELED_COPPER)
    );
    public static final Block ALLOWED_WAXED_WEATHERED_CHISELED_COPPER = Q.register(
            "allowed_waxed_weathered_chiseled_copper", BlockBehaviour.Properties.ofFullCopy(ALLOWED_WEATHERED_CHISELED_COPPER)
    );
    public static final Block ALLOWED_WAXED_EXPOSED_CHISELED_COPPER = Q.register(
            "allowed_waxed_exposed_chiseled_copper", BlockBehaviour.Properties.ofFullCopy(ALLOWED_EXPOSED_CHISELED_COPPER)
    );
    public static final Block ALLOWED_WAXED_CHISELED_COPPER = Q.register("allowed_waxed_chiseled_copper", BlockBehaviour.Properties.ofFullCopy(ALLOWED_CHISELED_COPPER));
    public static final Block ALLOWED_OXIDIZED_CUT_COPPER_STAIRS = Q.register(
            "allowed_oxidized_cut_copper_stairs",
            p -> new WeatheringCopperStairBlock(WeatheringCopper.WeatherState.OXIDIZED, ALLOWED_OXIDIZED_CUT_COPPER.defaultBlockState(), p),
            BlockBehaviour.Properties.ofFullCopy(ALLOWED_OXIDIZED_CUT_COPPER)
    );
    public static final Block ALLOWED_WEATHERED_CUT_COPPER_STAIRS = Q.register(
            "allowed_weathered_cut_copper_stairs",
            p -> new WeatheringCopperStairBlock(WeatheringCopper.WeatherState.WEATHERED, ALLOWED_WEATHERED_CUT_COPPER.defaultBlockState(), p),
            BlockBehaviour.Properties.ofFullCopy(ALLOWED_WEATHERED_COPPER)
    );
    public static final Block ALLOWED_EXPOSED_CUT_COPPER_STAIRS = Q.register(
            "allowed_exposed_cut_copper_stairs",
            p -> new WeatheringCopperStairBlock(WeatheringCopper.WeatherState.EXPOSED, ALLOWED_EXPOSED_CUT_COPPER.defaultBlockState(), p),
            BlockBehaviour.Properties.ofFullCopy(ALLOWED_EXPOSED_COPPER)
    );
    public static final Block ALLOWED_CUT_COPPER_STAIRS = Q.register(
            "allowed_cut_copper_stairs",
            p -> new WeatheringCopperStairBlock(WeatheringCopper.WeatherState.UNAFFECTED, ALLOWED_CUT_COPPER.defaultBlockState(), p),
            BlockBehaviour.Properties.ofFullCopy(ALLOWED_COPPER_BLOCK)
    );
    public static final Block ALLOWED_OXIDIZED_CUT_COPPER_SLAB = Q.register(
            "allowed_oxidized_cut_copper_slab",
            p -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.OXIDIZED, p),
            BlockBehaviour.Properties.ofFullCopy(ALLOWED_OXIDIZED_CUT_COPPER)
    );
    public static final Block ALLOWED_WEATHERED_CUT_COPPER_SLAB = Q.register(
            "allowed_weathered_cut_copper_slab",
            p -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.WEATHERED, p),
            BlockBehaviour.Properties.ofFullCopy(ALLOWED_WEATHERED_CUT_COPPER)
    );
    public static final Block ALLOWED_EXPOSED_CUT_COPPER_SLAB = Q.register(
            "allowed_exposed_cut_copper_slab",
            p -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.EXPOSED, p),
            BlockBehaviour.Properties.ofFullCopy(ALLOWED_EXPOSED_CUT_COPPER)
    );
    public static final Block ALLOWED_CUT_COPPER_SLAB = Q.register(
            "allowed_cut_copper_slab", p -> new WeatheringCopperSlabBlock(WeatheringCopper.WeatherState.UNAFFECTED, p), BlockBehaviour.Properties.ofFullCopy(ALLOWED_CUT_COPPER)
    );
    public static final Block ALLOWED_WAXED_COPPER_BLOCK = Q.register("allowed_waxed_copper_block", BlockBehaviour.Properties.ofFullCopy(ALLOWED_COPPER_BLOCK));
    public static final Block ALLOWED_WAXED_WEATHERED_COPPER = Q.register("allowed_waxed_weathered_copper", BlockBehaviour.Properties.ofFullCopy(ALLOWED_WEATHERED_COPPER));
    public static final Block ALLOWED_WAXED_EXPOSED_COPPER = Q.register("allowed_waxed_exposed_copper", BlockBehaviour.Properties.ofFullCopy(ALLOWED_EXPOSED_COPPER));
    public static final Block ALLOWED_WAXED_OXIDIZED_COPPER = Q.register("allowed_waxed_oxidized_copper", BlockBehaviour.Properties.ofFullCopy(ALLOWED_OXIDIZED_COPPER));
    public static final Block ALLOWED_WAXED_OXIDIZED_CUT_COPPER = Q.register("allowed_waxed_oxidized_cut_copper", BlockBehaviour.Properties.ofFullCopy(ALLOWED_OXIDIZED_COPPER));
    public static final Block ALLOWED_WAXED_WEATHERED_CUT_COPPER = Q.register("allowed_waxed_weathered_cut_copper", BlockBehaviour.Properties.ofFullCopy(ALLOWED_WEATHERED_COPPER));
    public static final Block ALLOWED_WAXED_EXPOSED_CUT_COPPER = Q.register("allowed_waxed_exposed_cut_copper", BlockBehaviour.Properties.ofFullCopy(ALLOWED_EXPOSED_COPPER));
    public static final Block ALLOWED_WAXED_CUT_COPPER = Q.register("allowed_waxed_cut_copper", BlockBehaviour.Properties.ofFullCopy(ALLOWED_COPPER_BLOCK));
    public static final Block ALLOWED_WAXED_OXIDIZED_CUT_COPPER_STAIRS = Q.registerStair("allowed_waxed_oxidized_cut_copper_stairs", ALLOWED_WAXED_OXIDIZED_CUT_COPPER);
    public static final Block ALLOWED_WAXED_WEATHERED_CUT_COPPER_STAIRS = Q.registerStair("allowed_waxed_weathered_cut_copper_stairs", ALLOWED_WAXED_WEATHERED_CUT_COPPER);
    public static final Block ALLOWED_WAXED_EXPOSED_CUT_COPPER_STAIRS = Q.registerStair("allowed_waxed_exposed_cut_copper_stairs", ALLOWED_WAXED_EXPOSED_CUT_COPPER);
    public static final Block ALLOWED_WAXED_CUT_COPPER_STAIRS = Q.registerStair("allowed_waxed_cut_copper_stairs", ALLOWED_WAXED_CUT_COPPER);
    public static final Block ALLOWED_WAXED_OXIDIZED_CUT_COPPER_SLAB = Q.register(
            "allowed_waxed_oxidized_cut_copper_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ALLOWED_WAXED_OXIDIZED_CUT_COPPER).requiresCorrectToolForDrops()
    );
    public static final Block ALLOWED_WAXED_WEATHERED_CUT_COPPER_SLAB = Q.register(
            "allowed_waxed_weathered_cut_copper_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ALLOWED_WAXED_WEATHERED_CUT_COPPER).requiresCorrectToolForDrops()
    );
    public static final Block ALLOWED_WAXED_EXPOSED_CUT_COPPER_SLAB = Q.register(
            "allowed_waxed_exposed_cut_copper_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ALLOWED_WAXED_EXPOSED_CUT_COPPER).requiresCorrectToolForDrops()
    );
    public static final Block ALLOWED_WAXED_CUT_COPPER_SLAB = Q.register(
            "allowed_waxed_cut_copper_slab", SlabBlock::new, BlockBehaviour.Properties.ofFullCopy(ALLOWED_WAXED_CUT_COPPER).requiresCorrectToolForDrops()
    );

    //</editor-fold>

    public static void registerBlock() {}

}
