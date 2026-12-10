package net.quedoom.francium.api.rrv.recipe;

import cc.cassian.rrv.api.client.RecipeScreenContext;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.rrv.recipe.type.BrickOvenClientRecipeType;
import net.quedoom.francium.api.rrv.util.InvisibleSlotRenderer;
import net.quedoom.francium.recipe.BrickOvenRecipe;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransfer;

import java.util.List;

public class BrickOvenClientRecipe extends ReliableClientRecipeWithoutTransfer {
    private final SlotContent input, result;
    private final int cookingTime;

    public BrickOvenClientRecipe(Ingredient item, int cookingTime, ItemStackTemplate result) {
        super(
                Francium.of(BrickOvenRecipe.Type.ID),
                new BrickOvenClientRecipeType()
        );
        this.input = SlotContent.of(item);
        this.result = SlotContent.of(result);
        this.cookingTime = cookingTime;
    }

    @Override
    public void addSlots(SlotPlacementDefinition builder) {
        //super.addSlots(builder);
        var input = builder.addItemSlot(this.input, 14, 15);
        builder.addItemSlot(this.result, 66, 14);

        input.bindOptionalSlot(new InvisibleSlotRenderer());
    }

    @Override
    public void renderRecipe(RecipeScreenContext context) {
        super.renderRecipe(context);
        context.guiGraphics().text(
                Minecraft.getInstance().font,
                Component.translatable(Francium.translationString("rrv", BrickOvenRecipe.Type.ID, "cookingTime"), this.cookingTime / 20),
                38, 48, -16777216, false);
    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of(this.input);
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of(this.result);
    }
}
