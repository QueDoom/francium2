package net.quedoom.francium.block.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.data.AtlasIds;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.quedoom.francium.util.mega_mixing.MEGAGoo;
import net.quedoom.francium.util.mega_mixing.MEGASustenance;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class MEGAMixerCenterBlockEntityRenderer implements BlockEntityRenderer<MEGAMixerCenterBlockEntity, MEGAMixerCenterBlockEntityRenderer.MEGAMixerCenterBlockEntityRenderState> {
    private final ItemModelResolver resolver;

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

        BlockEntityRenderState.extractBase(entity, state, breakProgress);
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

        float lerp = Mth.lerp(state.progress, 1f, 1f / 3f);
        float origin = 0.5f - 1.5f * lerp;
        TextureAtlas atlas = Minecraft.getInstance().getAtlasManager().getAtlasOrThrow(AtlasIds.BLOCKS);
        int light = state.lightCoords;

        submitNodeCollector.submitCustomGeometry(poseStack,
                RenderTypes.entityTranslucent(TextureAtlas.LOCATION_BLOCKS),
                (pose, consumer) -> {
                    for (int x = 0; x < 3; x++)
                        for (int y = 0; y < 3; y++)
                            for (int z = 0; z < 3; z++) {
                                if (x == 1 && y == 1 && z == 1) continue;
                                MEGAGoo goo = state.sustenance.get(x, y, z);
                                if (goo.isEmpty()) continue;
                                TextureAtlasSprite sprite = atlas.getSprite(goo.texture().get());

                                float x0 = origin + x * lerp, y0 = origin + y * lerp, z0 = origin + z * lerp;
                                for (Direction direction : Direction.values()) {
                                    if (!faceVisible(state.sustenance, x + direction.getStepX(), y + direction.getStepY(), z + direction.getStepZ()))
                                        continue;
                                    quad(pose, consumer, sprite, direction, x0, y0, z0, lerp, light);
                                }
                            }
                });
    }

    private static boolean faceVisible(MEGASustenance sustenance, int nx, int ny, int nz) {
        if (nx < 0 || ny < 0 || nz < 0 || nx > 2 || ny > 2 || nz > 2) return true;
        if (nx == 1 && ny == 1 && nz == 1) return false;
        return sustenance.get(nx, ny, nz).isEmpty();
    }

    private static void quad(PoseStack.Pose pose, VertexConsumer consumer, TextureAtlasSprite atlas,
                             Direction dir, float x0, float y0, float z0, float lerp, int listCoords) {
        float x1 = x0 + lerp, y1 = y0 + lerp, z1 = z0 + lerp;
        float[][] v = switch (dir) {
            case UP    -> new float[][]{{x0,y1,z0},{x0,y1,z1},{x1,y1,z1},{x1,y1,z0}};
            case DOWN  -> new float[][]{{x0,y0,z1},{x0,y0,z0},{x1,y0,z0},{x1,y0,z1}};
            case NORTH -> new float[][]{{x1,y1,z0},{x1,y0,z0},{x0,y0,z0},{x0,y1,z0}};
            case SOUTH -> new float[][]{{x0,y1,z1},{x0,y0,z1},{x1,y0,z1},{x1,y1,z1}};
            case WEST  -> new float[][]{{x0,y1,z0},{x0,y0,z0},{x0,y0,z1},{x0,y1,z1}};
            case EAST  -> new float[][]{{x1,y1,z1},{x1,y0,z1},{x1,y0,z0},{x1,y1,z0}};
        };
        float u0 = atlas.getU0(), u1 = atlas.getU1(), v0 = atlas.getV0(), v1 = atlas.getV1();
        float[][] uv = {{u0,v0},{u0,v1},{u1,v1},{u1,v0}};
        for (int i = 0; i < 4; i++) {
            consumer.addVertex(pose, v[i][0], v[i][1], v[i][2])
                    .setColor(-1)
                    .setUv(uv[i][0], uv[i][1])
                    .setOverlay(OverlayTexture.NO_OVERLAY)
                    .setLight(listCoords)
                    .setNormal(pose, dir.getStepX(), dir.getStepY(), dir.getStepZ());
        }
    }

    public class MEGAMixerCenterBlockEntityRenderState extends BlockEntityRenderState {
        public final List<ItemStackRenderState> items = new ArrayList<>();
        public long seed;

        public MEGASustenance sustenance;
        public float progress;
    }
}
