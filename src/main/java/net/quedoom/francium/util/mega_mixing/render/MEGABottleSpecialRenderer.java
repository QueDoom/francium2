package net.quedoom.francium.util.mega_mixing.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.quedoom.francium.block.entity.MEGAMixerCenterBlockEntity;
import net.quedoom.francium.init.ModComponents;
import net.quedoom.francium.util.mega_mixing.MEGASustenance;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;
 
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
 
public class MEGABottleSpecialRenderer implements SpecialModelRenderer<MEGABottleSpecialRenderer.Argument> {
 
    @Override
    public @Nullable Argument extractArgument(ItemStack stack) {
        List<String> goos = stack.get(ModComponents.MEGA_GOOS);
        ClientLevel level = Minecraft.getInstance().level;
        if (goos == null || level == null) return null;
 
        ItemContainerContents contents = stack.getOrDefault(DataComponents.CONTAINER, ItemContainerContents.EMPTY);
        List<ItemStackRenderState> items = contents.nonEmptyItemCopyStream().map(inside -> {
            ItemStackRenderState item = new ItemStackRenderState();
            Minecraft.getInstance().getItemModelResolver()
                    .updateForTopItem(item, inside, ItemDisplayContext.GROUND, level, null, 0);
            return item;
        }).toList();
 
        return new Argument(goos, contents,
                MEGAMixerCenterBlockEntity.sustenanceFrom(goos, level.registryAccess()), items);
    }
 
    @Override
    public void submit(@Nullable Argument argument, PoseStack poseStack, SubmitNodeCollector collector,
                       int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor) {
        if (argument == null) return;
        RandomSource random = RandomSource.create(0);
 
        for (ItemStackRenderState item : argument.items()) {
            poseStack.pushPose();
            poseStack.translate(0.2f + random.nextFloat() * 0.6f,
                    0.1f + random.nextFloat() * 0.6f,
                    0.2f + random.nextFloat() * 0.6f);
            poseStack.mulPose(Axis.YP.rotationDegrees(random.nextFloat() * 360));
            poseStack.mulPose(Axis.XP.rotationDegrees(random.nextFloat() * 360));
            item.submit(poseStack, collector, lightCoords, OverlayTexture.NO_OVERLAY, outlineColor);
            poseStack.popPose();
        }
 
        MEGAGooCubes.submit(argument.sustenance(), 1f, poseStack, collector, lightCoords, overlayCoords);
    }
 
    @Override
    public void getExtents(Consumer<Vector3fc> output) {
        for (int i = 0; i < 8; i++)
            output.accept(new Vector3f(i & 1, (i >> 1) & 1, (i >> 2) & 1));
    }
 
    public record Argument(List<String> goos, ItemContainerContents contents,
                           MEGASustenance sustenance, List<ItemStackRenderState> items) {
        @Override
        public boolean equals(Object object) {
            return object instanceof Argument other && goos.equals(other.goos) && contents.equals(other.contents);
        }
 
        @Override
        public int hashCode() {
            return Objects.hash(goos, contents);
        }
    }
 
    public record Unbaked() implements SpecialModelRenderer.Unbaked<Argument> {
        public static final MapCodec<Unbaked> MAP_CODEC = MapCodec.unit(new Unbaked());
 
        @Override
        public SpecialModelRenderer<Argument> bake(SpecialModelRenderer.BakingContext context) {
            return new MEGABottleSpecialRenderer();
        }
 
        @Override
        public MapCodec<Unbaked> type() {
            return MAP_CODEC;
        }
    }
}