package net.quedoom.francium.util.mega_mixing;

import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.quedoom.francium.init.ModItemModels;
import net.quedoom.quet.misc.GetPath;

import java.util.Arrays;
import java.util.List;

public record MEGAIngredient(ItemModel model, List<MEGAAdditiveType> additives) {
    public MEGAIngredient(ItemModel model, MEGAAdditiveType... additives) {
        this(model, Arrays.asList(additives));
    }

    public static MEGAIngredient fromItem(ItemLike item, List<MEGAAdditiveType> additives) {
        return new MEGAIngredient(ModItemModels.getModel(BuiltInRegistries.ITEM.getKey(item.asItem())), additives);
    }
    public static MEGAIngredient fromBlock(Block block, List<MEGAAdditiveType> additives) {
        return new MEGAIngredient(ModItemModels.getModel(Identifier.fromNamespaceAndPath(BuiltInRegistries.BLOCK.getKey(block).getNamespace(), "item/" + GetPath.get(block))), additives);
    }

    public static MEGAIngredient fromItem(ItemLike item, MEGAAdditiveType... additives) {
        return new MEGAIngredient(ModItemModels.getModel(BuiltInRegistries.ITEM.getKey(item.asItem())), additives);
    }
    public static MEGAIngredient fromBlock(Block block, MEGAAdditiveType... additives) {
        return new MEGAIngredient(ModItemModels.getModel(Identifier.fromNamespaceAndPath(BuiltInRegistries.BLOCK.getKey(block).getNamespace(), "item/" + GetPath.get(block))), additives);
    }


}
