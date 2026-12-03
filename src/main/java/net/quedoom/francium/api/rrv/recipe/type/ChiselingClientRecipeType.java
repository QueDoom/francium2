package net.quedoom.francium.api.rrv.recipe.type;

import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import net.minecraft.world.item.ItemStack;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModItems;
import net.quedoom.francium.recipe.ChiselingRecipe;
import net.quedoom.quet.api.rrv.ReliableClientRecipeTypeHelper;

import java.util.List;

public class ChiselingClientRecipeType extends ReliableClientRecipeTypeHelper {
    public ChiselingClientRecipeType() {
        super(
                ChiselingRecipe.Type.ID,
                List.of(ModItems.OBSIDIAN_CHISEL.getDefaultInstance(), ModItems.BEDROCK_CHISEL.getDefaultInstance()),
                85, 80
        );
    }

    @Override
    protected String namespace() {
        return Francium.MOD_ID;
    }

    @Override
    public void placeSlots(RecipeViewMenu.SlotDefinition slotDefinition) {
        slotDefinition.addItemSlot(0, 4, 32);
        slotDefinition.addItemSlot(1, 61, 32);
        slotDefinition.addItemSlot(2, 28, 60);
        slotDefinition.addItemSlot(3, 28, 4);
    }
}
