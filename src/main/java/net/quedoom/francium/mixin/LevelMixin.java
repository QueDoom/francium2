package net.quedoom.francium.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.quedoom.francium.util.InteractionalShift;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Debug(export = true)
@Mixin(Level.class)
public class LevelMixin {
    @ModifyVariable(method = "getBlockState", at = @At("HEAD"), argsOnly = true, name = "pos")
    private BlockPos redirectGetState(BlockPos pos) {
        return InteractionalShift.resolve((Level) (Object) this, pos);
    }

    @ModifyVariable(method = "getBlockEntity", at = @At("HEAD"), argsOnly = true, name = "pos")
    private BlockPos redirectGetBE(BlockPos pos) {
        return InteractionalShift.resolve((Level) (Object) this, pos);
    }
}
