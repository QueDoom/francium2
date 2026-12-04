package net.quedoom.francium.api.rrv.recipe.type;

import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.quet.api.rrv.ReliableClientRecipeTypeHelper;

import java.util.List;

public class TwoBlockPressingClientRecipeType extends ReliableClientRecipeTypeHelper {
    public static final ReliableClientRecipeType INSTANCE = new TwoBlockPressingClientRecipeType();

    protected TwoBlockPressingClientRecipeType() {
        super(
                "two_block_anvil_pressing",
                List.of(new ItemStack(ModBlocks.HEAVY_ANVIL)),
                82, 92
        );
    }

    @Override
    protected String namespace() {
        return Francium.MOD_ID;
    }
}
