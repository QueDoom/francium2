package net.quedoom.francium.util.chiseling;

import net.minecraft.world.item.ItemStack;

import java.util.*;

public class ChiselingActionResult {
    /**
     * particle(p): should the chisel spawn block break particles?
     * destroy(d): should the block be destroyed by the chisel? (basically you would destroy it in the class)
     * hurt(h): should the chisel take damage?
     * drop(r): should the block drop anything?
     * dropcustom(c): should it drop the custom drop?
     */
    private final Map<String, Boolean> basicValues = new HashMap<>();
    public final List<ItemStack> customDrops;
    public final Offset offset;

    public ChiselingActionResult(ItemStack... customDrop) {
        this.offset = new Offset();
        this.customDrops = Arrays.asList(customDrop);
    }
    public ChiselingActionResult(List<ItemStack> customDrop) {
        this.offset = new Offset();
        this.customDrops = customDrop;
    }
    public ChiselingActionResult(Offset offset) {
        this.offset = offset;
        this.customDrops = List.of();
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

    public String[] values() {
        return new String[]{"particle", "destroy", "hurt", "drop", "dropcustom"};
    }

    public ChiselingActionResult apply(ChiselingActionResult actionResult) {
        for (String name : values()) {
            if (actionResult.basicValues.containsKey(name))
                if (!actionResult.basicValues.get(name)) this.basicValues.put(name, false);
        }
        float x = this.offset.x;
        float y = this.offset.y;
        float z = this.offset.z;
        this.offset.setX(x + actionResult.offset.x).setY(y + actionResult.offset.y).setZ(z + actionResult.offset.z);
        this.customDrops.addAll(actionResult.customDrops.stream().filter(stack -> !stack.isEmpty()).toList());
        return this;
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

    public boolean get(String name) {
        String key = name.length() == 1 ? unshorten(name) : name;
        return basicValues.getOrDefault(key, true);
    }

    public ChiselingActionResult setXOffset(float x) {
        return offset.setX(this, x);
    }

    public ChiselingActionResult setYOffset(float y) {
        return offset.setY(this, y);
    }

    public ChiselingActionResult setZOffset(float z) {
        return offset.setZ(this, z);
    }

    public ChiselingActionResult particle(boolean value) { return add("particle", value); }
    public ChiselingActionResult particle() { return add("particle", false); }
    public boolean getParticle() { return get("p"); }

    public ChiselingActionResult destroy(boolean value) { return add("destroy", value); }
    public ChiselingActionResult destroy() { return add("destroy", false); }
    public boolean getDestroy() { return get("d"); }

    public ChiselingActionResult hurt(boolean value) { return add("hurt", value); }
    public ChiselingActionResult hurt() { return add("hurt", false); }
    public boolean getHurt() { return get("h"); }

    public ChiselingActionResult drop(boolean value) { return add("drop", value); }
    public ChiselingActionResult drop() { return add("drop", false); }
    public boolean getDrop() { return get("r"); }

    public ChiselingActionResult dropcustom(boolean value) { return add("dropcustom", value); }
    public ChiselingActionResult dropcustom() { return add("dropcustom", false); }
    public boolean getCustomDrops() { return get("c"); }

    public static final class Offset {
        public float x = 0, y = 0, z = 0;

        public Offset() {
        }

        public Offset setX(float x) {
            this.x = x;
            return this;
        }

        public Offset setY(float y) {
            this.y = y;
            return this;
        }

        public Offset setZ(float z) {
            this.z = z;
            return this;
        }

        private ChiselingActionResult setX(ChiselingActionResult result, float x) {
            this.x = x;
            return result;
        }

        private ChiselingActionResult setY(ChiselingActionResult result, float y) {
            this.y = y;
            return result;
        }

        private ChiselingActionResult setZ(ChiselingActionResult result, float z) {
            this.z = z;
            return result;
        }

        public ChiselingActionResult toResult() {
            return new ChiselingActionResult(this);
        }
    }

}
