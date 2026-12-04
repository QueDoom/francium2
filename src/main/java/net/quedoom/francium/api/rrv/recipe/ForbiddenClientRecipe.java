package net.quedoom.francium.api.rrv.recipe;

import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.ItemLike;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.rrv.recipe.type.ForbiddenClientRecipeType;
import net.quedoom.francium.api.rrv.util.InvisibleSlot;
import net.quedoom.francium.api.rrv.util.InvisibleSlotRenderer;
import net.quedoom.francium.init.ModTags;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransfer;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransferOLD;

import java.util.List;

public class ForbiddenClientRecipe extends ReliableClientRecipeWithoutTransferOLD {
    private final SlotContent item, result;

    public ForbiddenClientRecipe(ItemLike itemLike) {
        this.item = SlotContent.of(itemLike.asItem());
        this.result = SlotContent.of(ModTags.Items.FORBIDDEN_ITEMS);
    }

    @Override
    protected ReliableClientRecipeType zeType() {
        return new ForbiddenClientRecipeType();
    }

    @Override
    public Identifier identifier() {
        return Francium.of("forbidden");
    }

    @Override
    public void addSlots(SlotPlacementDefinition builder) {
        var itemSlot = builder.addItemSlot(this.item, 5, 5);
        var resultSlot = builder.addItemSlot(this.result, 58, 24);

        itemSlot.bindOptionalSlot(new InvisibleSlotRenderer());
        resultSlot.bindOptionalSlot(new InvisibleSlotRenderer());
    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of(this.item);
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of(this.result);
    }
}
