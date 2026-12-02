package net.quedoom.francium.api.rrv.recipe;

import cc.cassian.rrv.api.client.RecipeScreenContext;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.rrv.recipe.type.ChiselingClientRecipeType;
import net.quedoom.francium.recipe.ChiselingRecipe;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransfer;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public class ChiselingClientRecipe extends ReliableClientRecipeWithoutTransfer {
    private final SlotContent input, failure, result;

    public ChiselingClientRecipe(Ingredient input, ItemLike failure, ItemLike result) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input);
        this.failure = SlotContent.of(failure.asItem());
        this.result = SlotContent.of(result.asItem());

    }
    public ChiselingClientRecipe(ItemLike input, ItemLike failure, ItemLike result) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input.asItem());
        this.failure = SlotContent.of(failure.asItem());
        this.result = SlotContent.of(result.asItem());
    }

    public ChiselingClientRecipe(Ingredient input) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input);
        this.failure = SlotContent.of();
        this.result = SlotContent.of();
    }
    public ChiselingClientRecipe(ItemLike input) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input.asItem());
        this.failure = SlotContent.of();
        this.result = SlotContent.of();
    }

    private ChiselingClientRecipe(Ingredient input, ItemLike result, boolean _bool) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input);
        this.failure = SlotContent.of();
        this.result = SlotContent.of(result.asItem());
    }
    private ChiselingClientRecipe(ItemLike input, ItemLike result, boolean _bool) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input.asItem());
        this.failure = SlotContent.of();
        this.result = SlotContent.of(result.asItem());
    }

    private ChiselingClientRecipe(Ingredient input, ItemLike failure, int _int) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input);
        this.failure = SlotContent.of(failure.asItem());
        this.result = SlotContent.of();
    }
    private ChiselingClientRecipe(ItemLike input, ItemLike failure, int _int) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input.asItem());
        this.failure = SlotContent.of(failure.asItem());
        this.result = SlotContent.of();
    }

    public ChiselingClientRecipe withResult(Ingredient input, ItemLike result) {
        return new ChiselingClientRecipe(input, result, true);
    }
    public ChiselingClientRecipe withResult(ItemLike input, ItemLike result) {
        return new ChiselingClientRecipe(input, result, true);
    }
    public ChiselingClientRecipe withFailure(Ingredient input, ItemLike failure) {
        return new ChiselingClientRecipe(input, failure, 1);
    }
    public ChiselingClientRecipe withFailure(ItemLike input, ItemLike failure) {
        return new ChiselingClientRecipe(input, failure, 1);
    }

    @Override
    public void bindSlots(RecipeViewMenu.SlotFillContext slotFillContext) {
        slotFillContext.bindSlot(0, this.input);
        slotFillContext.bindOptionalSlot(1, this.result, RecipeViewMenu.OptionalSlotRenderer.DEFAULT);
    }

    @Override
    public void renderRecipe(RecipeScreenContext context) {
        super.renderRecipe(context);
        if (isTouchingQuestingMarkThing(context, 30, 6)) {
            renderTooltip(context, Francium.translatable("rrv", "chiseling", ));
        }
        if (isTouchingQuestingMarkThing(context, 30, 59)) {

        }
        if (isTouchingQuestingMarkThing(context, 56, 32)) {

        }
    }

    private void renderTooltip(RecipeScreenContext context, Component component) {
        context.guiGraphics().setTooltipForNextFrame(component, context.mouseX(), context.mouseY());
    }

    private boolean isTouchingQuestingMarkThing(RecipeScreenContext context, int x, int y) {
        int mouseX = context.mouseX();
        int mouseY = context.mouseY();
       return mouseX > x && mouseX < y + 12 && mouseY < y + 16 && mouseY > y;
    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of(this.input);
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of(this.failure, this.result);
    }
}
