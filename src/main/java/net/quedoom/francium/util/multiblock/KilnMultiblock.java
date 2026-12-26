package net.quedoom.francium.util.multiblock;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModTags;

public class KilnMultiblock extends Multiblock {
    public static final KilnMultiblock INSTANCE = new KilnMultiblock();

    private static final MultiblockPattern.Rule BRICKS = new MultiblockPattern.Rule((_, state) -> state.is(ModTags.Blocks.KILN_BLOCKS), Blocks.BRICKS.defaultBlockState());

    @Override
    protected void define(MultiblockPattern pattern) {
        pattern.box(new BlockPos(-1, -1, -1), new BlockPos(1, 1, 1),
                p -> !(p.equals(BlockPos.ZERO) || p.equals(new BlockPos(0, 0, -1))), BRICKS);
    }

    @Override
    protected boolean onStart(Level level, BlockPos center) {
        Francium.LOGGER.info("Started");
        return false;
    }

    @Override
    protected int centerFromBottom() {
        return 2;
    }
}
