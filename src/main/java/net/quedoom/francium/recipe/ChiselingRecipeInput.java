package net.quedoom.francium.recipe;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeInput;
import net.quedoom.francium.util.chiseling.ChiselingContext;

public record ChiselingRecipeInput(ChiselingContext context) implements RecipeInput {
    @Override
    public ItemStack getItem(int index) {
        if (index != 0) throw new IllegalArgumentException("No chisel for slot " + index);
        return context.stack();
    }

    @Override
    public int size() {
        return 1;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }
}
