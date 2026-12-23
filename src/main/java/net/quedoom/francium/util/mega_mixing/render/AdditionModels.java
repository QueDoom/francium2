package net.quedoom.francium.util.mega_mixing.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.model.loading.v1.ExtraModelKey;
import net.fabricmc.fabric.api.client.model.loading.v1.PreparableModelLoadingPlugin;
import net.fabricmc.fabric.api.client.model.loading.v1.SimpleUnbakedExtraModel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.quedoom.francium.util.mega_mixing.MEGAAddition;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

@Environment(EnvType.CLIENT)
public class AdditionModels {
    private static final Map<Identifier, ExtraModelKey<BlockStateModel>> KEYS = new ConcurrentHashMap<>();

    public static void register() {
        PreparableModelLoadingPlugin.register(
                (shared, executor) -> CompletableFuture.supplyAsync(() ->
                        FileToIdConverter.json("models/addition")
                                .listMatchingResources(shared.resourceManager())
                                .keySet().stream()
                                .map(file -> Identifier.fromNamespaceAndPath(file.getNamespace(),
                                        file.getPath().substring("models/".length(), file.getPath().length() - ".json".length())))
                                .toList(), executor),
                (ids, context) -> ids.forEach(id -> context.addModel(
                        KEYS.computeIfAbsent(id, k -> ExtraModelKey.create(k::toString)),
                        SimpleUnbakedExtraModel.blockStateModel(id))));
    }

    public static List<BlockStateModelPart> parts(MEGAAddition addition) {
        List<BlockStateModelPart> parts = new ArrayList<>();
        var key = addition.model().map(KEYS::get).orElse(null);
        if (key != null) {
            var model = Minecraft.getInstance().getModelManager().getModel(key);
            if (model != null) model.collectParts(RandomSource.create(42), parts);
        }
        return parts;
    }

    public static void submit(List<List<BlockStateModelPart>> models, long seed, PoseStack poseStack,
                              OrderedSubmitNodeCollector collector, int lightCoords) {
        RandomSource random = RandomSource.create(seed);
        int n = 0;
        for (List<BlockStateModelPart> parts : models) {
            n++;
            poseStack.pushPose();
            poseStack.translate(0.12f + Mth.frac(n * 0.819f) * 0.76f,
                    0.12f + Mth.frac(n * 0.671f) * 0.66f,
                    0.12f + Mth.frac(n * 0.550f) * 0.76f);
            poseStack.mulPose(Axis.YP.rotationDegrees(random.nextFloat() * 360));
            poseStack.mulPose(Axis.XP.rotationDegrees(random.nextFloat() * 360));
            poseStack.scale(0.25f, 0.25f, 0.25f);
            poseStack.translate(-0.5f, -0.5f, -0.5f);
            collector.submitBlockModel(poseStack, RenderTypes.cutoutMovingBlock(), parts,
                    new int[0], lightCoords, OverlayTexture.NO_OVERLAY, 0);
            poseStack.popPose();
        }
    }
}