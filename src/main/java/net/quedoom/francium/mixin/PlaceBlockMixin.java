package net.quedoom.francium.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.block.entity.MEGAMixerAdditivesBlockEntity;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.init.ModTags;
import net.quedoom.francium.util.mega_mixing.MEGAMixingUtils;
import net.quedoom.francium.util.mega_mixing.MEGASustenance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockBehaviour.class)
public class PlaceBlockMixin {
    @Inject(method = "onPlace", at = @At("HEAD"))
    private void placeSlime(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston, CallbackInfo ci) {
        if (level.isClientSide()) return;
        if (!MEGAMixingUtils.isSustenance(level, state)) return;
        if (!MEGAMixingUtils.isFormed(level, pos.below())) return;

        BlockPos center = pos.below();
        BlockPos bottomCorner = pos.below(2).north().west();

        MEGASustenance sustenance = MEGAMixingUtils.sustenanceFromWorld(level, center);

        BlockState ghost = ModBlocks.MEGA_MIXER_GHOST.defaultBlockState();
        for (int x = 0; x < 3; x++)
            for (int y = 0; y < 3; y++)
                for (int z = 0; z < 3; z++) {
                    if (x == 1 && y == 1 && z == 1) continue;
                    level.setBlockAndUpdate(bottomCorner.south(z).above(y).east(x), ghost);
                }

        if (level.getBlockEntity(center) instanceof MEGAMixerAdditivesBlockEntity be) {
            be.turnToCenter(sustenance);
        }
    }
}
