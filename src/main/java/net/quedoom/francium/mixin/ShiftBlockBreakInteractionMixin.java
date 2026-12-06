package net.quedoom.francium.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.quedoom.francium.block.InteractionalShifterBlock;
import net.quedoom.francium.util.InteractionShift;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ServerPlayerGameMode.class)
public abstract class ShiftBlockBreakInteractionMixin {
    @Shadow
    protected ServerLevel level;

    @ModifyVariable(method = "handleBlockBreakAction", at = @At("HEAD"), argsOnly = true)
    private BlockPos francium$redirectBreakPos(BlockPos pos) {
        return InteractionShift.resolve(this.level, pos);
    }
}