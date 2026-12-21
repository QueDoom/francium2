package net.quedoom.francium.entity.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.ItemClusterRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.quedoom.francium.entity.FlippingItemEntity;
import net.quedoom.francium.init.ModTags;

@Environment(EnvType.CLIENT)
public class FlippingItemEntityRenderer extends EntityRenderer<FlippingItemEntity, FlippingItemEntityRenderer.FlippingItemEntityRenderState> {
    private static final float CENTER_Y = 0.20F;

    private final ItemModelResolver itemModelResolver;

    public FlippingItemEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemModelResolver = context.getItemModelResolver();
    }

    @Override
    public FlippingItemEntityRenderState createRenderState() {
        return new FlippingItemEntityRenderState();
    }

    @Override
    public void extractRenderState(FlippingItemEntity entity, FlippingItemEntityRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.extractItemGroupRenderState(entity, entity.getItem(), this.itemModelResolver);
        state.spin = entity.getSpin(partialTicks);
        state.upright = entity.getItem().is(ModTags.Items.RENDERS_UPRIGHT_IN_FRYING_PAN);
    }

    @Override
    public void submit(FlippingItemEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, CameraRenderState camera) {
        if (state.item.isEmpty()) {
            return;
        }

        poseStack.pushPose();

        poseStack.translate(0.0F, CENTER_Y, 0.0F);
        poseStack.scale(0.5F, 0.5F, 0.5F);

        poseStack.mulPose(Axis.ZP.rotationDegrees(state.spin));

        if (!state.upright)
            poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));

        state.item.submit(poseStack, submitNodeCollector, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);

        poseStack.popPose();

        super.submit(state, poseStack, submitNodeCollector, camera);
    }

    @Environment(EnvType.CLIENT)
    public static class FlippingItemEntityRenderState extends EntityRenderState {
        public final ItemStackRenderState item = new ItemStackRenderState();
        public boolean upright;
        public int seed;
        public float spin;

        public void extractItemGroupRenderState(final Entity entity, final ItemStack stack, final ItemModelResolver itemModelResolver) {
            itemModelResolver.updateForNonLiving(this.item, stack, ItemDisplayContext.FIXED, entity);
            this.seed = ItemClusterRenderState.getSeedForItemStack(stack);
        }
    }
}