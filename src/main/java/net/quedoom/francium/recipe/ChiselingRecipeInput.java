package net.quedoom.francium.recipe;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.util.chiseling.ChiselingContext;

public record ChiselingRecipeInput(ChiselingContext context, BlockState block, ItemStack item) implements RecipeInput {
    @Override
    public ItemStack getItem(int index) {
        return null;
    }

    @Override
    public int size() {
        return 0;
    }
}
