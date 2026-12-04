package net.quedoom.francium.api.rrv.recipe.type;

import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import net.minecraft.world.item.ItemStack;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.recipe.DeepMergingRecipe;
import net.quedoom.quet.api.rrv.ReliableClientRecipeTypeHelper;

import java.util.List;

public class DeepMergingClientRecipeType extends ReliableClientRecipeTypeHelper {
    public static final ReliableClientRecipeType INSTANCE = new DeepMergingClientRecipeType();

    protected DeepMergingClientRecipeType() {
        super(
                DeepMergingRecipe.Type.ID,
                List.of(new ItemStack(ModBlocks.DEEP_MERGER)),
                122, 64
        );
    }



    @Override
    protected String namespace() {
        return Francium.MOD_ID;
    }
}
