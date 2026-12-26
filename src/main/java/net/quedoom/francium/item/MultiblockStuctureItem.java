package net.quedoom.francium.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

import java.util.function.BiConsumer;
import java.util.function.Consumer;

public class MultiblockStuctureItem extends Item {
    protected final Consumer<UseOnContext> consumer;

    public MultiblockStuctureItem(Consumer<UseOnContext> struc, Properties properties) {
        super(properties);
        this.consumer = struc;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.getClickedFace().equals(Direction.UP)) {
            this.consumer.accept(context);
            return InteractionResult.SUCCESS;
        }

        return super.useOn(context);
    }
}
