package net.quedoom.francium.api.rrv.recipe.type;

import net.minecraft.world.item.ItemStack;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.recipe.BrickOvenRecipe;
import net.quedoom.quet.api.rrv.ReliableClientRecipeTypeHelper;

import java.util.List;

public class BrickOvenClientRecipeType extends ReliableClientRecipeTypeHelper {
    public static final BrickOvenClientRecipeType INSTANCE = new BrickOvenClientRecipeType();

    public BrickOvenClientRecipeType() {
        super(
                BrickOvenRecipe.Type.ID,
                List.of(ModBlocks.BRICK_OVEN.asItem().getDefaultInstance()),
                90, 64
        );
    }

    @Override
    protected String namespace() {
        return Francium.MOD_ID;
    }
}
