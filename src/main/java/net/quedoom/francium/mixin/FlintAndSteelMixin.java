package net.quedoom.francium.mixin;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.FlintAndSteelItem;
import net.minecraft.world.item.context.UseOnContext;
import net.quedoom.francium.util.multiblock.MEGACampfireMultiblock;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Debug(export = true)
@Mixin(FlintAndSteelItem.class)
public class FlintAndSteelMixin {
//    @ModifyExpressionValue(
//            method = "useOn",
//            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/CampfireBlock;canLight(Lnet/minecraft/world/level/block/state/BlockState;)Z")
//    )
//
//    private boolean supaCampa(boolean original) {
//        BlockPos pos = context.getClickedPos();
//        BlockState result = context.getLevel().getBlockState(pos);
//        return original;
//    }

    @Inject(
            method = "useOn",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/Level;gameEvent(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/Holder;Lnet/minecraft/core/BlockPos;)V",
                    ordinal = -1,
                    shift = At.Shift.AFTER
            )
    )
    private void MEGACampfire(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir) {
        MEGACampfireMultiblock.litFire(context);
    }
}
