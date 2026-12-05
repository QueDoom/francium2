package net.quedoom.francium.util;

import it.unimi.dsi.fastutil.longs.Long2LongMap;
import it.unimi.dsi.fastutil.longs.Long2LongMaps;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.quedoom.francium.block.InteractionalShifterBlock;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public final class InteractionShift {
    private InteractionShift() {}

    public static BlockPos from(BlockPos shifterPos, Direction facing) {
        return shifterPos.relative(facing);
    }

    public static BlockPos to(BlockPos shifterPos, Direction facing) {
        return shifterPos.relative(facing.getOpposite());
    }

    private static BlockPos findShifterFacing(Level level, BlockPos pos) {
        for (Direction d : Direction.values()) {
            BlockPos shifterPos = pos.relative(d);
            BlockState state = level.getBlockState(shifterPos);
            if (state.getBlock() instanceof InteractionalShifterBlock
                    && from(shifterPos, state.getValue(InteractionalShifterBlock.FACING)).equals(pos)) {
                return shifterPos;
            }
        }
        return null;
    }

    public static BlockPos resolve(Level level, BlockPos pos) {
        if (level.getBlockState(pos).getBlock() instanceof InteractionalShifterBlock) {
            return pos;
        }
        BlockPos shifterPos = findShifterFacing(level, pos);
        if (shifterPos == null) {
            return pos;
        }
        Direction facing = level.getBlockState(shifterPos).getValue(InteractionalShifterBlock.FACING);
        return to(shifterPos, facing);
    }

    public static BlockHitResult resolve(Level level, BlockHitResult hit) {
        BlockPos clicked = hit.getBlockPos();
        BlockPos resolved = resolve(level, clicked);
        if (resolved.equals(clicked)) {
            return hit;
        }
        Vec3 delta = Vec3.atLowerCornerOf(resolved.subtract(clicked));
        return new BlockHitResult(hit.getLocation().add(delta), hit.getDirection(), resolved, hit.isInside());
    }
}