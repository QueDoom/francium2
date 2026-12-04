package net.quedoom.francium.api.rrv.recipe;

import cc.cassian.rrv.api.client.RecipeScreenContext;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.rrv.recipe.type.BasicAnvilPressingClientRecipeType;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransfer;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransferOLD;

import java.util.List;

public class BasicAnvilPressingClientRecipe extends ReliableClientRecipeWithoutTransferOLD {
    private final SlotContent item, block, result;

    public BasicAnvilPressingClientRecipe(Ingredient ingredient, int count, Block block, ItemStackTemplate result) {
        this.item = SlotContent.of(new ItemStack(ingredient.values.get(0), count));
        this.block = SlotContent.of(block);
        this.result = SlotContent.of(result);
    }

    @Override
    protected ReliableClientRecipeType zeType() {
        return BasicAnvilPressingClientRecipeType.INSTANCE;
    }

    @Override
    public Identifier identifier() {
        return Francium.of("anvil_pressing");
    }

    @Override
    public void addSlots(SlotPlacementDefinition builder) {
        var itemSlot = builder.addItemSlot(this.item, 4, 45);
        var blockSlot = builder.addItemSlot(this.item, 4, 68);
        var resultSlot = builder.addItemSlot(this.item, 44, 68);
    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of(this.item, this.block);
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of(result);
    }
}
