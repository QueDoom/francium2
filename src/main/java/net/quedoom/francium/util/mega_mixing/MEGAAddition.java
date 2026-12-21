package net.quedoom.francium.util.mega_mixing;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class MEGAAddition {
    public static final Codec<MEGAAddition> CODEC = RecordCodecBuilder.create(i -> i.group(
            Identifier.CODEC.fieldOf("model").forGetter(a -> a.model.orElseThrow()),
            MEGAAdditiveType.CODEC.listOf().fieldOf("types").forGetter(MEGAAddition::types),
            BuiltInRegistries.ITEM.byNameCodec().fieldOf("item").forGetter(MEGAAddition::item)
    ).apply(i, MEGAAddition::new));

    public static final MEGAAddition EMPTY = new MEGAAddition(Optional.empty(), List.of(), Items.AIR);

    private final Optional<Identifier> model;
    private final List<MEGAAdditiveType> types;
    private final Item item;

    private MEGAAddition(Optional<Identifier> model, List<MEGAAdditiveType> types, ItemLike item) {
        this.model = model;
        this.types = types;
        this.item = item.asItem();
    }

    public MEGAAddition(Identifier model, List<MEGAAdditiveType> types, ItemLike item) {
        this(Optional.of(model), types, item);
    }
    public MEGAAddition(Identifier model, ItemLike item, MEGAAdditiveType... types) {
        this(Optional.of(model), Arrays.asList(types), item);
    }

    public Item item() { return item; }
    public Optional<Identifier> model() { return model; }
    public MEGAAdditiveType type(int index) { return types.get(index); }
    public List<MEGAAdditiveType> types() { return types; }

    public boolean isEmpty() { return model.isEmpty(); }
    public boolean isPresent() { return model.isPresent(); }

    @Override
    public int hashCode() {
        return 69 + (model.hashCode() - types.hashCode()) + 32 + (model.isEmpty() ? 1 : 0) + item.hashCode();
    }

    @Override
    public String toString() {
        return "MEGAAddition[Model: " + model.map(Identifier::toString).orElse("empty")
                + ", Types: " + types + ", Item: " + item + "]";
    }
}