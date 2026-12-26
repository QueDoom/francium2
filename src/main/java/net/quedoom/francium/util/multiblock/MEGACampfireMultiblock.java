package net.quedoom.francium.util.multiblock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModTags;

public class MEGACampfireMultiblock extends Multiblock {
    public static final MEGACampfireMultiblock INSTANCE = new MEGACampfireMultiblock(
            Blocks.OAK_LOG.defaultBlockState()
    );

    private final MultiblockPattern.Rule logs;
    public MEGACampfireMultiblock(BlockState state) {
        this.logs = new MultiblockPattern.Rule((_, blockState) -> blockState.is(BlockTags.LOGS_THAT_BURN), state);
    }

    @Override
    protected void define(MultiblockPattern pattern) {
        pattern.row(1, 0, Direction.NORTH, logs)
        .row(-1, 0, Direction.NORTH, logs)
        .row(1, 1, Direction.EAST, logs)
        .row(-1, 1, Direction.EAST, logs)
        .add(0, 0, 0, new MultiblockPattern.Rule((_, state) -> state.is(ModTags.Blocks.MEGA_CAMPFIRE_COALS), Blocks.COAL_BLOCK.defaultBlockState()))
        .add(0, 1, 0, new MultiblockPattern.Rule((_, state) -> state.is(ModTags.Blocks.MEGA_CAMPFIRE_FIRES), null));
    }

    @Override
    protected boolean onStart(Level level, BlockPos center) {
        Francium.LOGGER.info("Started!");
        return false;
    }

    public static void litFire(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos().relative(context.getClickedFace());
        if (!level.getBlockState(pos.below()).is(ModTags.Blocks.MEGA_CAMPFIRE_COALS)) return;
        if (INSTANCE.isFormed(level, pos.below(), INSTANCE.findFacing(level, pos.below()).orElse(Direction.NORTH))) {
            INSTANCE.start(level, pos.below());
        }
    }

    @Override
    protected int centerFromBottom() {
        return 0;
    }
}
