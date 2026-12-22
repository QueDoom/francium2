package net.quedoom.francium.init;

import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.Identifier;
import net.quedoom.francium.Francium;

import java.util.List;

public class ModComponents {
    public static final DataComponentType<List<String>> MEGA_GOOS = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Francium.of("mega_goos"),
            DataComponentType.<List<String>>builder()
                    .persistent(Codec.STRING.listOf())
                    .networkSynchronized(ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()))
                    .build());

    public static void register() {
    }
}