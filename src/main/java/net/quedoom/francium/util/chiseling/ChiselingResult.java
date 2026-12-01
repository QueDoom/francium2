package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.world.item.Item;

import java.util.List;
import java.util.Optional;

public record ChiselingResult(Optional<Item> item, List<Component> results, List<ChiselingAction> actions) {
    public ChiselingResult(List<Component> results, List<ChiselingAction> actions) {
        this(Optional.empty(), results, actions);
    }

    public static final Codec<ChiselingResult> CODEC = RecordCodecBuilder.create(i -> i.group(
            BuiltInRegistries.ITEM.byNameCodec().optionalFieldOf("item").forGetter(ChiselingResult::item),
            ComponentSerialization.CODEC.listOf().optionalFieldOf("results", List.of()).forGetter(ChiselingResult::results),
            ChiselingAction.CODEC.listOf().fieldOf("actions").forGetter(ChiselingResult::actions)
    ).apply(i, ChiselingResult::new));
}
