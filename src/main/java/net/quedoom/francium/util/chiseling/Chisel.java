package net.quedoom.francium.util.chiseling;

import net.minecraft.world.item.Item;
import net.quedoom.francium.init.ModItems;
import net.quedoom.francium.item.ChiselItem;
import net.quedoom.francium.util.Representable;
import org.jspecify.annotations.NonNull;

public enum Chisel implements Representable<ChiselItem> {
    OBSIDIAN(ModItems.OBSIDIAN_CHISEL),
    BEDROCK(ModItems.BEDROCK_CHISEL);

    final ChiselItem item;
    Chisel(Item item) {
        this.item = ((ChiselItem) item);
    }

    @Override
    public @NonNull ChiselItem getItem() {
        return (item);
    }
}
