package net.quedoom.francium.util.mega_mixing;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.PrimitiveCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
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
            BuiltInRegistries.ITEM.byNameCodec().fieldOf("item").forGetter(MEGAAddition::item),
            TagKey.codec(Registries.ITEM).optionalFieldOf("tag").forGetter(a -> Optional.ofNullable(a.tag))
    ).apply(i, (model, types, item, tag) ->
            new MEGAAddition(Optional.of(withFolder(model)), types, item, tag.orElse(null))));

    public static final StreamCodec<RegistryFriendlyByteBuf, MEGAAddition> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.optional(Identifier.STREAM_CODEC), a -> a.model,
            MEGAAdditiveType.STREAM_CODEC.apply(ByteBufCodecs.list()), MEGAAddition::types,
            ByteBufCodecs.registry(Registries.ITEM), MEGAAddition::item,
            ByteBufCodecs.optional(TagKey.streamCodec(Registries.ITEM)), a -> Optional.ofNullable(a.tag),
            MEGAAddition::new   
    );

    public static final MEGAAddition EMPTY = new MEGAAddition(Optional.empty(), List.of(), Items.AIR, Optional.empty());

    private final Optional<Identifier> model;
    private final List<MEGAAdditiveType> types;
    private final Item item;
    private final @Nullable TagKey<Item> tag;

    private MEGAAddition(Optional<Identifier> model, List<MEGAAdditiveType> types,
                         Item item, @Nullable TagKey<Item> tag) {
        this.model = model;
        this.types = types;
        this.item = item;
        this.tag = tag;
    }

    public MEGAAddition(Optional<Identifier> identifier, List<MEGAAdditiveType> megaAdditiveTypes, Item item, Optional<TagKey<Item>> itemTagKey) {
        this(identifier, megaAdditiveTypes, item, itemTagKey.orElse(null));
    }

    public MEGAAddition(Identifier model, List<MEGAAdditiveType> types, ItemLike item) {
        this(Optional.of(withFolder(model)), types, item.asItem(), Optional.empty());
    }

    public MEGAAddition(Identifier model, ItemLike item, MEGAAdditiveType... types) {
        this(model, Arrays.asList(types), item);
    }

    public MEGAAddition(Identifier model, ItemLike item, TagKey<Item> tag, MEGAAdditiveType... types) {
        this(Optional.of(withFolder(model)), Arrays.asList(types), item.asItem(), tag);
    }

    private static Identifier withFolder(Identifier model) {
        return model.getPath().contains("/") ? model
                : Identifier.fromNamespaceAndPath(model.getNamespace(), "addition/" + model.getPath());
    }

    public MEGAAddition withItem(Item newItem) {
        return new MEGAAddition(model, types, newItem, tag);
    }

    public boolean matchesItem(Item other) {
        return item == other;
    }

    public boolean matchesTag(Item other) {
        return tag != null && BuiltInRegistries.ITEM.wrapAsHolder(other).is(tag);
    }

    public boolean matches(Item other) {
        return matchesItem(other) || matchesTag(other);
    }

    public Item item() {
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