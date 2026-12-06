package net.quedoom.francium.datagen.recipe;

import net.fabricmc.loader.impl.lib.sat4j.core.Vec;
import net.minecraft.advancements.criterion.BlockPredicate;
import net.minecraft.advancements.criterion.ItemPredicate;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.quedoom.francium.util.chiseling.*;
import net.quedoom.francium.util.chiseling.ChiselingActionTypes.*;
import net.quedoom.francium.util.chiseling.ChiselingOptionTypes.*;
import net.quedoom.quet.misc.GetPath;
import org.joml.Vector3d;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;

public record ChiselingRecipes(RecipeProvider provider, RecipeOutput output, String namespace) {

    public Draft chisel(Ingredient chisel, Block block) {
        return new Draft(chisel, block);
    }

    public Draft dropsInstead(Ingredient chisel, Block block, Item item, int count) {
        return chisel(chisel, block).drop(item, count);
    }

    public Draft dropsNothing(Ingredient chisel, Block block) {
        return chisel(chisel, block).noDrop();
    }

    public Draft convert(Ingredient chisel, Block fromBlock, Block toBlock) {
        return chisel(chisel, fromBlock).place(toBlock);
    }

    public Draft onlyInBiome(Ingredient chisel, Block block, ResourceKey<Biome> biome, ChiselingAction... successActions) {
        return chisel(chisel, block).inBiome(biome).onSuccess(successActions);
    }

    public Draft special(Ingredient chisel, Block block, SpecialActionType specialType) {
        return chisel(chisel, block).special(specialType);
    }

    public static final class Do {
        private Do() {
        }

        public static ChiselingAction fail() {
            return new FailAction();
        }

        public static ChiselingAction drop(Item item) {
            return new DropItemAction(item);
        }

        public static ChiselingAction drop(Item item, int count) {
            return new DropItemsAction(item, count);
        }

        public static ChiselingAction give(Item item, int count) {
            return new GiveItemAction(item, count);
        }

        public static ChiselingAction place(Block block) {
            return new PlaceBlockAction(block);
        }

        public static ChiselingAction summon(EntityType<?> entity) {
            return new SummonEntityAction(entity);
        }

        public static ChiselingAction loot(ResourceKey<LootTable> lootTable) {
            return new DropLootTableAction(lootTable);
        }

        public static ChiselingAction loot(Identifier lootTableId) {
            return loot(ResourceKey.create(Registries.LOOT_TABLE, lootTableId));
        }

        public static ChiselingAction loot(String namespace, String path) {
            return loot(Identifier.fromNamespaceAndPath(namespace, path));
        }

        public static ChiselingAction offset(float x, float y, float z) {
            return new OffsetAction(new Vector3f(x, y, z));
        }

        public static ChiselingAction playCustomSound(SoundEvent sound, float volume, float pitch) {
            return new PlaySoundAction(sound, volume, pitch);
        }

        public static ChiselingAction playCustomSound(SoundEvent sound) {
            return new PlaySoundAction(sound, 1, 1);
        }

        public static ChiselingAction summonParticle(SimpleParticleType type) {
            return new SummonParticleAction(type, new Vector3d(), new Vector3d(), 1, 0.02);
        }
        public static ChiselingAction summonParticle(SimpleParticleType type, Vector3d spawnOffset, Vector3d randomSpread, int count, double speed) {
            return new SummonParticleAction(type, spawnOffset, randomSpread, count, speed);
        }
        public static ChiselingAction summonParticle(SimpleParticleType type, double spawnOffsetX, double spawnOffsetY, double spawnOffsetZ, double randomSpreadX, double randomSpreadY, double randomSpreadZ, int count, double speed) {
            return new SummonParticleAction(type, new Vector3d(spawnOffsetX, spawnOffsetY, spawnOffsetZ), new Vector3d(randomSpreadX, randomSpreadY, randomSpreadZ), count, speed);
        }

        public static ChiselingAction special(SpecialActionType specialType) {
            return new SpecialAction(specialType);
        }

        public static ChiselingAction containingItems() {
            return special(SpecialActionType.BLOCK_CONTAINING_ITEMS);
        }

        public static ChiselingAction containingBlock() {
            return special(SpecialActionType.BLOCK_CONTAINING_BLOCK);
        }

        public static ChiselingAction woodenCasingWithHeavyAnvil() {
            return special(SpecialActionType.WOODEN_CASING_WITH_HEAVY_ANVIL);
        }

        public static ChiselingAction bedrockPlateau() {
            return special(SpecialActionType.BEDROCK_PLATEAU);
        }

        public static ChiselingAction eighthsEatable() {
            return special(SpecialActionType.EIGHTHS_EATABLE_BLOCK);
        }

