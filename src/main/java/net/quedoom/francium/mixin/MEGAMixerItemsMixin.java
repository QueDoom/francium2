package net.quedoom.francium.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.quedoom.francium.block.entity.MEGAMixerAdditivesBlockEntity;
import net.quedoom.francium.datagen.ModAdditives;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.init.ModTags;
import net.quedoom.francium.util.mega_mixing.MEGAMixingUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntity.class)
public abstract class MEGAMixerItemsMixin extends Entity {
    public MEGAMixerItemsMixin(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void francium_2$megaMixing(CallbackInfo ci) {
        ItemEntity self = (ItemEntity) (Object) this;
        Level level = self.level();
        if (level.isClientSide()) return;

        ItemStack stack = self.getItem();
        boolean stick = stack.is(Items.STICK);
        if (!stick && ModAdditives.getRegistry(level).stream().noneMatch(addition -> addition.matches(stack.getItem()))) return;

        BlockPos pos = self.blockPosition();

        if (stick) {
            for (int x = -1; x <= 1; x++) {
                for (int z = -1; z <= 1; z++) {
                    BlockPos center = pos.offset(x, -2, z);
                    if (!MEGAMixingUtils.isFormed(level, center)) continue;

                    if (MEGAMixingUtils.startMixing(level, center)) {
                        stack.shrink(1);
                        if (stack.isEmpty()) this.discard();
                    }
                    return;
                }
            }
            return;
        }

        if (!MEGAMixingUtils.isSustenance(level, level.getBlockState(pos.below()))) return;
        if (!MEGAMixingUtils.isFormed(level, pos)) return;

        if (level.getBlockState(pos).is(BlockTags.AIR)) {
            level.setBlockAndUpdate(pos, ModBlocks.MEGA_MIXER_ADDITIVES.defaultBlockState());
        }
        if (level.getBlockEntity(pos) instanceof MEGAMixerAdditivesBlockEntity mixer) {
            mixer.add(stack);
        }
        this.discard();
    }
}