package net.quedoom.francium.item.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModItemModels;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;

import java.util.function.Consumer;

public class SpinningItemRenderer implements SpecialModelRenderer<Void> {
    private final float degreesPerSecond;
    private final long switchMillis;
    private final RandomSource random = RandomSource.create();

    private final Quaternionf orientation = new Quaternionf();
    private final Vector3f axis = randomAxis();
    private final Vector3f targetAxis = new Vector3f(axis);
    private long lastMillis = Util.getMillis();
    private long nextSwitch;
    private Identifier model;

    private final ItemStackRenderState state = new ItemStackRenderState();

    public SpinningItemRenderer(Identifier model, float degreesPerSecond, float switchSeconds) {
        this.degreesPerSecond = degreesPerSecond;
        this.switchMillis = (long) (switchSeconds * 1000);
        this.nextSwitch = lastMillis + switchMillis;
        this.model = model;
    }

    private Vector3f randomAxis() {
        Vector3f v;
        do {
            v = new Vector3f(random.nextFloat() * 2 - 1, random.nextFloat() * 2 - 1, random.nextFloat() * 2 - 1);
        } while (v.lengthSquared() < 0.01f);
        return v.normalize();
    }

    private void spin() {
        long now = Util.getMillis();
        if (now == lastMillis) return;
        float dt = (now - lastMillis) / 1000f;
        lastMillis = now;

        if (now >= nextSwitch) {
            targetAxis.set(randomAxis());
            nextSwitch = now + switchMillis;
        }

        axis.lerp(targetAxis, Math.min(1f, dt * 1.5f)).normalize();

        Quaternionf delta = new Quaternionf().rotationAxis((float) Math.toRadians(degreesPerSecond * dt), axis);
        delta.mul(orientation, orientation).normalize();
    }

    @Override
    public void submit(@org.jspecify.annotations.Nullable Void argument, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor) {
        spin();

        state.clear();
        ModItemModels.getModel(this.model)
                .update(state, ItemStack.EMPTY, Minecraft.getInstance().getItemModelResolver(),
                        ItemDisplayContext.NONE, null, null, 0);

        poseStack.pushPose();
        poseStack.translate(0.5f, 0.6f, 0.5f);
        poseStack.mulPose(orientation);
        poseStack.translate(-0.5f, -0.6f, -0.5f);
        poseStack.translate(0.5f, 0.5f, 0.5f);

        state.submit(poseStack, submitNodeCollector, lightCoords, overlayCoords, outlineColor);

        poseStack.popPose();
    }

    @Override
    public void getExtents(Consumer<Vector3fc> output) {
        output.accept(new Vector3f(0, 0, 0));
        output.accept(new Vector3f(1, 1.2f, 1));
    }

    @Override
    public @Nullable Void extractArgument(ItemStack stack) {
        return null;
    }

    public record Unbaked(Identifier model, float speed, float switchSeconds) implements SpecialModelRenderer.Unbaked<Void> {
        public static final MapCodec<Unbaked> MAP_CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                Identifier.CODEC.fieldOf("model").forGetter(Unbaked::model),
                Codec.FLOAT.optionalFieldOf("speed", 30f).forGetter(Unbaked::speed),
                Codec.FLOAT.optionalFieldOf("switch_seconds", 4f).forGetter(Unbaked::switchSeconds)
        ).apply(i, Unbaked::new));

        @Override
        public MapCodec<Unbaked> type() {
            return MAP_CODEC;
        }

        @Override
        public SpinningItemRenderer bake(SpecialModelRenderer.BakingContext context) {
            return new SpinningItemRenderer(model, speed, switchSeconds);
        }
    }
}
