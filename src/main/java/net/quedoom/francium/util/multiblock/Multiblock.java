package net.quedoom.francium.util.multiblock;

import com.ibm.icu.impl.coll.ContractionsAndExpansions;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Optional;

public abstract class Multiblock {
    private MultiblockPattern pattern;

    protected abstract void define(MultiblockPattern pattern);

    protected abstract boolean onStart(Level level, BlockPos center);

    protected abstract int centerFromBottom();

    private MultiblockPattern pattern() {
        if (pattern == null) {
            MultiblockPattern built = new MultiblockPattern();
            define(built);
            pattern = built;
        }
        return pattern;
    }

    public boolean isFormed(Level level, BlockPos center) {
        return pattern().parts().entrySet().stream()
                .allMatch(part -> matches(level, center, part.getKey(), part.getValue()));
    }

    /** Checks only the positions that use this rule. */
    public boolean isFormed(Level level, BlockPos center, MultiblockPattern.Rule rule) {
        return pattern().parts().entrySet().stream()
                .filter(part -> part.getValue() == rule)
                .allMatch(part -> matches(level, center, part.getKey(), rule));
    }

    public boolean isFormed(Level level, BlockPos center, Direction facing) {
        Rotation rotation = rotationFor(facing);
        Rotation inverse = rotationFor(facing == Direction.EAST ? Direction.WEST
                : facing == Direction.WEST ? Direction.EAST : facing);

        return pattern().parts().entrySet().stream().allMatch(part -> {
            BlockState state = level.getBlockState(center.offset(part.getKey().rotate(rotation)));
            BlockState rotated = state.rotate(inverse);
            return part.getValue().matches().test(level, rotated)
                    && pattern().orient(part.getKey(), rotated) == rotated;
        });
    }

    private static Rotation rotationFor(Direction facing) {
        return switch (facing) {
            case NORTH -> Rotation.NONE;
            case EAST -> Rotation.CLOCKWISE_90;
            case SOUTH -> Rotation.CLOCKWISE_180;
            case WEST -> Rotation.COUNTERCLOCKWISE_90;
            default -> throw new IllegalArgumentException("Not horizontal: " + facing);
        };
    }

    public Optional<Direction> findFacing(Level level, BlockPos center) {
        for (Direction facing : Direction.Plane.HORIZONTAL) {
            if (isFormed(level, center, facing)) return Optional.of(facing);
        }
        return Optional.empty();
    }

    private boolean matches(Level level, BlockPos center, BlockPos offset, MultiblockPattern.Rule rule) {
        BlockState state = level.getBlockState(center.offset(offset));
        return rule.matches().test(level, state) && pattern().orient(offset, state) == state;
    }

    public void build(UseOnContext context) {
        build(context.getLevel(), context.getClickedPos().above());
    }

    public void buildFromBottom(UseOnContext context) {
        build(context.getLevel(), context.getClickedPos().above(centerFromBottom()));
    }

    public void build(Level level, BlockPos center) {
        pattern().parts().forEach((offset, rule) -> {
            if (rule.preview() == null) return;

            level.setBlock(center.offset(offset),
                    pattern().orient(offset, rule.preview()),
                    Block.UPDATE_ALL);
        });
    }

    public void buildRotated(UseOnContext context) {
        build(context.getLevel(), context.getClickedPos().above(), context.getHorizontalDirection().getOpposite());
    }

    public void buildFromBottomRotated(UseOnContext context) {
        build(context.getLevel(), context.getClickedPos().above(centerFromBottom()), context.getHorizontalDirection().getOpposite());
    }

    public void build(Level level, BlockPos center, Direction facing) {
        Rotation rotation = rotationFor(facing);
        pattern().parts().forEach((offset, rule) -> {
            if (rule.preview() == null) return;

            level.setBlock(center.offset(offset.rotate(rotation)),
                    pattern().orient(offset, rule.preview()).rotate(rotation),
                    Block.UPDATE_ALL);
        });
    }

    public boolean startIfFormed(Level level, BlockPos center) {
        if (isFormed(level, center)) {
            return start(level, center);
        }
        return false;
    }

    public boolean start(Level level, BlockPos center) {
        return !level.isClientSide() && onStart(level, center);
    }
}