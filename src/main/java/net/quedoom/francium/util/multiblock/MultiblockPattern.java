package net.quedoom.francium.util.multiblock;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.jspecify.annotations.Nullable;

import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiPredicate;
import java.util.function.Predicate;

public class MultiblockPattern {
    private final Map<BlockPos, Direction.Axis> axes = new HashMap<>();

    /**
      * Preview is the block placed by build(), or null to place nothing.
      **/
    public record Rule(BiPredicate<Level, BlockState> matches, @Nullable BlockState preview) {}

    private final Map<BlockPos, Rule> parts = new LinkedHashMap<>();

    public MultiblockPattern add(int x, int y, int z, Rule rule) {
        parts.put(new BlockPos(x, y, z), rule);
        return this;
    }

    /**
      * Adds every offset in the box (inclusive) that passes the filter.
      **/
    public MultiblockPattern box(BlockPos from, BlockPos to, Predicate<BlockPos> filter, Rule rule) {
        for (BlockPos pos : BlockPos.betweenClosed(from, to)) {
            if (filter.test(pos)) parts.put(pos.immutable(), rule);
        }
        return this;
    }

    public BlockState orient(BlockPos offset, BlockState state) {
        Direction.Axis axis = axes.get(offset);
        return axis == null ? state : state.trySetValue(BlockStateProperties.AXIS, axis);
    }

    public MultiblockPattern row(int x, int y, Direction faceToMakeRowFrom, Rule rule) {
        return row(x, y, faceToMakeRowFrom, 2, rule);
    }

    public MultiblockPattern row(int x, int y, Direction faceToMakeRowFrom, int radius, Rule rule) {
        if (faceToMakeRowFrom.getAxis().isVertical()) {
            throw new IllegalArgumentException("Row face must be horizontal: " + faceToMakeRowFrom);
        }

        BlockPos start = new BlockPos(0, y, 0)
                .relative(faceToMakeRowFrom, radius)
                .relative(faceToMakeRowFrom.getCounterClockWise(), x);
        Direction inward = faceToMakeRowFrom.getOpposite();
        for (int depth = 0; depth <= 2 * radius; depth++) {
            BlockPos pos = start.relative(inward, depth);
            parts.put(pos, rule);
            axes.put(pos, inward.getAxis());
        }
        return this;
    }

    public Map<BlockPos, Rule> parts() {
        return Collections.unmodifiableMap(parts);
    }
}