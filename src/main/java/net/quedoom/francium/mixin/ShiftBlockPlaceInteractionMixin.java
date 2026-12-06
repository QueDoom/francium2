package net.quedoom.francium.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.storage.WritableLevelData;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.quedoom.francium.block.InteractionalShifterBlock;
import net.quedoom.francium.util.InteractionShift;
import net.quedoom.francium.util.ShiftedPlaceContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(BlockItem.class)
public abstract class ShiftBlockPlaceInteractionMixin {
    @ModifyArg(
            method = "useOn",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/BlockItem;place(Lnet/minecraft/world/item/context/BlockPlaceContext;)Lnet/minecraft/world/InteractionResult;"
            ),
            index = 0
    )
    private BlockPlaceContext francium$redirectPlace(BlockPlaceContext context) {
        BlockHitResult hit = context.getHitResult();
        BlockHitResult newHit = InteractionShift.resolve(context.getLevel(), hit);
        if (newHit != hit) {
            return new BlockPlaceContext(new UseOnContext(
                    context.getLevel(), context.getPlayer(), context.getHand(), context.getItemInHand(), newHit));
        }

        BlockPos target = context.getClickedPos();
        BlockPos resolved = InteractionShift.resolve(context.getLevel(), target);
        if (!resolved.equals(target)) {
            return new ShiftedPlaceContext(context, resolved);
        }
        return context;
    }
}