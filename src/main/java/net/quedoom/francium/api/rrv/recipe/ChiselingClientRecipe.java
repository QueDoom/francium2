package net.quedoom.francium.api.rrv.recipe;

import cc.cassian.rrv.api.client.RecipeScreenContext;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.rrv.recipe.type.ChiselingClientRecipeType;
import net.quedoom.francium.api.rrv.util.OptionalRecipeSlotRenderer;
import net.quedoom.francium.recipe.ChiselingRecipe;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransfer;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ChiselingClientRecipe extends ReliableClientRecipeWithoutTransfer {
    private static final ChiselingClientRecipeType TYPE = new ChiselingClientRecipeType();

    private final SlotContent block, chisel, result, failure;

    /**
     * 0 -> options <br>
     * 1 -> success <br>
     * 2 -> failure <br>
     */
    private final List<List<Component>> components;

    private ChiselingClientRecipe(SlotContent block, SlotContent chisel, SlotContent result,
                                  SlotContent failure, List<List<Component>> components) {
        super(Francium.of(ChiselingRecipe.Type.ID), TYPE);
        this.block = block;
        this.chisel = chisel;
        this.result = result;
        this.failure = failure;
        this.components = components;
    }

    public static ChiselingClientRecipe of(Item blockItem, Ingredient chisel, List<List<Component>> components,
                                           Optional<Ingredient> result, Optional<Ingredient> failure) {
        return new ChiselingClientRecipe(
                SlotContent.of(blockItem),
                SlotContent.of(chisel),
                result.map(SlotContent::of).orElseGet(SlotContent::of),
                failure.map(SlotContent::of).orElseGet(SlotContent::of),
                components);
    }

    public static ChiselingClientRecipe withResult(Item blockItem, Ingredient chisel, Item resultItem) {
        return new ChiselingClientRecipe(
                SlotContent.of(blockItem),
                SlotContent.of(),
                SlotContent.of(resultItem),
                SlotContent.of(),
                emptyTriList());
    }

    public static List<List<Component>> emptyTriList() {
        return List.of(List.of(), List.of(), List.of());
    }

    @Override
    public void bindSlots(RecipeViewMenu.SlotFillContext slotFillContext) {
        slotFillContext.bindSlot(0, this.block);
        slotFillContext.bindOptionalSlot(1, this.result, new OptionalRecipeSlotRenderer());
        slotFillContext.bindOptionalSlot(2, this.failure, RecipeViewMenu.OptionalSlotRenderer.DEFAULT);
        slotFillContext.bindOptionalSlot(3, this.chisel, RecipeViewMenu.OptionalSlotRenderer.DEFAULT);

        if (!this.result.isEmpty() && !components.get(1).isEmpty())
            slotFillContext.addAdditionalStackModifier(1, (stack, tooltip) -> tooltip.addAll(components.get(1)));
        if (!this.failure.isEmpty() && !components.get(2).isEmpty())
            slotFillContext.addAdditionalStackModifier(2, (stack, tooltip) -> tooltip.addAll(components.get(2)));
    }

    @Override
    public void renderRecipe(RecipeScreenContext context) {
        super.renderRecipe(context);
        if (!components.get(0).isEmpty() && isTouching(context, 30, 6))
            renderTooltip(context, components.get(0));
        if (this.result.isEmpty() && !components.get(1).isEmpty() && isTouching(context, 30, 59))
            renderTooltip(context, components.get(1));
        if (this.failure.isEmpty() && !components.get(2).isEmpty() && isTouching(context, 56, 32))
            renderTooltip(context, components.get(2));
    }

    private void renderTooltip(RecipeScreenContext context, List<Component> lines) {
        context.guiGraphics().setTooltipForNextFrame(
                Minecraft.getInstance().font, lines, Optional.empty(), context.mouseX(), context.mouseY());
    }

    private boolean isTouching(RecipeScreenContext context, int x, int y) {
        int mouseX = context.mouseX();
        int mouseY = context.mouseY();
        return mouseX > x && mouseX < x + 12 && mouseY > y && mouseY < y + 16;
    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of(this.block, this.chisel);
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of(this.result, this.failure);
    }
}
