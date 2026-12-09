package net.quedoom.francium.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.Francium;
import net.quedoom.francium.block.CampfireLikeBlock;
import net.quedoom.francium.block.StokedCampfireBlock;
import net.quedoom.francium.block.entity.CampfireLikeBlockEntity;
import net.quedoom.francium.init.ModBlockEntities;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.util.Blowable;
import net.quedoom.quet.init.QueTBlock;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Mixin;

@Debug(export = true)
@Mixin(CampfireBlockEntity.class)
public class BlowableCampfireMixin implements Blowable {
    @Override
    public void francium2$blow(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        BlockEntity entity = level.getBlockEntity(pos);
        if (entity instanceof CampfireBlockEntity campfireBlockEntity && state.getValue(CampfireBlock.LIT)) {
            Direction facing = state.getValue(CampfireBlock.FACING);
            level.removeBlockEntity(pos);
            level.setBlockAndUpdate(pos, ModBlocks.STOKED_CAMPFIRE.defaultBlockState()
                    .setValue(CampfireBlock.FACING, facing)
                    .setValue(StokedCampfireBlock.LIT, true)
                    .setValue(StokedCampfireBlock.SHORT, !level.getBlockState(pos.above()).isAir()));
            if (level.getBlockEntity(pos) instanceof CampfireLikeBlockEntity campfireLikeBlockEntity) {
                campfireLikeBlockEntity.load(campfireBlockEntity);
                campfireBlockEntity.setChanged();
            }
            QueTBlock.setChanged(level, pos, state);
        }
    }
}
