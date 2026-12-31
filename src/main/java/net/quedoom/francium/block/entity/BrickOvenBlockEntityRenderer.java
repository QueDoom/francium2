package net.quedoom.francium.block.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import net.quedoom.quet.block.entity.SingleItemBlockEntityRenderState;
import net.quedoom.quet.block.entity.SingleItemBlockEntityRenderer;
import org.jspecify.annotations.Nullable;

public class BrickOvenBlockEntityRenderer extends SingleItemBlockEntityRenderer<BrickOvenBlockEntity, BrickOvenBlockEntityRenderer.BrickOvenBlockEntityRenderState> {
    public BrickOvenBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    protected void translateItem(BrickOvenBlockEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        poseStack.translate(8 / 16.0, 2 / 16.0, 8 / 16.0);
        poseStack.mulPose(Axis.XP.rotationDegrees(90));
        poseStack.scale(0.5f, 0.5f, 0.5f);
    }

    @Override
    protected void render(BrickOvenBlockEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
    }

    @Override
    public BrickOvenBlockEntityRenderState createRenderState() {
        return new BrickOvenBlockEntityRenderState();
    }

    public static class BrickOvenBlockEntityRenderState extends SingleItemBlockEntityRenderState {

    }
}
