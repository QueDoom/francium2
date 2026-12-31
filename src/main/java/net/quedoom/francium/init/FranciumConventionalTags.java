package net.quedoom.francium.init;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.quedoom.quet.init.QueTTag;

public class FranciumConventionalTags {
    private static final QueTTag TAGS = QueTTag.builder("c");

    public static class Items {
        private static final QueTTag.QTItemTags C = TAGS.item();
        // region input items
        public static final TagKey<Item> TUFF_COBBLESTONES = C.create("cobblestones/tuff");
        public static final TagKey<Item> COBBLESTONES = C.create("cobblestones");
        // endregion input items
        public static final TagKey<Item> GEMS = C.create("gems");
        public static final TagKey<Item> VOIDSTONE_GEM = C.create("gems/voidstone");

        public static final TagKey<Item> DUSTS = C.create("dusts");
        public static final TagKey<Item> PILES = C.create("piles");

        public static final TagKey<Item> STEEL_INGOTS = C.create("ingots/steel");
        public static final TagKey<Item> RAW_DIAMONDS = C.create("raw_materials/diamond");
        public static final TagKey<Item> RAW_MATERIALS = C.create("raw_materials");

        public static final TagKey<Item> DRINKS_MILK = C.create("drinks/milk");
    }
    public static class Piles {
        public static final TagKey<Item> SANDS = pile("sands");
        public static final TagKey<Item> COLORLESS_SAND = pile("sands/colorless");
        public static final TagKey<Item> RED_SAND = pile("sands/red");

        public static final TagKey<Item> DIRTS = pile("dirts");
        public static final TagKey<Item> CLAYS = pile("clays");
        public static final TagKey<Item> MUDS = pile("muds");
        public static final TagKey<Item> DRIED_MUDS = pile("muds/dried");
        public static final TagKey<Item> GRAVELS = pile("gravels");

        public static final TagKey<Item> STONES = pile("stones");
        public static final TagKey<Item> ANDESITE = pile("stones/andesite");
        public static final TagKey<Item> DIORITE = pile("stones/diorite");
        public static final TagKey<Item> GRANITE = pile("stones/granite");
        public static final TagKey<Item> DEEPSLATE = pile("stones/deepslate");
        public static final TagKey<Item> TUFF = pile("stones/tuff");
        public static final TagKey<Item> CALCITE = pile("stones/calcite");
        public static final TagKey<Item> DRIPSTONE = pile("stones/dripstone");
        public static final TagKey<Item> AMETHYST = pile("stones/amethyst");
        public static final TagKey<Item> END_STONE = pile("stones/end_stone");
        public static final TagKey<Item> PURPUR = pile("stones/purpur");
        public static final TagKey<Item> NETHERRACK = pile("stones/netherrack");
        public static final TagKey<Item> BLACKSTONE = pile("stones/blackstone");
        public static final TagKey<Item> BASALT = pile("stones/basalt");
        public static final TagKey<Item> SOUL = pile("soul");

        public static final TagKey<Item> ORES = pile("ores");
        public static final TagKey<Item> GOLD_ORES = pile("ores/gold");
        public static final TagKey<Item> IRON_ORES = pile("ores/iron");
        public static final TagKey<Item> COPPER_ORES = pile("ores/copper");
        public static final TagKey<Item> DIAMOND_ORES = pile("ores/diamond");
        public static final TagKey<Item> QUARTZ_ORES = pile("ores/quartz");


        private static TagKey<Item> pile(String name) {
            return TAGS.item().create("piles/" + name);
        }
    }

    public static class Dusts {
        public static final TagKey<Item> GOLD = dust("gold");
        public static final TagKey<Item> IRON = dust("iron");
        public static final TagKey<Item> COPPER = dust("copper");
        public static final TagKey<Item> DIAMOND = dust("diamond");
        public static final TagKey<Item> COAL = dust("coal");
        public static final TagKey<Item> QUARTZ = dust("quartz");
        public static final TagKey<Item> ANCIENT = dust("ancient");
        public static final TagKey<Item> NETHERITE = dust("netherite");
        public static final TagKey<Item> STEEL = dust("steel");

        private static TagKey<Item> dust(String name) {
            return TAGS.item().create("dusts/" + name);
        }
    }

    public static class Blocks {
        private static final QueTTag.QTBlockTags C = TAGS.block();

        public static final TagKey<Block> TUFF_COBBLESTONES = C.create("cobblestones/tuff");
        public static final TagKey<Block> COBBLESTONES = C.create("cobblestones");
    }

}
