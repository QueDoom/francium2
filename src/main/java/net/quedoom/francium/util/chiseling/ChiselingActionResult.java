package net.quedoom.francium.util.chiseling;

import net.minecraft.world.item.ItemStack;

import java.util.*;

public class ChiselingActionResult {
    /**
     * particle(p): should the chisel spawn input break particles?
     * destroy(d): should the input be destroyed by the chisel? (basically you would destroy it in the class)
     * hurt(h): should the chisel take damage?
     * drop(r): should the input drop anything?
     * dropcustom(c): should it drop the custom drop?
     */
    private final Map<RemoveActionType, Boolean> basicValues = new HashMap<>();
    public final List<ItemStack> customDrops;
    public final Offset offset;
    private boolean fail;

    public ChiselingActionResult(ItemStack... customDrop) {
        this.offset = new Offset();
        this.customDrops = new ArrayList<>(Arrays.asList(customDrop));
        this.fail = false;
    }

    public ChiselingActionResult(List<ItemStack> customDrop) {
        this.offset = new Offset();
        this.customDrops = new ArrayList<>(customDrop);
        this.fail = false;
    }

    public ChiselingActionResult(Offset offset) {
        this.offset = offset;
        this.customDrops = new ArrayList<>();
        this.fail = false;
    }

    public static ChiselingActionResult of(ItemStack... customDrop) {
        List<ItemStack> list = new ArrayList<>();
        for (ItemStack stack : customDrop) {
            if (!stack.isEmpty()) list.add(stack);
        }
        return new ChiselingActionResult(list);
    }

    public ChiselingActionResult apply(ChiselingActionResult actionResult) {
        for (RemoveActionType type : RemoveActionType.values()) {
            if (actionResult.basicValues.containsKey(type))
                if (!actionResult.basicValues.get(type)) this.basicValues.put(type, false);
        }
        float x = this.offset.x;
        float y = this.offset.y;
        float z = this.offset.z;
        this.offset.setX(x + actionResult.offset.x).setY(y + actionResult.offset.y).setZ(z + actionResult.offset.z);
        this.customDrops.addAll(actionResult.customDrops.stream().filter(stack -> !stack.isEmpty()).toList());
        return this;
    }

    public ChiselingActionResult add(RemoveActionType type, boolean value) {
        this.basicValues.put(type, value);
        return this;
    }

    public boolean shouldFail() {
        return this.fail;
    }

    public ChiselingActionResult fail(boolean value) {
        this.fail = value;
        return this;
    }

    public ChiselingActionResult fail() {
        return fail(false);
    }

    public boolean get(RemoveActionType type) {
        return basicValues.getOrDefault(type, true);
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

    public ChiselingActionResult particle(boolean value) {
        return add(RemoveActionType.PARTICLES, value);
    }

    public ChiselingActionResult particle() {
        return add(RemoveActionType.PARTICLES, false);
    }

    public boolean getParticle() {
        return get(RemoveActionType.PARTICLES);
    }

    public ChiselingActionResult sound(boolean value) {
        return add(RemoveActionType.SOUND, value);
    }

    public ChiselingActionResult sound() {
        return add(RemoveActionType.SOUND, false);
    }

    public boolean getSound() {
        return get(RemoveActionType.SOUND);
    }

    public ChiselingActionResult destroy(boolean value) {
        return add(RemoveActionType.DESTROY_BLOCK, value);
    }

    public ChiselingActionResult destroy() {
        return add(RemoveActionType.DESTROY_BLOCK, false);
    }

    public boolean getDestroy() {
        return get(RemoveActionType.DESTROY_BLOCK);
    }

    public ChiselingActionResult hurt(boolean value) {
        return add(RemoveActionType.HURT_CHISEL, value);
    }

    public ChiselingActionResult hurt() {
        return add(RemoveActionType.HURT_CHISEL, false);
    }

    public boolean getHurt() {
        return get(RemoveActionType.HURT_CHISEL);
    }

    public ChiselingActionResult drop(boolean value) {
        return add(RemoveActionType.DROP_ITEM, value);
    }

    public ChiselingActionResult drop() {
        return add(RemoveActionType.DROP_ITEM, false);
    }

    public boolean getDrop() {
        return get(RemoveActionType.DROP_ITEM);
    }

    public ChiselingActionResult dropCustom(boolean value) {
        return add(RemoveActionType.DROP_CUSTOM_ITEMS, value);
    }

    public ChiselingActionResult dropCustom() {
        return add(RemoveActionType.DROP_CUSTOM_ITEMS, false);
    }

    public boolean getCustomDrops() {
        return get(RemoveActionType.DROP_CUSTOM_ITEMS);
    }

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
