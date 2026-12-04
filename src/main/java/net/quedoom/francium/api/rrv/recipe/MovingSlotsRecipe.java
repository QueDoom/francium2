package net.quedoom.francium.api.rrv.recipe;

import cc.cassian.rrv.api.recipe.SlotPlacementDefinition;
import cc.cassian.rrv.common.recipe.inventory.SlotContent;
import net.minecraft.world.item.crafting.Ingredient;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.rrv.recipe.type.MovingSlotRecipeType;
import net.quedoom.quet.api.rrv.ReliableClientRecipeWithoutTransfer;

import java.util.List;

public class MovingSlotsRecipe extends ReliableClientRecipeWithoutTransfer {
    final SlotContent item;

    public MovingSlotsRecipe(Ingredient item) {
        super(Francium.of("moving_slots"), new MovingSlotRecipeType());
        this.item = SlotContent.of(item);
    }

    @Override
    public void addSlots(SlotPlacementDefinition builder) {
        spinSlot(builder, this.item, 35, 40, 10);
    }

    @Override
    public List<SlotContent> getIngredients() {
        return List.of(this.item);
    }

    @Override
    public List<SlotContent> getResults() {
        return List.of();
    }

    private void spinSlot(SlotPlacementDefinition builder, SlotContent content, int startX, int startY, int radius) {
        double angle = (System.currentTimeMillis() % 2000L) / 2000.0 * Math.PI * 2;

        int x = startX + (int) Math.round(Math.cos(angle) * radius);
        int y = startY + (int) Math.round(Math.sin(angle) * radius);

        builder.addItemSlot(content, x, y);
    }
}