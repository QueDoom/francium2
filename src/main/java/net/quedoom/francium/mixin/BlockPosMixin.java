package net.quedoom.francium.mixin;

import net.minecraft.core.BlockPos;
import net.quedoom.francium.util.InteractionalShift;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(BlockPos.class)
public class BlockPosMixin {
    @ModifyArgs(
            method = "<init>(III)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/core/Vec3i;<init>(III)V")
    )
    private static void redirectCoords(Args args) {
        if (!InteractionalShift.active()) return;

        int x = args.get(0), y = args.get(1), z = args.get(2);
        long key = BlockPos.asLong(x, y, z);
        long to = InteractionalShift.lookup(key);
        if (to != key) {
            args.set(0, BlockPos.getX(to));
            args.set(1, BlockPos.getY(to));
            args.set(2, BlockPos.getZ(to));
        }
    }
}