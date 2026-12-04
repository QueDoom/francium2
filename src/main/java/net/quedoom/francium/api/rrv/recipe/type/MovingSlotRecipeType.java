package net.quedoom.francium.api.rrv.recipe.type;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModItems;
import net.quedoom.quet.api.rrv.ReliableClientRecipeTypeHelper;

import java.util.List;

public class MovingSlotRecipeType extends ReliableClientRecipeTypeHelper {
    public MovingSlotRecipeType() {
        super(
                "moving_slots",
                List.of(ModItems.SLOT.getDefaultInstance()),
                85, 80);
    }

    @Override
    protected String namespace() {
        return Francium.MOD_ID;
    }
}
