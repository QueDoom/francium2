package net.quedoom.francium.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.minecraft.world.phys.BlockHitResult;
import net.quedoom.francium.util.InteractionShift;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ServerPlayerGameMode.class)
public abstract class ShiftUseInteractionMixin {
    @Shadow
    protected ServerLevel level;

    @ModifyVariable(method = "useItemOn", at = @At("HEAD"), argsOnly = true)
    private BlockHitResult francium$redirectUse(BlockHitResult hit) {
        return InteractionShift.resolve(this.level, hit);
    }
}