package net.quedoom.francium.api.rrv.recipe;

import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.resources.Identifier;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransfer;

import java.util.List;

public class ChiselingClientRecipe extends ReliableClientRecipeWithoutTransfer {
    public ChiselingClientRecipe(Identifier identifier, ReliableClientRecipeType type) {
        super(identifier, type);
    }

    @Override
    public void bindSlots(RecipeViewMenu.SlotFillContext slotFillContext) {

    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of();
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of();
    }
}
