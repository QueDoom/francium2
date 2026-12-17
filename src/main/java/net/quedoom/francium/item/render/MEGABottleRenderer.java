package net.quedoom.francium.item.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.world.item.ItemStack;
import net.quedoom.francium.item.MEGABottleItem;
import net.quedoom.francium.item.MEGAContents;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public record MEGABottleRenderer() implements SpecialModelRenderer<MEGAContents> {
    @Override
    public void submit(@Nullable MEGAContents argument, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor) {

    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) {

    }

    @Override
    public @Nullable MEGAContents extractArgument(ItemStack stack) {
        if (stack.getItem() instanceof MEGABottleItem bottle) {
            return null;
        }
        return null;
    }

    public record Unbaked() implements SpecialModelRenderer.Unbaked<MEGAContents> {
        public static final MapCodec<Unbaked> MAP_CODEC = MapCodec.unit(new Unbaked());

        @Override
        public @Nullable MEGABottleRenderer bake(BakingContext context) {
            return new MEGABottleRenderer();
        }

        @Override
        public MapCodec<Unbaked> type() {
            return MAP_CODEC;
        }
    }
}
