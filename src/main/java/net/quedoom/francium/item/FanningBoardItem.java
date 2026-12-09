package net.quedoom.francium.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.block.StokedCampfireBlock;
import net.quedoom.francium.block.entity.StokedCampfireBlockEntity;
import net.quedoom.francium.init.ModBlocks;

public class FanningBoardItem extends Item {
    public FanningBoardItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof CampfireBlock && state.getValue(CampfireBlock.LIT)) {
            if (level.getRandom().nextFloat() < 0.05f) {
                Direction facing = state.getValue(CampfireBlock.FACING);
                level.setBlockAndUpdate(pos, ModBlocks.STOKED_CAMPFIRE.defaultBlockState().setValue(CampfireBlock.LIT, true).setValue(CampfireBlock.FACING, facing).setValue(StokedCampfireBlock.SHORT, !level.getBlockState(pos.above()).isAir()));
            }
            return InteractionResult.SUCCESS;
        }
        if (level.getBlockEntity(pos) instanceof StokedCampfireBlockEntity campfire) {
            campfire.addTime(10);
            return InteractionResult.SUCCESS;
        }
        return super.useOn(context);
    }
}