        public static ChiselingAction ancientBuns() {
            return special(SpecialActionType.ANCIENT_BUNS);
        }

        public static ChiselingAction remove(RemoveActionType removeType) {
            return new RemoveAction(removeType);
        }

        public static ChiselingAction noDrop() {
            return remove(RemoveActionType.DROP_ITEM);
        }

        public static ChiselingAction noDestroy() {
            return remove(RemoveActionType.DESTROY_BLOCK);
        }

        public static ChiselingAction noParticles() {
            return remove(RemoveActionType.PARTICLES);
        }

        public static ChiselingAction noSound() {
            return remove(RemoveActionType.SOUND);
        }

        public static ChiselingAction noHurt() {
            return remove(RemoveActionType.HURT_CHISEL);
        }

        public static ChiselingAction noCustomDrops() {
            return remove(RemoveActionType.DROP_CUSTOM_ITEMS);
        }
    }

    public static final class If {
        private If() {
        }

        public static ChiselingOption block(Block block) {
            return new TestBlockOption(block);
        }

        public static ChiselingOption biome(ResourceKey<Biome> biome) {
            return new BiomeOption(biome.identifier().toString());
        }

        public static ChiselingOption biome(String biomeId) {
            return new BiomeOption(biomeId);
        }

        public static ChiselingOption dimension(ResourceKey<Level> dimension) {
            return new DimensionOption(dimension.identifier().toString());
        }

        public static ChiselingOption dimension(String dimensionId) {
            return new DimensionOption(dimensionId);
        }

        public static ChiselingOption ingredient(Ingredient ingredient) {
            return new TestIngredientOption(ingredient);
        }

        public static ChiselingOption item(ItemLike... items) {
            return new TestIngredientOption(Ingredient.of(items));
        }

        public static ChiselingOption itemPredicate(ItemPredicate predicate, Component description) {
            return new ItemPredicateOption(predicate, description);
        }

        public static ChiselingOption itemPredicate(ItemPredicate predicate, String description) {
            return itemPredicate(predicate, Component.literal(description));
        }

        public static ChiselingOption blockPredicate(BlockPredicate predicate, Component description) {
            return new BlockPredicateOption(predicate, description);
        }

        public static ChiselingOption blockPredicate(BlockPredicate predicate, String description) {
            return blockPredicate(predicate, Component.literal(description));
        }

        public static ChiselingOption canBreak() {
            return new CanBreakOption();
        }

        public static ChiselingOption canChiselEverything() {
            return new CanChiselEverythingOption();
        }

        public static ChiselingOption any(ChiselingOption... options) {
            return options.length == 1 ? options[0] : new OrOption(List.of(options));
        }

        public static ChiselingOption comment(Component comment) {
            return new CommentOption(comment);
        }

        public static ChiselingOption comment(String text) {
            return new CommentOption(Component.literal(text));
        }
    }

    public final class Draft {
        private enum Target {BOTH, SUCCESS, FAILURE}

        private final Ingredient chisel;
        private final Block block;
        private final List<ChiselingOption> options = new ArrayList<>();
        private final List<ChiselingAction> successActions = new ArrayList<>();
        private final List<ChiselingAction> failureActions = new ArrayList<>();
        private Target target = Target.SUCCESS;

        private Draft(Ingredient chisel, Block block) {
            this.chisel = chisel;
            this.block = block;
        }

        public Draft fail() {
            return add(Do.fail());
        }

        public Draft onSuccess() {
            target = Target.SUCCESS;
            return this;
        }

        public Draft onFailure() {
            target = Target.FAILURE;
            return this;
        }

        public Draft onBoth() {
            target = Target.BOTH;
            return this;
        }

        public Draft onSuccess(ChiselingAction... actions) {
            successActions.addAll(List.of(actions));
            return this;
        }

        public Draft onFailure(ChiselingAction... actions) {
            failureActions.addAll(List.of(actions));
            return this;
        }

        public Draft always(ChiselingAction... actions) {
            onSuccess(actions);
            return onFailure(actions);
        }

        public Draft add(ChiselingAction... actions) {
            switch (target) {
                case SUCCESS -> onSuccess(actions);
                case FAILURE -> onFailure(actions);
                case BOTH -> always(actions);
            }
            return this;
        }

        public Draft drop(Item item) {
            return add(Do.drop(item));
        }

        public Draft drop(Item item, int count) {
            return add(Do.drop(item, count));
        }

        public Draft give(Item item, int count) {
            return add(Do.give(item, count));
        }

        public Draft place(Block blockToPlace) {
            return add(Do.place(blockToPlace));
        }

