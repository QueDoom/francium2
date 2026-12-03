package net.quedoom.francium.util.chiseling;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record ChiselingResult(Ingredient chisel, List<ChiselingAction> actions) {
    public static final Codec<ChiselingResult> CODEC = RecordCodecBuilder.create(i -> i.group(
            Ingredient.CODEC.fieldOf("chisel").forGetter(ChiselingResult::chisel),
            ChiselingAction.CODEC.listOf().fieldOf("actions").forGetter(ChiselingResult::actions)
    ).apply(i, ChiselingResult::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, ChiselingResult> STREAM_CODEC =
            ByteBufCodecs.fromCodecWithRegistries(CODEC);

    public ChiselingResult add(ChiselingAction option) {
        actions.add(option);
        return this;
    }

    public Optional<Ingredient> itemsOf() {
        List<Item> items = new ArrayList<>();
        for (ChiselingAction action : actions) {
            switch (action) {
                case ChiselingActionTypes.DropLootTableAction ignored -> {
                    return Optional.empty();
                }
                case ChiselingActionTypes.DropItemAction drop -> items.add(drop.item());
                case ChiselingActionTypes.DropItemsAction drop -> items.add(drop.item());
                case ChiselingActionTypes.GiveItemAction give -> items.add(give.item());
                default -> {
                }
            }
        }
        return items.isEmpty() ? Optional.empty() : Optional.of(Ingredient.of(items.toArray(new Item[0])));
    }
}
