package net.quedoom.francium.api.rrv.recipe;

import cc.cassian.rrv.api.client.RecipeScreenContext;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.client.Minecraft;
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
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ChiselingClientRecipe extends ReliableClientRecipeWithoutTransfer {
    private final SlotContent input, failure, result;
    /**0 -> options <br>
     * 1 -> result <br>
     * 2 -> failure <br>
     */
    private final List<List<Component>> components;

    public ChiselingClientRecipe(Ingredient input, List<List<Component>> components, ItemLike failure, ItemLike result) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input);
        this.failure = SlotContent.of(failure.asItem());
        this.result = SlotContent.of(result.asItem());
        this.components = components;
    }
    public ChiselingClientRecipe(ItemLike input, List<List<Component>> components, ItemLike failure, ItemLike result) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input.asItem());
        this.failure = SlotContent.of(failure.asItem());
        this.result = SlotContent.of(result.asItem());
        this.components = components;
    }

    public ChiselingClientRecipe(Ingredient input, List<List<Component>> components) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input);
        this.failure = SlotContent.of();
        this.result = SlotContent.of();
        this.components = components;
    }
    public ChiselingClientRecipe(ItemLike input, List<List<Component>> components) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input.asItem());
        this.failure = SlotContent.of();
        this.result = SlotContent.of();
        this.components = components;
    }

    private ChiselingClientRecipe(Ingredient input, List<List<Component>> components, ItemLike result, boolean _bool) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input);
        this.failure = SlotContent.of();
        this.result = SlotContent.of(result.asItem());
        this.components = components;
    }
    private ChiselingClientRecipe(ItemLike input, List<List<Component>> components, ItemLike result, boolean _bool) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input.asItem());
        this.failure = SlotContent.of();
        this.result = SlotContent.of(result.asItem());
        this.components = components;
    }

    private ChiselingClientRecipe(Ingredient input, List<List<Component>> components, ItemLike failure, int _int) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input);
        this.failure = SlotContent.of(failure.asItem());
        this.result = SlotContent.of();
        this.components = components;
    }
    private ChiselingClientRecipe(ItemLike input, List<List<Component>> components, ItemLike failure, int _int) {
        super(Francium.of(ChiselingRecipe.Type.ID), new ChiselingClientRecipeType());
        this.input = SlotContent.of(input.asItem());
        this.failure = SlotContent.of(failure.asItem());
        this.result = SlotContent.of();
        this.components = components;
    }

    public static ChiselingClientRecipe withResult(Ingredient input, List<List<Component>> components, ItemLike result) {
        return new ChiselingClientRecipe(input, components, result, true);
    }
    public static ChiselingClientRecipe withResult(ItemLike input, List<List<Component>> components, ItemLike result) {
        return new ChiselingClientRecipe(input, components, result, true);
    }
    public static ChiselingClientRecipe withFailure(Ingredient input, List<List<Component>> components, ItemLike failure) {
        return new ChiselingClientRecipe(input, components, failure, 1);
    }
    public static ChiselingClientRecipe withFailure(ItemLike input, List<List<Component>> components, ItemLike failure) {
        return new ChiselingClientRecipe(input, components, failure, 1);
    }

    public static List<List<Component>> emptyTriList() {
        return List.of(List.of(), List.of(), List.of());
    }

    @Override
    public void bindSlots(RecipeViewMenu.SlotFillContext slotFillContext) {
        slotFillContext.bindSlot(0, this.input);
        slotFillContext.bindOptionalSlot(1, this.result, RecipeViewMenu.OptionalSlotRenderer.DEFAULT);
        slotFillContext.bindOptionalSlot(2, this.failure, RecipeViewMenu.OptionalSlotRenderer.DEFAULT);

        if (!this.result.isEmpty())
            slotFillContext.addAdditionalStackModifier(1, (stack, tooltip) -> {
                tooltip.addAll(components.get(1));
            });
        if (!this.failure.isEmpty())
            slotFillContext.addAdditionalStackModifier(2, (stack, tooltip) -> {
                tooltip.addAll(components.get(2));
            });

    }

    @Override
    public void renderRecipe(RecipeScreenContext context) {
        super.renderRecipe(context);
        if (isTouchingQuestingMarkThing(context, 30, 6)) {
            renderTooltip(context, components.getFirst());
        }
        if (this.result.isEmpty())
            if (isTouchingQuestingMarkThing(context, 30, 59))
                renderTooltip(context, components.get(1));

        if (this.failure.isEmpty())
            if (isTouchingQuestingMarkThing(context, 56, 32))
                renderTooltip(context, components.get(2));

    }

    private void renderTooltip(RecipeScreenContext context, List<Component> component) {
        context.guiGraphics().setTooltipForNextFrame(Minecraft.getInstance().font, component, Optional.empty(), context.mouseX(), context.mouseY());
    }

    private boolean isTouchingQuestingMarkThing(RecipeScreenContext context, int x, int y) {
        int mouseX = context.mouseX();
        int mouseY = context.mouseY();
       return mouseX > x && mouseX < y + 12 && mouseY < y + 16 && mouseY > y;
    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of(this.input, this.failure);
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of(this.result);
    }
}
