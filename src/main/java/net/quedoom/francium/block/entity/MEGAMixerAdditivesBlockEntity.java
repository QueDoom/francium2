package net.quedoom.francium.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.quedoom.francium.Francium;
import net.quedoom.francium.block.MEGAMixerAdditivesBlock;
import net.quedoom.francium.init.ModBlockEntities;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.util.mega_mixing.MEGAMixingUtils;
import net.quedoom.francium.util.mega_mixing.MEGASustenance;

import java.util.ArrayList;
import java.util.List;

public class MEGAMixerAdditivesBlockEntity extends BlockEntity {
    protected final List<ItemStack> CONTAINS = new ArrayList<>();

    public MEGAMixerAdditivesBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.MEGA_MIXER_ADDITIVES, worldPosition, blockState);
    }
    public MEGAMixerAdditivesBlockEntity(BlockEntityType<?> type, BlockPos worldPosition, BlockState blockState) {
        super(type, worldPosition, blockState);
    }

    public List<ItemStack> getContains() {
        return CONTAINS;
    }

    public void add(ItemStack... stacks) {
        for (ItemStack stack : stacks) {
            for (int i = 0; i < stack.getCount(); i++) {
                CONTAINS.add(stack.copyWithCount(1));
            }
        }
        setChanged();
        if (level != null) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
    }

    public void checkBowl() {
        if (level == null || level.isClientSide()) return;
        if (MEGAMixingUtils.isFormed(level, worldPosition)) return;

        for (ItemStack stack : CONTAINS) {
            Containers.dropItemStack(level, worldPosition.getX(), worldPosition.getY(), worldPosition.getZ(), stack.copy());
        }
        CONTAINS.clear();
        level.removeBlock(worldPosition, false);
    }

    public void turnToCenter(MEGASustenance sustenance) {
        if (level == null || level.isClientSide() || !sustenance.hasGoo()) return;

        List<ItemStack> items = new ArrayList<>(CONTAINS);
        BlockPos center = worldPosition;
        Level level = this.level;

        level.setBlock(center, ModBlocks.MEGA_MIXER_CENTER.defaultBlockState(),
                Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
        if (level.getBlockEntity(center) instanceof MEGAMixerCenterBlockEntity be) {
            be.fromAdditive(items, sustenance);
        }
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.store("items", ItemStack.CODEC.listOf(), CONTAINS);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        CONTAINS.clear();
        input.read("items", ItemStack.CODEC.listOf()).ifPresent(CONTAINS::addAll);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return saveCustomOnly(registries);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}