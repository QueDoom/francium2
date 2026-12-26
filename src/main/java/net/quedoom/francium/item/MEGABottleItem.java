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
import net.quedoom.francium.util.mega_mixing.MEGAAddition;
import net.quedoom.francium.util.mega_mixing.MEGAAdditiveType;
import net.quedoom.francium.util.mega_mixing.MEGATooltips;

import java.util.*;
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
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) { super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
        builder.accept(Component.translatableWithFallback(Francium.translationString("tooltip", "mega_bottle", "sustenance", "title"), "Sustenance:"));
        if (itemStack.has(ModComponents.MEGA_GOOS)) {
            List<String> goos = itemStack.get(ModComponents.MEGA_GOOS);
            Map<String, Integer> goosWithCount = MEGATooltips.sortAndOrder(goos);
            MEGATooltips.acceptGoo(goosWithCount, builder);
        } else {
            builder.accept(Component.translatableWithFallback(Francium.translationString("tooltip", "mega_bottle", "sustenance", "empty"), "Empty"));
        }
        builder.accept(Component.empty());
        builder.accept(Component.translatableWithFallback(Francium.translationString("tooltip", "mega_bottle", "additives", "title"), "Additives:"));
        if (itemStack.has(ModComponents.MEGA_ADDITIONS)) {
            List<MEGAAddition> additives = itemStack.get(ModComponents.MEGA_ADDITIONS);
            final List<MEGAAdditiveType> types = new ArrayList<>();
            additives.forEach(addition -> types.addAll(addition.types()));
            Map<MEGAAdditiveType, Integer> additiveTypesWithCount = MEGATooltips.sortAndOrder(types);
            MEGATooltips.acceptAdditives(additiveTypesWithCount, builder);
        } else {
            builder.accept(Component.translatableWithFallback(Francium.translationString("tooltip", "mega_bottle", "additives", "empty"), "Empty"));
        }
    }
}