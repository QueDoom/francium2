package net.quedoom.francium.util.soup;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStackTemplate;

public record Soup(Identifier texture, ItemStackTemplate item) {
    public static final Codec<Soup> CODEC = RecordCodecBuilder.create(i -> i.group(
            Identifier.CODEC.fieldOf("texture").forGetter(Soup::texture),
            ItemStackTemplate.CODEC.fieldOf("item").forGetter(Soup::item)
    ).apply(i, Soup::new));

    public void render(GuiGraphicsExtractor extractor, int x, int y) {
        extractor.blit(texture, x, y, x + 20, y + 24, 0f, 1f, 0f, 1f);
    }
}
