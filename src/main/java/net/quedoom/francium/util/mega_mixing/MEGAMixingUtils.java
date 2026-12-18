package net.quedoom.francium.util.mega_mixing;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModTags;

public class MEGAMixingUtils {
    private static final int LEG_HEIGHT = 1;

    @SuppressWarnings("BooleanMethodIsAlwaysInverted")
    public static boolean isFormed(Level level, BlockPos center) {
        BlockPos origin = center.below();
        // SUSTENANCE
        for (int y = 0; y <= 2; y++) {
            for (int x = -1; x <= 1; x++) {
                for (int z = -1; z <= 1; z++) {
                    if (y > 0 && x == 0 && z == 0) continue;
                    if (!level.getBlockState(origin.offset(x, y, z)).is(ModTags.Blocks.MEGA_MIXER_SUSTENANCE)) return false;
                }
            }
        }

        // MIXER
        for (int x = -2; x <= 2; x++) {
            for (int z = -2; z <= 2; z++) {
                if (!isPlank(level, origin.offset(x, -1, z))) return false;

                if (Math.abs(x) == 2 || Math.abs(z) == 2) {
                    for (int y = 0; y <= 3; y++) {
                        if (!isPlank(level, origin.offset(x, y, z))) return false;
                    }
                }

                if (Math.abs(x) == 2 && Math.abs(z) == 2) {
                    for (int i = 0; i < LEG_HEIGHT; i++) {
                        if (!isPlank(level, origin.offset(x, -2 - i, z))) return false;
                    }
                }
            }
        }

        return true;
    }

    @SuppressWarnings("BooleanMethodIsAlwaysInverted")
    private static boolean isPlank(Level level, BlockPos pos) {
        return level.getBlockState(pos).is(BlockTags.PLANKS);
    }

}
