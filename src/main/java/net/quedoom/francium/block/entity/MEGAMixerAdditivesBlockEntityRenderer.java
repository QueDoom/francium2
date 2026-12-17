package net.quedoom.francium.block.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class MEGAMixerAdditivesBlockEntityRenderer implements BlockEntityRenderer<MEGAMixerAdditivesBlockEntity, MEGAMixerAdditivesBlockEntityRenderer.MEGAMixerAdditivesBlockEntityRenderState> {
    private final ItemModelResolver resolver;

    public MEGAMixerAdditivesBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        resolver = context.itemModelResolver();
    }

    @Override
    public MEGAMixerAdditivesBlockEntityRenderState createRenderState() {
        return new MEGAMixerAdditivesBlockEntityRenderState();
    }

    @Override
    public void extractRenderState(MEGAMixerAdditivesBlockEntity entity, MEGAMixerAdditivesBlockEntityRenderState state, float partialTicks,
                                   Vec3 cameraPos, ModelFeatureRenderer.@Nullable CrumblingOverlay crumbling) {
        BlockEntityRenderer.super.extractRenderState(entity, state, partialTicks, cameraPos, crumbling);
        state.seed = entity.getBlockPos().asLong();
        state.items.clear();

        for (ItemStack stack : entity.getContains()) {
            ItemStackRenderState item = new ItemStackRenderState();
            resolver.updateForTopItem(item, stack, ItemDisplayContext.GROUND, entity.getLevel(), null, 0);
            state.items.add(item);
        }
    }

    @Override
    public void submit(MEGAMixerAdditivesBlockEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector,
                       CameraRenderState camera) {
        RandomSource random = RandomSource.create(state.seed);

        for (ItemStackRenderState item : state.items) {
            poseStack.pushPose();
            poseStack.translate(0.2f + random.nextFloat() * 0.6f,
                    0.1f + random.nextFloat() * 0.6f,
                    0.2f + random.nextFloat() * 0.6f);
            poseStack.mulPose(Axis.YP.rotationDegrees(random.nextFloat() * 360));
            poseStack.mulPose(Axis.XP.rotationDegrees(random.nextFloat() * 360));
            item.submit(poseStack, submitNodeCollector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
            poseStack.popPose();
        }
    }
    public class MEGAMixerAdditivesBlockEntityRenderState extends BlockEntityRenderState {
        public final List<ItemStackRenderState> items = new ArrayList<>();
        public long seed;
    }
}
