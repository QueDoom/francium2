package net.quedoom.francium.api.rrv.recipe.type;

import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import net.minecraft.world.item.ItemStack;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModItems;
import net.quedoom.quet.api.rrv.ReliableClientRecipeTypeHelper;

import java.util.List;

public class ChiselingClientRecipeType extends ReliableClientRecipeTypeHelper {
    protected ChiselingClientRecipeType(String name, List<ItemStack> displayAndWorkstation, int width, int height) {
        super(
                name,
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
        slotDefinition.addItemSlot(0, 4 ,32);
        slotDefinition.addItemSlot(1, 60, 32);
        slotDefinition.addItemSlot(2, 28, 60);
    }
}
