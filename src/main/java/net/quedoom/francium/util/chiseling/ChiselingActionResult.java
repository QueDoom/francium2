package net.quedoom.francium.util.chiseling;

import net.minecraft.world.item.ItemStack;

import java.util.*;

public class ChiselingActionResult {
    public static final ChiselingActionResult EMPTY = new ChiselingActionResult();

    /**
     * particle(p): should the chisel spawn block break particles?
     * destroy(d): should the block be destroyed by the chisel? (basically you would destroy it in the class)
     * hurt(h): should the chisel take damage?
     * drop(r): should the block drop anything?
     * dropcustom(c): should it drop the custom drop?
     */
    private final Map<String, Boolean> basicValues = new HashMap<>();
    private final List<ItemStack> customDrop;

    public ChiselingActionResult(ItemStack... customDrop) {
        this.customDrop = Arrays.asList(customDrop);
    }
    public ChiselingActionResult(List<ItemStack> customDrop) {
        this.customDrop = customDrop;
    }

    public static ChiselingActionResult of(ItemStack... customDrop) {
        List<ItemStack> list = new ArrayList<>();
        for (ItemStack stack : customDrop) {
            if (!stack.isEmpty()) list.add(stack);
        }
        return new ChiselingActionResult(list);
    }

    public String unshorten(String shortened) {
        return switch (shortened) {
            case "p" -> "particle";
            case "d" -> "destroy";
            case "h" -> "hurt";
            case "r" -> "drop";
            case "c" -> "dropcustom";
            default -> "";
        };
    }

    public String unshorten(char shortened) {
        return switch (shortened) {
            case 'p' -> "particle";
            case 'd' -> "destroy";
            case 'h' -> "hurt";
            case 'r' -> "drop";
            case 'c' -> "dropcustom";
            default -> "";
        };
    }

    public ChiselingActionResult add(String name, boolean value) {
        String unshort = unshorten(name);
        if (name.length() == 1 && unshort.length() > 1) {
            this.basicValues.put(unshort, value);
        } else {
            this.basicValues.put(name, value);
        }
        return this;
    }

    public ChiselingActionResult particle(boolean value) { return add("particle", value); }
    public ChiselingActionResult particle() { return add("particle", false); }

    public ChiselingActionResult destroy(boolean value) { return add("destroy", value); }
    public ChiselingActionResult destroy() { return add("destroy", false); }

    public ChiselingActionResult hurt(boolean value) { return add("hurt", value); }
    public ChiselingActionResult hurt() { return add("hurt", false); }

    public ChiselingActionResult drop(boolean value) { return add("drop", value); }
    public ChiselingActionResult drop() { return add("drop", false); }

    public ChiselingActionResult dropcustom(boolean value) { return add("dropcustom", value); }
    public ChiselingActionResult dropcustom() { return add("dropcustom", false); }


}
