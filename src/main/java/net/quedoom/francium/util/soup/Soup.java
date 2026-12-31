package net.quedoom.francium.util.soup;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.SuspiciousStewEffects;
import net.quedoom.francium.Francium;

import java.util.List;

public record Soup(Identifier texture, String name, ItemStackTemplate item) {
    public static final Codec<Soup> CODEC = RecordCodecBuilder.create(i -> i.group(
            Identifier.CODEC.fieldOf("texture").forGetter(Soup::texture),
            Codec.STRING.fieldOf("name").forGetter(Soup::name),
            ItemStackTemplate.CODEC.fieldOf("item").forGetter(Soup::item)
    ).apply(i, Soup::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, Soup> STREAM_CODEC = StreamCodec.composite(
            Identifier.STREAM_CODEC, Soup::texture,
            ByteBufCodecs.STRING_UTF8, Soup::name,
            ItemStackTemplate.STREAM_CODEC, Soup::item,
            Soup::new
    );

    public static final Soup MUSHROOM_STEW = create("mushroom_stew", new ItemStackTemplate(Items.MUSHROOM_STEW));
    public static final Soup BEETROOT_SOUP = create("beetroot_soup", new ItemStackTemplate(Items.BEETROOT_SOUP));
    public static final Soup RABBIT_STEW = create("rabbit_stew", new ItemStackTemplate(Items.RABBIT_STEW));
    public static final Soup SUSPICIOUS_STEW_SATURATION = susStew("saturation", MobEffects.SATURATION, 7);
    public static final Soup SUSPICIOUS_STEW_NIGHT_VISION = susStew("night_vision", MobEffects.NIGHT_VISION, 100);
    public static final Soup SUSPICIOUS_STEW_FIRE_RESISTANCE = susStew("fire_resistance", MobEffects.FIRE_RESISTANCE, 60);
    public static final Soup SUSPICIOUS_STEW_BLINDNESS = susStew("blindness", MobEffects.BLINDNESS, 220);
    public static final Soup SUSPICIOUS_STEW_WEAKNESS = susStew("weakness", MobEffects.WEAKNESS, 140);
    public static final Soup SUSPICIOUS_STEW_REGENERATION = susStew("regeneration", MobEffects.REGENERATION, 140);
    public static final Soup SUSPICIOUS_STEW_JUMP_BOOST = susStew("jump_boost", MobEffects.JUMP_BOOST, 100);
    public static final Soup SUSPICIOUS_STEW_POISON = susStew("poison", MobEffects.POISON, 220);
    public static final Soup SUSPICIOUS_STEW_WITHER = susStew("wither", MobEffects.WITHER, 140);
    public static final Soup SUSPICIOUS_STEW_NAUSEA = susStew("nausea", MobEffects.NAUSEA, 140);

    public static Soup susStew(String name, Holder<MobEffect> effect, int ticks) {
        return create("suspicious_stew", "suspicious_stew_" + name, new ItemStackTemplate(Items.SUSPICIOUS_STEW,
                DataComponentPatch.builder()
                        .set(DataComponents.SUSPICIOUS_STEW_EFFECTS, new SuspiciousStewEffects(
                                List.of(new SuspiciousStewEffects.Entry(effect, ticks))))
                        .build()));
    }

    public static Soup create(String name, ItemStackTemplate item) {
        return create(name, name, item);
    }
    public static Soup create(String textureFileName, String name, ItemStackTemplate item) {
        return new Soup(Francium.of("textures/gui/sprites/campfire_pot/" + textureFileName + "_soup.png"), name, item);
    }

    public void render(GuiGraphicsExtractor extractor, int x, int y, int fill) {
        extractor.blit(texture, x, y, x + 20, y + Math.min(fill, 53), 0f, 1f, 0f, 1f);
    }

    public boolean matches(Soup other) {
        return this.item.equals(other.item) && this.texture.toString().equals(other.texture.toString());
    }
}
