package net.quedoom.francium.block.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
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
import net.quedoom.francium.util.mega_mixing.MEGAAddition;
import net.quedoom.francium.util.mega_mixing.render.AdditionModels;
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

        for (MEGAAddition addition : entity.getContains()) {
            state.items.add(AdditionModels.parts(addition));
        }
    }

    @Override
    public void submit(MEGAMixerAdditivesBlockEntityRenderState state, PoseStack poseStack, SubmitNodeCollector submitNodeCollector,
                       CameraRenderState camera) {
        AdditionModels.submit(state.items, state.seed, poseStack, submitNodeCollector, state.lightCoords);
    }
    public class MEGAMixerAdditivesBlockEntityRenderState extends BlockEntityRenderState {
        public final List<List<BlockStateModelPart>> items = new ArrayList<>();
        public long seed;
    }
}
