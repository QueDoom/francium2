package net.quedoom.francium.item;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.quedoom.francium.Francium;
import net.quedoom.francium.block.entity.MEGAMixerCenterBlockEntity;
import net.quedoom.francium.init.ModComponents;
import net.quedoom.francium.util.mega_mixing.MEGAGoo;

import java.util.List;
import java.util.function.Consumer;

public class MEGABottleItem extends Item {

    public MEGABottleItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        ItemStack stack = context.getItemInHand();
        Player player = context.getPlayer();

        if (player == null || stack.has(ModComponents.MEGA_GOOS) || stack.has(ModComponents.MEGA_ADDITIONS)) return InteractionResult.PASS;
        if (!(level.getBlockEntity(context.getClickedPos()) instanceof MEGAMixerCenterBlockEntity mixer)
                || !mixer.isFinished()) return InteractionResult.PASS;

        if (!level.isClientSide()) {
            ItemStack filled = stack.copyWithCount(1);
            mixer.fillBottle(filled);
            player.setItemInHand(context.getHand(), ItemUtils.createFilledResult(stack, player, filled));
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);

        if (itemStack.has(ModComponents.MEGA_GOOS)) {
            List<MEGAGoo> goos = itemStack.get(ModComponents.MEGA_GOOS);
        } else {
            builder.accept(Francium.translatable("tooltip", "mega_bottle", "sustenance", "empty"));
        }
        if (itemStack.has(ModComponents.MEGA_ADDITIONS)) {

        } else {
            builder.accept(Francium.translatable("tooltip", "mega_bottle", "additives", "empty"));

        }
    }
}