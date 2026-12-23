package net.quedoom.francium.util.mega_mixing;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Optional;

public class MEGAGoo {
    public static final Codec<MEGAGoo> CODEC = RecordCodecBuilder.create(i -> i.group(
            Identifier.CODEC.fieldOf("texture").forGetter(g -> g.texture.orElseThrow()),
            MEGASustenanceType.CODEC.fieldOf("type").forGetter(MEGAGoo::type),
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("block").forGetter(MEGAGoo::block)
    ).apply(i, MEGAGoo::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, MEGAGoo> STREAM_CODEC = StreamCodec.composite(
            Identifier.STREAM_CODEC,
            MEGAGoo::texture,
            MEGASustenanceType
    );

    private final Optional<Identifier> texture;
    private final MEGASustenanceType type;
    private final Block block;

    private MEGAGoo(Optional<Identifier> texture, MEGASustenanceType type, Block block) {
        this.texture = texture;
        this.type = type;
        this.block = block;
    }

    public static final MEGAGoo EMPTY = new MEGAGoo(Optional.empty(), MEGASustenanceType.EMPTY, Blocks.AIR);

    public MEGAGoo(String texture, MEGASustenanceType type, Block block) {
        Identifier parsed = Identifier.parse(texture);
        this(Optional.of(texture.contains("/") ? parsed
                : Identifier.fromNamespaceAndPath(parsed.getNamespace(), "block/" + parsed.getPath())), type, block);
    }
    public MEGAGoo(Identifier texture, MEGASustenanceType type, Block block) {
        this(Optional.of(texture), type, block);
    }

    public Block block() { return block; }
    public Optional<Identifier> texture() {
        return texture;
    }
    public MEGASustenanceType type() {
        return type;
    }

    public boolean isEmpty() {
        return texture.isEmpty();
    }
    public boolean isPresent() {
        return texture.isPresent();
    }

    @Override
    public int hashCode() {
        return 67 + (texture.hashCode() - type.hashCode()) + 32 + (texture.isEmpty() ? 1 : 0) + block.hashCode();
    }

    @Override
    public String toString() {
        String texture = texture().isEmpty() ? "empty" : this.texture.get().toString();
        return "MEGAGoo[Texture: " + texture + ", Type: " + type.toString() + ", Block: " + block +"]";
    }
}
