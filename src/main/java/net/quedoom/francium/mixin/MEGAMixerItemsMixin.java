package net.quedoom.francium.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.quedoom.francium.block.entity.MEGAMixerAdditivesBlockEntity;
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

    @Inject(method = "tick",
    at = @At("HEAD"))
    private void francium_2$megaMixing(CallbackInfo ci) {
        ItemEntity self = (ItemEntity) (Object) this;
        Level level = self.level();
        BlockPos pos = self.blockPosition();
        ItemStack stack = self.getItem();

        if (!stack.is(ModTags.Items.MEGA_GLUE_ADDITIVES)) return;
        if (!level.getBlockState(pos.below()).is(ModTags.Blocks.MEGA_MIXER_SUSTENANCE)) return;
        if (!MEGAMixingUtils.isFormed(level, pos)) return;

        if (level.getBlockState(pos).is(BlockTags.AIR)) {
            level.setBlockAndUpdate(pos, ModBlocks.MEGA_MIXER_ADDITIVES.defaultBlockState());
            if (level.getBlockEntity(pos) instanceof MEGAMixerAdditivesBlockEntity MEGAMixer) {
                MEGAMixer.add(self.getItem());
            }
        } else {
            if (level.getBlockEntity(pos) instanceof MEGAMixerAdditivesBlockEntity MEGAMixer) {
                MEGAMixer.add(self.getItem());
            }
        }
        this.discard();
    }
}
