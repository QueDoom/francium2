package net.quedoom.francium.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayerGameMode;
import net.quedoom.francium.block.InteractionalShifterBlock;
import net.quedoom.francium.util.InteractionShift;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Environment(EnvType.CLIENT)
@Mixin(MultiPlayerGameMode.class)
public abstract class ShiftBlockBreakInteractionClientMixin {
    @Shadow @Final private Minecraft minecraft;

    @ModifyVariable(method = "startDestroyBlock", at = @At("HEAD"), argsOnly = true)
    private BlockPos francium$startPos(BlockPos pos) {
        return InteractionShift.resolve(minecraft.level, pos);
    }

    @ModifyVariable(method = "continueDestroyBlock", at = @At("HEAD"), argsOnly = true)
    private BlockPos francium$continuePos(BlockPos pos) {
        return InteractionShift.resolve(minecraft.level, pos);
    }

    @ModifyVariable(method = "destroyBlock", at = @At("HEAD"), argsOnly = true)
    private BlockPos francium$destroyPos(BlockPos pos) {
        return InteractionShift.resolve(minecraft.level, pos);
    }
}