package net.quedoom.francium.util.mega_mixing;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import org.jspecify.annotations.Nullable;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class MEGAAddition {
    public static final Codec<MEGAAddition> CODEC = RecordCodecBuilder.create(i -> i.group(
            Identifier.CODEC.fieldOf("model").forGetter(a -> a.model.orElseThrow()),
            MEGAAdditiveType.CODEC.listOf().fieldOf("types").forGetter(MEGAAddition::types),
            BuiltInRegistries.ITEM.byNameCodec().optionalFieldOf("item").forGetter(a -> Optional.ofNullable(a.item)),
            TagKey.codec(Registries.ITEM).optionalFieldOf("tag").forGetter(a -> Optional.ofNullable(a.tag))
    ).apply(i, (model, types, item, tag) ->
            new MEGAAddition(Optional.of(withFolder(model)), types, item.orElse(null), tag.orElse(null))));

    public static final MEGAAddition EMPTY = new MEGAAddition(Optional.empty(), List.of(), Items.AIR, null);

    private final Optional<Identifier> model;
    private final List<MEGAAdditiveType> types;
    private final @Nullable Item item;
    private final @Nullable TagKey<Item> tag;

    private MEGAAddition(Optional<Identifier> model, List<MEGAAdditiveType> types,
                         @Nullable Item item, @Nullable TagKey<Item> tag) {
        this.model = model;
        this.types = types;
        this.item = item;
        this.tag = tag;
    }

    public MEGAAddition(Identifier model, List<MEGAAdditiveType> types, ItemLike item) {
        this(Optional.of(withFolder(model)), types, item.asItem(), null);
    }

    public MEGAAddition(Identifier model, ItemLike item, MEGAAdditiveType... types) {
        this(model, Arrays.asList(types), item);
    }

    public MEGAAddition(Identifier model, TagKey<Item> tag, MEGAAdditiveType... types) {
        this(Optional.of(withFolder(model)), Arrays.asList(types), null, tag);
    }

    private static Identifier withFolder(Identifier model) {
        return model.getPath().contains("/") ? model
                : Identifier.fromNamespaceAndPath(model.getNamespace(), "addition/" + model.getPath());
    }

    public boolean matches(Item other) {
        if (tag != null) {
            return BuiltInRegistries.ITEM.wrapAsHolder(other).is(tag);
        }
        return item == other;
    }

    public @Nullable Item item() {
        return item;
    }
    public @Nullable TagKey<Item> tag() {
        return tag;
    }
    public Optional<Identifier> model() {
        return model;
    }
    public MEGAAdditiveType type(int index) {
        return types.get(index);
    }
    public List<MEGAAdditiveType> types() {
        return types;
    }
    public boolean isEmpty() {
        return model.isEmpty();
    }
    public boolean isPresent() {
        return model.isPresent();
    }

    @Override
    public boolean equals(Object o) {
        return this == o || o instanceof MEGAAddition a
                && model.equals(a.model) && types.equals(a.types)
                && item == a.item && Objects.equals(tag, a.tag);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, types, item, tag);
    }

    @Override
    public String toString() {
        return "MEGAAddition[Model: " + model.map(Identifier::toString).orElse("empty")
                + ", Types: " + types + ", Item: " + item + ", Tag: " + tag + "]";
    }
}