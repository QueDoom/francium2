package net.quedoom.francium.util;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.phys.BlockHitResult;

public class ShiftedPlaceContext extends BlockPlaceContext {
    private final BlockPos target;

    public ShiftedPlaceContext(BlockPlaceContext original, BlockPos target) {
        super(original.getLevel(), original.getPlayer(), original.getHand(),
                original.getItemInHand(), original.getHitResult());
        this.target = target;
    }

    @Override
    public BlockPos getClickedPos() {
        return target;
    }

    @Override
    public boolean canPlace() {
        return getLevel().getBlockState(target).canBeReplaced(this);
    }
}
