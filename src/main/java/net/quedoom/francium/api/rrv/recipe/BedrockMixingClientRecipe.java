package net.quedoom.francium.api.rrv.recipe;

import cc.cassian.rrv.api.client.RecipeScreenContext;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.rrv.recipe.type.BedrockMixingClientRecipeType;
import net.quedoom.francium.api.rrv.recipe.type.ObsidianMixingClientRecipeType;
import net.quedoom.francium.recipe.ObsidianMixerRecipe;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransfer;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransferOLD;

import java.util.List;

public class BedrockMixingClientRecipe extends ReliableClientRecipeWithoutTransferOLD {
    private final SlotContent firstItem, secondItem, thirdItem, fourthItem, result;
    private final int time;

    public BedrockMixingClientRecipe(Ingredient firstItem, Ingredient secondItem, Ingredient thirdItem, Ingredient fourthItem, int time, ItemStackTemplate result) {
        this.firstItem = SlotContent.of(firstItem);
        this.secondItem = SlotContent.of(secondItem);
        this.thirdItem = SlotContent.of(thirdItem);
        this.fourthItem = SlotContent.of(fourthItem);
        this.time = time;
        this.result = SlotContent.of(result);
    }

    @Override
    protected ReliableClientRecipeType zeType() {
        return BedrockMixingClientRecipeType.INSTANCE;
    }

    @Override
    public Identifier identifier() {
        return Francium.of(ObsidianMixerRecipe.Type.ID);
    }

    @Override
    public void addSlots(SlotPlacementDefinition builder) {
        builder.addItemSlot(this.firstItem, 10, 29);
        builder.addItemSlot(this.secondItem, 28, 29);
        builder.addItemSlot(this.thirdItem, 10, 47);
        builder.addItemSlot(this.fourthItem, 28, 47);
        builder.addItemSlot(this.result, 60, 38);
    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of(this.firstItem, this.secondItem, this.thirdItem, this.fourthItem);
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of(this.result);
    }

    @Override
    public void renderRecipe(RecipeScreenContext context) {
        context.guiGraphics().text(Minecraft.getInstance().font,
                Component.translatable("rrv.francium_2.mixing.time", (int) (this.time * 0.05)),
                6, 77, -16777216, false);
    }
}
