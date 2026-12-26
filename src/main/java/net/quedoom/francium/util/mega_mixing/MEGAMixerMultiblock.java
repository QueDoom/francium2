package net.quedoom.francium.util.mega_mixing;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.block.entity.MEGAMixerAdditivesBlockEntity;
import net.quedoom.francium.datagen.ModGoos;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.util.multiblock.Multiblock;
import net.quedoom.francium.util.multiblock.MultiblockPattern;

import java.util.HashMap;
import java.util.Map;

public class MEGAMixerMultiblock extends Multiblock {
    public static final MEGAMixerMultiblock INSTANCE =
            new MEGAMixerMultiblock(Blocks.OAK_PLANKS.defaultBlockState());

    private static final int LEG_HEIGHT = 1;

    private static final MultiblockPattern.Rule SUSTENANCE = new MultiblockPattern.Rule(
            (level, state) -> ModGoos.fromBlock(level, state.getBlock()).isPresent(), null);

    private final MultiblockPattern.Rule wood;

    public MEGAMixerMultiblock(BlockState planks) {
        this.wood = new MultiblockPattern.Rule((_, state) -> state.is(BlockTags.PLANKS), planks);
    }

    public boolean isWoodFormed(Level level, BlockPos center) {
        return isFormed(level, center, wood);
    }

    public boolean isSustenanceFormed(Level level, BlockPos center) {
        return isFormed(level, center, SUSTENANCE);
    }

    @Override
    protected void define(MultiblockPattern pattern) {
        // Sustenance: 3x3x3 without the center and the block above it
        pattern.box(new BlockPos(-1, -1, -1), new BlockPos(1, 1, 1),
                p -> !(p.getX() == 0 && p.getZ() == 0 && p.getY() >= 0), SUSTENANCE);

        // Floor
        pattern.box(new BlockPos(-2, -2, -2), new BlockPos(2, -2, 2), _ -> true, wood);
        // Walls
        pattern.box(new BlockPos(-2, -1, -2), new BlockPos(2, 2, 2),
                p -> Math.abs(p.getX()) == 2 || Math.abs(p.getZ()) == 2, wood);
        // Legs
        pattern.box(new BlockPos(-2, -2 - LEG_HEIGHT, -2), new BlockPos(2, -3, 2),
                p -> Math.abs(p.getX()) == 2 && Math.abs(p.getZ()) == 2, wood);
    }

    @Override
    protected boolean onStart(Level level, BlockPos center) {
        if (level.getBlockState(center).is(ModBlocks.MEGA_MIXER_CENTER)) return false;

        MEGASustenance sustenance = readSustenance(level, center);
        if (!sustenance.hasGoo()) return false;

        if (level.getBlockState(center).isAir()) {
            level.setBlockAndUpdate(center, ModBlocks.MEGA_MIXER_ADDITIVES.defaultBlockState());
        }
        if (!(level.getBlockEntity(center) instanceof MEGAMixerAdditivesBlockEntity additives)) return false;

        BlockState ghost = ModBlocks.MEGA_MIXER_GHOST.defaultBlockState();
        for (BlockPos pos : BlockPos.betweenClosed(center.offset(-1, -1, -1), center.offset(1, 1, 1))) {
            if (!pos.equals(center)) level.setBlock(pos, ghost, Block.UPDATE_CLIENTS);
        }

        additives.turnToCenter(sustenance);
        return true;
    }

    @Override
    protected int centerFromBottom() {
        return 3;
    }

    public static MEGASustenance readSustenance(Level level, BlockPos center) {
        if (level.isClientSide()) return new MEGASustenance();

        Map<Block, MEGAGoo> byBlock = new HashMap<>();
        ModGoos.getRegistry(level).forEach(goo -> byBlock.putIfAbsent(goo.block(), goo));

        MEGASustenance result = new MEGASustenance();
        for (int x = 0; x < 3; x++)
            for (int y = 0; y < 3; y++)
                for (int z = 0; z < 3; z++) {
                    if (x == 1 && y == 1 && z == 1) continue;
                    Block block = level.getBlockState(center.offset(x - 1, y - 1, z - 1)).getBlock();
                    result.set(byBlock.getOrDefault(block, MEGAGoo.EMPTY), x, y, z);
                }
        return result;
    }
}