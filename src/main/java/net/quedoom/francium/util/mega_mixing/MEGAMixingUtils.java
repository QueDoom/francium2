package net.quedoom.francium.util.mega_mixing;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.Francium;
import net.quedoom.francium.block.entity.MEGAMixerAdditivesBlockEntity;
import net.quedoom.francium.datagen.ModGoos;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.init.ModRegistries;
import net.quedoom.francium.init.ModTags;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MEGAMixingUtils {
    private static final int LEG_HEIGHT = 1;

    private static BlockPos gooOrigin(BlockPos bottomMiddle) {
        return bottomMiddle.above(LEG_HEIGHT + 1);
    }

    private static List<BlockPos> woodPositions(BlockPos gooOrigin) {
        List<BlockPos> positions = new ArrayList<>();

        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                positions.add(gooOrigin.offset(x, -1, z));

                if (Math.abs(x) == 2 || Math.abs(z) == 2) {
                    for (int y = 0; y <= 3; y++) {
                        positions.add(gooOrigin.offset(x, y, z));
                    }
                }

                if (Math.abs(x) == 2 && Math.abs(z) == 2) {
                    for (int i = 0; i < LEG_HEIGHT; i++) {
                        positions.add(gooOrigin.offset(x, -2 - i, z));
                    }
                }
            }
        }
        return positions;
    }

    public static void placeWoodStructure(Level level, BlockPos bottomMiddle, BlockState planks) {
        for (BlockPos pos : woodPositions(gooOrigin(bottomMiddle))) {
            level.setBlock(pos, planks, Block.UPDATE_ALL);
        }
    }

    public static void placeWoodStructure(Level level, BlockPos bottomMiddle) {
        placeWoodStructure(level, bottomMiddle, Blocks.OAK_PLANKS.defaultBlockState());
    }

    @SuppressWarnings("BooleanMethodIsAlwaysInverted")
    public static boolean isFormed(Level level, BlockPos center) {
        BlockPos origin = center.below();

        // SUSTENANCE
        for (int y = 0; y <= 2; y++) {
            for (int x = -1; x <= 1; x++) {
                for (int z = -1; z <= 1; z++) {
                    if (y > 0 && x == 0 && z == 0) continue;
                    if (!isSustenance(level, level.getBlockState(origin.offset(x, y, z)))) return false;
                }
            }
        }

        // MIXER
        for (BlockPos pos : woodPositions(origin)) {
            if (!level.getBlockState(pos).is(BlockTags.PLANKS)) return false;
        }
        return true;
    }

    public static boolean isSustenance(Level level, BlockState block) {
        final boolean[] is = new boolean[1];
        ModGoos.fromBlock(level, block.getBlock()).ifPresentOrElse((_ -> is[0] = true), () -> is[0] = false);
        return is[0];
    }

    public static MEGASustenance sustenanceFromWorld(Level level, BlockPos center) {
        if (level.isClientSide()) return new MEGASustenance();
        Map<Block, MEGAGoo> byBlock = new HashMap<>();
        ModGoos.getRegistry(level).forEach(goo -> byBlock.putIfAbsent(goo.block(), goo));

        MEGASustenance result = new MEGASustenance();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        for (int x = 0; x < 3; x++)
            for (int y = 0; y < 3; y++)
                for (int z = 0; z < 3; z++) {
                    if (x == 1 && y == 1 && z == 1) continue;
                    Francium.LOGGER.info("goo {} {} {}: {}", x, y, z, result.get(x, y, z));
                    pos.set(center.getX() + x - 1, center.getY() + y - 1, center.getZ() + z - 1);
                    Block block = level.getBlockState(pos).getBlock();
                    result.set(byBlock.getOrDefault(block, MEGAGoo.EMPTY), x, y, z);
                }
        return result;
    }

    public static boolean startMixing(Level level, BlockPos center) {
        if (level.isClientSide()) return false;
        if (level.getBlockState(center).is(ModBlocks.MEGA_MIXER_CENTER)) return false;

        MEGASustenance sustenance = sustenanceFromWorld(level, center);
        if (!sustenance.hasGoo()) return false;

        if (level.getBlockState(center).isAir()) {
            level.setBlockAndUpdate(center, ModBlocks.MEGA_MIXER_ADDITIVES.defaultBlockState());
        }
        if (!(level.getBlockEntity(center) instanceof MEGAMixerAdditivesBlockEntity additives)) return false;

        BlockPos corner = center.below().north().west();
        BlockState ghost = ModBlocks.MEGA_MIXER_GHOST.defaultBlockState();
        for (int x = 0; x < 3; x++)
            for (int y = 0; y < 3; y++)
                for (int z = 0; z < 3; z++) {
                    if (x == 1 && y == 1 && z == 1) continue;
                    level.setBlock(corner.south(z).above(y).east(x), ghost, Block.UPDATE_CLIENTS);
                }

        additives.turnToCenter(sustenance);
        return true;
    }
}