package net.quedoom.francium.item;

import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.quedoom.francium.util.mega_mixing.MEGAMixingUtils;

public class MEGAMixerItem extends Item {
    public MEGAMixerItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.getClickedFace().equals(Direction.UP)) {
            MEGAMixingUtils.placeWoodStructure(context.getLevel(), context.getClickedPos().above());
            return InteractionResult.SUCCESS;
        }

        return super.useOn(context);
    }
}
