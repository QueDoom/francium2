package net.quedoom.francium.api.rrv.recipe;

import cc.cassian.rrv.api.client.RecipeScreenContext;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.rrv.recipe.type.BlowingClientRecipeType;
import net.quedoom.francium.api.rrv.recipe.type.BurningClientRecipeType;
import net.quedoom.francium.recipe.BlowingRecipe;
import net.quedoom.francium.recipe.BurningRecipe;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransfer;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransferOLD;

import java.util.List;

public class BlowingClientRecipe extends ReliableClientRecipeWithoutTransferOLD {
    private final SlotContent block, result;

    public BlowingClientRecipe(Block block, BlockState result) {
        this.block = SlotContent.of(block);
        this.result = SlotContent.of(result.getBlock());
    }

    @Override
    protected ReliableClientRecipeType zeType() {
        return BlowingClientRecipeType.INSTANCE;
    }

    @Override
    public Identifier identifier() {
        return Francium.of(BlowingRecipe.Type.ID);
    }

    @Override
    public void addSlots(SlotPlacementDefinition builder) {
        builder.addItemSlot(this.block, 4, 8);
        builder.addItemSlot(this.result, 58, 8);
    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of(this.block);
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of(this.result);
    }

}
