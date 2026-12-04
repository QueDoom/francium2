package net.quedoom.francium.api.rrv.recipe;

import cc.cassian.rrv.api.client.RecipeScreenContext;
import cc.cassian.rrv.api.recipe.ReliableClientRecipeType;
import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.rrv.recipe.type.CasingCraftingClientRecipeType;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransfer;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransferOLD;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class CasingCraftingClientRecipe extends ReliableClientRecipeWithoutTransferOLD {
    private final SlotContent startCasing, firstItem, secondItem, thirdItem, fourthItem, resultCasing;

    public CasingCraftingClientRecipe(Block startCasing, Item firstItem, @Nullable Item secondItem, @Nullable Item thirdItem, @Nullable Item fourthItem, Block resultCasing) {
        this.startCasing = SlotContent.of(startCasing);
        this.firstItem = SlotContent.of(firstItem);
        this.secondItem = SlotContent.of(secondItem);
        this.thirdItem = SlotContent.of(thirdItem);
        this.fourthItem = SlotContent.of(fourthItem);
        this.resultCasing = SlotContent.of(resultCasing);
    }

    @Override
    protected ReliableClientRecipeType zeType() {
        return CasingCraftingClientRecipeType.INSTANCE;
    }

    @Override
    public Identifier identifier() {
        return Francium.of("casing_crafting");
    }

    @Override
    public void addSlots(SlotPlacementDefinition builder) {
        builder.addItemSlot(this.startCasing, 4, 14);
        builder.addItemSlot(this.firstItem, 37, 14);
        var secondSlot = builder.addItemSlot(this.secondItem, 55, 14);
        var thirdSlot = builder.addItemSlot(this.thirdItem, 73, 14);
        var fourthSlot = builder.addItemSlot(this.fourthItem, 91, 14);
        builder.addItemSlot(this.resultCasing, 130, 14);

        secondSlot.bindOptionalSlot(RecipeViewMenu.OptionalSlotRenderer.DEFAULT);
        thirdSlot.bindOptionalSlot(RecipeViewMenu.OptionalSlotRenderer.DEFAULT);
        fourthSlot.bindOptionalSlot(RecipeViewMenu.OptionalSlotRenderer.DEFAULT);
    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of(this.startCasing, this.firstItem, this.secondItem, this.thirdItem, this.fourthItem);
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of(this.resultCasing);
    }

    @Override
    public void renderRecipe(RecipeScreenContext context) {
        context.guiGraphics().text(Minecraft.getInstance().font, Francium.translatable("rrv", "use_in_order"), 3, 3,-16777216, false);
    }
}
