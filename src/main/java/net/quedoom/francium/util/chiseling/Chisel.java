package net.quedoom.francium.util.chiseling;

import net.minecraft.world.item.crafting.Ingredient;
import net.quedoom.francium.init.ModItems;
import net.quedoom.francium.util.Representable;
import org.jspecify.annotations.NonNull;

public enum Chisel implements Representable<Ingredient> {
    OBSIDIAN(Ingredient.of(ModItems.OBSIDIAN_CHISEL)),
    BEDROCK(Ingredient.of(ModItems.BEDROCK_CHISEL)),
    VOIDSTONE(Ingredient.of(ModItems.VOIDSTONE_CHISEL)),
    CAN_BREAK_ALL(Ingredient.of(ModItems.BEDROCK_CHISEL, ModItems.VOIDSTONE_CHISEL)),
    ALL(Ingredient.of(ModItems.OBSIDIAN_CHISEL, ModItems.BEDROCK_CHISEL, ModItems.VOIDSTONE_CHISEL))
    ;

    final Ingredient item;
    Chisel(Ingredient item) {
        this.item = item;
    }

    @Override
    public @NonNull Ingredient get() {
        return item;
    }
}
