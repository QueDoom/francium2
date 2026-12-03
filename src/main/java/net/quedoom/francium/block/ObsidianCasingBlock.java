package net.quedoom.francium.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.init.ModBlocks;
import org.jspecify.annotations.NonNull;

public class ObsidianCasingBlock extends CasingWithPotentialContainer {
    public ObsidianCasingBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected @NonNull Block containingBlock() {
        return ModBlocks.OBSIDIAN_CASING_CONTAINING_BLOCK;
    }

    @Override
    protected @NonNull Block containingItems() {
        return ModBlocks.OBSIDIAN_CASING_CONTAINING_ITEMS;
    }

    @Override
    protected ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData) {
        return ModBlocks.OBSIDIAN_CASING.asItem().getDefaultInstance();
    }
}
