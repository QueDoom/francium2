package net.quedoom.francium.init;

import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.quedoom.francium.Francium;
import net.quedoom.francium.item.ItemFlipHeight;
import net.quedoom.francium.util.mega_mixing.MEGAAddition;
import net.quedoom.francium.util.mega_mixing.MEGAGoo;

import java.util.List;

public class ModComponents {
    public static final DataComponentType<List<String>> MEGA_GOOS = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Francium.of("mega_goos"),
            DataComponentType.<List<String>>builder()
                    .persistent(Codec.STRING.listOf())
                    .networkSynchronized(ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()))
                    .build());
    public static final DataComponentType<List<MEGAAddition>> MEGA_ADDITIONS = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Francium.of("mega_additions"),
            DataComponentType.<List<MEGAAddition>>builder()
                    .persistent(MEGAAddition.CODEC.listOf())
                    .networkSynchronized(MEGAAddition.STREAM_CODEC.apply(ByteBufCodecs.list()))
                    .build());
    public static final DataComponentType<ItemFlipHeight> FLIP_HEIGHT = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Francium.of("flip_height"),
            DataComponentType.<ItemFlipHeight>builder()
                    .persistent(ItemFlipHeight.CODEC)
                    .networkSynchronized(ItemFlipHeight.STREAM_CODEC)
                    .build()
    );

    public static void register() {
    }
}