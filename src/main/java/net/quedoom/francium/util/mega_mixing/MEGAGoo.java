package net.quedoom.francium.util.mega_mixing;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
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
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("block").forGetter(MEGAGoo::block)
    ).apply(i, MEGAGoo::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, MEGAGoo> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.optional(Identifier.STREAM_CODEC), MEGAGoo::texture,
            ByteBufCodecs.registry(Registries.BLOCK), MEGAGoo::block,
            MEGAGoo::new
    );

    private final Optional<Identifier> texture;
    private final Block block;

    private MEGAGoo(Optional<Identifier> texture, Block block) {
        this.texture = texture;
        this.block = block;
    }

    public static final MEGAGoo EMPTY = new MEGAGoo(Optional.empty(), Blocks.AIR);

    public MEGAGoo(String texture, Block block) {
        Identifier parsed = Identifier.parse(texture);
        this(Optional.of(texture.contains("/") ? parsed
                : Identifier.fromNamespaceAndPath(parsed.getNamespace(), "block/" + parsed.getPath())), block);
    }
    public MEGAGoo(Identifier texture, Block block) {
        this(Optional.of(texture), block);
    }

    public Block block() { return block; }
    public Optional<Identifier> texture() {
        return texture;
    }

    public boolean isEmpty() {
        return texture.isEmpty();
    }
    public boolean isPresent() {
        return texture.isPresent();
    }

    @Override
    public int hashCode() {
        return 67 + texture.hashCode() + 32 + (texture.isEmpty() ? 1 : 0) + block.hashCode();
    }

    @Override
    public String toString() {
        String texture = texture().isEmpty() ? "empty" : this.texture.get().toString();
        return "MEGAGoo[Texture: " + texture + ", Block: " + block +"]";
    }
}
