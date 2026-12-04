package net.quedoom.francium.api.rrv.recipe;

import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.rrv.recipe.type.DeepMergingClientRecipeType;
import net.quedoom.francium.block.menu.DeepMergerScreen;
import net.quedoom.francium.init.ModItems;
import net.quedoom.francium.recipe.DeepMergingRecipe;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithTransfer;

import java.util.List;

public class DeepMergingClientRecipe extends ReliableClientRecipeWithTransfer {
    private final SlotContent firstSlot, secondSlot, thirdSlot, glueSlot, wildcardSlot, resultSlot;
    private final int leftAlign = 4;

    public DeepMergingClientRecipe(Ingredient firstItem, Ingredient secondItem, Ingredient thirdItem, Ingredient glueItem, Ingredient wildcardItem, ItemStackTemplate resultItem) {
        super(List.of(DeepMergerScreen.class));
        this.firstSlot = SlotContent.of(firstItem);
        this.secondSlot = SlotContent.of(secondItem);
        this.thirdSlot = SlotContent.of(thirdItem);
        this.glueSlot = SlotContent.of(glueItem);
        if (wildcardItem.equals(Ingredient.of(ModItems.UNUSED_ITEM_BECAUSE_I_CANT_FIGURE_OUT_HOW_TO_MAKE_OPTIONAL_ITEMS_BECAUSE_IM_STUPID)))
            this.wildcardSlot = SlotContent.of();
            else this.wildcardSlot = SlotContent.of(wildcardItem);

        this.resultSlot = SlotContent.of(resultItem);
    }

    @Override
    protected void mapRecipesItem(RecipeTransferMap transferMap, AbstractContainerScreen<?> screen) {
        transferMap.linkSlots(0, 0);
        transferMap.linkSlots(1, 1);
        transferMap.linkSlots(2, 2);
        transferMap.linkSlots(3, 3);
        transferMap.linkSlots(4, 4);
        transferMap.linkSlots(5, 5);
    }

    @Override
    public Identifier identifier() {
        return Francium.of(DeepMergingRecipe.Type.ID);
    }


    @Override
    protected ReliableClientRecipeType zeType() {
        return DeepMergingClientRecipeType.INSTANCE;
    }

    @Override
    public void addSlots(SlotPlacementDefinition builder) {
        builder.addItemSlot(this.firstSlot, leftAlign, 4);
        builder.addItemSlot(this.secondSlot, leftAlign, 24);
        builder.addItemSlot(this.thirdSlot, leftAlign, 44);
        builder.addItemSlot(this.glueSlot, 45, 14);
        builder.addItemSlot(this.wildcardSlot, 45, 36);
        builder.addItemSlot(this.resultSlot, 98, 24);
    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of(this.firstSlot, this.secondSlot, this.thirdSlot, this.glueSlot, this.wildcardSlot);
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of(this.resultSlot);
    }
}
