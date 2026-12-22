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
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import net.quedoom.francium.util.mega_mixing.MEGASustenance;
import net.quedoom.francium.util.mega_mixing.render.MEGAGooCubes;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class MEGAMixerCenterBlockEntityRenderer implements BlockEntityRenderer<MEGAMixerCenterBlockEntity, MEGAMixerCenterBlockEntityRenderer.MEGAMixerCenterBlockEntityRenderState> {
    private final ItemModelResolver resolver;

    private static final float STICK_SCALE = 2.5f;
    private static final float STICK_ORBIT_DEGREES_PER_TICK = 9f;
    private static final float STICK_TILT_DEGREES = 15f;
    private static final float STICK_ORBIT_RADIUS = 1.15f;
    private static final float STICK_HEIGHT = 2f;

    public MEGAMixerCenterBlockEntityRenderer(BlockEntityRendererProvider.Context context) {
        resolver = context.itemModelResolver();
    }

    @Override
    public MEGAMixerCenterBlockEntityRenderState createRenderState() {
        return new MEGAMixerCenterBlockEntityRenderState();
    }

    @Override
    public void extractRenderState(MEGAMixerCenterBlockEntity entity, MEGAMixerCenterBlockEntityRenderState state, float partialTicks, Vec3 cameraPosition, ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(entity, state, partialTicks, cameraPosition, breakProgress);
        state.seed = entity.getBlockPos().asLong();
        state.items.clear();


        for (ItemStack stack : entity.getContains()) {
            ItemStackRenderState item = new ItemStackRenderState();
            resolver.updateForTopItem(item, stack, ItemDisplayContext.GROUND, entity.getLevel(), null, 0);
            state.items.add(item);
        }

        state.sustenance = entity.sustenance();
        state.progress = entity.progress(partialTicks);

        state.mixing = entity.isMixing(partialTicks);
        if (state.mixing) {
            state.mixTicks = entity.mixTicks(partialTicks);
            state.mixProgress = entity.mixProgress(partialTicks);
            resolver.updateForTopItem(state.stick, Items.STICK.getDefaultInstance(), ItemDisplayContext.NONE, entity.getLevel(), null, 0);
        }

        state.sustenance = entity.sustenance();
        state.progress = entity.progress(partialTicks);
    }

    @Override
    public void submit(MEGAMixerCenterBlockEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        if (state.sustenance == null) return;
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

        if (state.mixing) {
            float fade = Mth.clamp(Math.min(state.mixProgress, 1f - state.mixProgress) * 8f, 0f, 1f);
            float s = STICK_SCALE * fade;

            float angle = state.mixTicks * STICK_ORBIT_DEGREES_PER_TICK * Mth.DEG_TO_RAD;
            float cos = Mth.cos(angle);
            float sin = Mth.sin(angle);
            float toSquare = STICK_ORBIT_RADIUS / (float) Math.pow(cos * cos * cos * cos + sin * sin * sin * sin, 0.25);

            poseStack.pushPose();
            poseStack.translate(0.5f + cos * toSquare, STICK_HEIGHT, 0.5f + sin * toSquare);
            poseStack.mulPose(Axis.YP.rotation(-angle));
            poseStack.mulPose(Axis.ZP.rotationDegrees(45f + STICK_TILT_DEGREES));
            poseStack.scale(s, s, s);
            state.stick.submit(poseStack, submitNodeCollector, state.lightCoords, OverlayTexture.NO_OVERLAY, 0);
            poseStack.popPose();
        }

        MEGAGooCubes.submit(state.sustenance, state.progress, poseStack, submitNodeCollector,
                state.lightCoords, OverlayTexture.NO_OVERLAY);
    }

    public static class MEGAMixerCenterBlockEntityRenderState extends BlockEntityRenderState {
        public final List<ItemStackRenderState> items = new ArrayList<>();
        public final ItemStackRenderState stick = new ItemStackRenderState();
        public long seed;

        public MEGASustenance sustenance;
        public float progress;

        public boolean mixing;
        public float mixTicks;
        public float mixProgress;
    }
}