        public Draft summon(EntityType<?> entity) {
            return add(Do.summon(entity));
        }

        public Draft loot(ResourceKey<LootTable> lootTable) {
            return add(Do.loot(lootTable));
        }

        public Draft loot(Identifier lootTableId) {
            return add(Do.loot(lootTableId));
        }

        public Draft loot(String path) {
            return add(Do.loot(namespace, path));
        }

        public Draft offset(float x, float y, float z) {
            return add(Do.offset(x, y, z));
        }

        public Draft special(SpecialActionType specialType) {
            return add(Do.special(specialType));
        }

        public Draft containingItems() {
            return add(Do.containingItems());
        }

        public Draft containingBlock() {
            return add(Do.containingBlock());
        }

        public Draft woodenCasingWithHeavyAnvil() {
            return add(Do.woodenCasingWithHeavyAnvil());
        }

        public Draft bedrockPlateau() {
            return add(Do.bedrockPlateau());
        }

        public Draft eighthsEatable() {
            return add(Do.eighthsEatable());
        }

        public Draft ancientBuns() {
            return add(Do.ancientBuns());
        }

        public Draft noDrop() {
            return add(Do.noDrop());
        }

        public Draft noDestroy() {
            return add(Do.noDestroy());
        }

        public Draft noParticles() {
            return add(Do.noParticles());
        }

        public Draft noSound() {
            return add(Do.noSound());
        }

        public Draft noHurt() {
            return add(Do.noHurt());
        }

        public Draft noCustomDrops() {
            return add(Do.noCustomDrops());
        }

        public Draft when(ChiselingOption... conditions) {
            options.addAll(List.of(conditions));
            return this;
        }

        public Draft ifBlock(Block requiredBlock) {
            return when(If.block(requiredBlock));
        }

        public Draft inBiome(ResourceKey<Biome> biome) {
            return when(If.biome(biome));
        }

        public Draft inBiome(String biomeId) {
            return when(If.biome(biomeId));
        }

        public Draft inDimension(ResourceKey<Level> dimension) {
            return when(If.dimension(dimension));
        }

        public Draft inDimension(String dimensionId) {
            return when(If.dimension(dimensionId));
        }

        public Draft ifIngredient(Ingredient ingredient) {
            return when(If.ingredient(ingredient));
        }

        public Draft ifItem(ItemLike... items) {
            return when(If.item(items));
        }

        public Draft ifItemPredicate(ItemPredicate predicate, Component description) {
            return when(If.itemPredicate(predicate, description));
        }

        public Draft ifItemPredicate(ItemPredicate predicate, String description) {
            return when(If.itemPredicate(predicate, description));
        }

        public Draft ifBlockPredicate(BlockPredicate predicate, Component description) {
            return when(If.blockPredicate(predicate, description));
        }

        public Draft ifBlockPredicate(BlockPredicate predicate, String description) {
            return when(If.blockPredicate(predicate, description));
        }

        public Draft ifCanBreak() {
            return when(If.canBreak());
        }

        public Draft ifCanChiselEverything() {
            return when(If.canChiselEverything());
        }

        public Draft ifAny(ChiselingOption... anyOptions) {
            return when(If.any(anyOptions));
        }

        public Draft comment(Component comment) {
            return when(If.comment(comment));
        }

        public Draft comment(String text) {
            return when(If.comment(text));
        }

        private static List<ChiselingOption> flatten(List<ChiselingOption> in) {
            List<ChiselingOption> out = new ArrayList<>();
            for (ChiselingOption option : in) {
                if (option instanceof OrOption(List<ChiselingOption> options1) && options1.size() == 1) {
                    out.addAll(flatten(options1));
                } else {
                    out.add(option);
                }
            }
            return out;
        }

        private ChiselingRecipeBuilder build() {
            return new ChiselingRecipeBuilder(chisel, block,
                    new ChiselingOptions(List.copyOf(flatten(options))),
                    new ChiselingResult(List.copyOf(failureActions)),
                    new ChiselingResult(List.copyOf(successActions)), namespace);
        }

        public void save() {
            ChiselingRecipeBuilder builder = build();
            builder.unlockedBy("has", provider.has(builder.chisel().values.get(0).value()));
            ResourceKey<Recipe<?>> recipeId = ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(namespace, "chiseling/" + GetPath.get(block)));
            builder.save(output, recipeId);
        }

        public void save(String suffix) {
            ResourceKey<Recipe<?>> recipeId = ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(namespace, "chiseling/" + GetPath.get(block) + "_" + suffix));
            ChiselingRecipeBuilder builder = build();
            builder.unlockedBy("has", provider.has(builder.chisel().values.get(0).value()));
            builder.save(output, recipeId);
        }
    }
}