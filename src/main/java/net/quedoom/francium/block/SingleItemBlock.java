package net.quedoom.francium.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.quedoom.francium.block.entity.BedrockPlateauEntity;
import net.quedoom.francium.block.entity.SingleItemBlockEntity;
import org.jspecify.annotations.Nullable;

public abstract class SingleItemBlock extends BaseEntityBlock {
    public SingleItemBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof SingleItemBlockEntity singleItemEntity)) {
            return super.useItemOn(itemStack, state, level, pos, player, hand, hitResult);
        }

        if (!singleItemEntity.isEmpty() || itemStack.isEmpty()) {
            return InteractionResult.TRY_WITH_EMPTY_HAND;
        }

        singleItemEntity.setTheItem(itemStack.consumeAndReturn(1, player));
        level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5f, 0.5f);

        return InteractionResult.SUCCESS;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof SingleItemBlockEntity singleItemEntity) || singleItemEntity.isEmpty()) {
            return super.useWithoutItem(state, level, pos, player, hitResult);
        }

        player.getInventory().placeItemBackInInventory(singleItemEntity.getTheItem());
        singleItemEntity.clearContent();
        level.playSound(null, pos, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5f, 1.0f);

        return InteractionResult.SUCCESS;
    }
}
