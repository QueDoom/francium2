package net.quedoom.francium.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.PrimitiveCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import net.quedoom.francium.Francium;

import java.util.function.Consumer;

public record ItemFlipHeight(float flipHeight) implements TooltipProvider {
    public static final Codec<ItemFlipHeight> CODEC = RecordCodecBuilder.create(i -> i.group(
            Codec.FLOAT.fieldOf("height").forGetter(ItemFlipHeight::flipHeight)
    ).apply(i, ItemFlipHeight::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, ItemFlipHeight> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.FLOAT, ItemFlipHeight::flipHeight,
            ItemFlipHeight::new
    );

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components) {
        if (hasBonus()) {
            Component component = Component.translatableWithFallback(
                    Francium.translationString("tooltip", "component", "flip_height"),
                    "Style bonus: x%s".formatted(flipHeight),
                    flipHeight
            );
            consumer.accept(component);
        }
    }

    public boolean hasBonus() {
        return flipHeight > 1.5F;
    }
}
