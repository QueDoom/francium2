package net.quedoom.francium.block.menu;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.quedoom.francium.block.entity.PotCampfireBlockEntity;
import net.quedoom.francium.init.ModMenuTypes;
import net.quedoom.francium.util.soup.Soup;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class PotCookingMenu extends AbstractContainerMenu {
    private static final int POT_COLUMNS = 3, POT_ROWS = 2;
    private static final int POT_X = 30, POT_Y = 17;

    private final PotCampfireBlockEntity entity;

    public PotCookingMenu(int containerId, Inventory inventory) {
        this(containerId, inventory, null);
    }

    public PotCookingMenu(int containerId, Inventory inventory, PotCampfireBlockEntity entity) {
        super(ModMenuTypes.POT_COOKING, containerId);
        this.entity = entity;

        for (int row = 0; row < POT_ROWS; row++) {
            for (int column = 0; column < POT_COLUMNS; column++) {
                this.addSlot(new Slot(entity, column + row * POT_COLUMNS,
                        POT_X + column * 18, POT_Y + row * 18));
            }
        }

        this.addStandardInventorySlots(inventory, 8, 84);
    }

    @Override
    public ItemStack quickMoveStack(Player player, int slotIndex) {
        Slot slot = this.slots.get(slotIndex);
        if (!slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();
        int potSlots = POT_COLUMNS * POT_ROWS;

        if (slotIndex < potSlots) {
            if (!this.moveItemStackTo(stack, potSlots, this.slots.size(), true)) return ItemStack.EMPTY;
        } else {
            if (!this.moveItemStackTo(stack, 0, potSlots, false)) return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }

        if (stack.getCount() == original.getCount()) return ItemStack.EMPTY;
        slot.onTake(player, stack);
        return original;
    }

    @Override
    public boolean stillValid(Player player) {
        return this.entity.stillValid(player);
    }

    public List<Soup> getSoups() {
        return this.entity.getSoups();
    }
}