package net.quedoom.francium.api.rrv.recipe.type;

import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.rrv.recipe.CasingCraftingClientRecipe;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.quet.api.rrv.ReliableClientRecipeTypeHelper;

import java.util.List;

public class CasingCraftingClientRecipeType extends ReliableClientRecipeTypeHelper {
    public static final CasingCraftingClientRecipeType INSTANCE = new CasingCraftingClientRecipeType();

    protected CasingCraftingClientRecipeType() {
        super(
                "casing_crafting", List.of(ModBlocks.WOODEN_CASING.asItem().getDefaultInstance()),
                153, 37
        );
    }

    @Override
    protected String namespace() {
        return Francium.MOD_ID;
    }
}
