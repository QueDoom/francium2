package net.quedoom.francium.item.render;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemModels;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.resources.model.ResolvableModel;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.quedoom.francium.Francium;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4fc;

public record AnimatedItemModel(ItemModel delegate) implements ItemModel {
    @Override
    public void update(ItemStackRenderState state, ItemStack stack, ItemModelResolver resolver,
                       ItemDisplayContext ctx, @Nullable ClientLevel level,
                       @Nullable ItemOwner owner, int seed) {
        delegate.update(state, stack, resolver, ctx, level, owner, seed);
        state.setAnimated();
    }

    public record Unbaked(ItemModel.Unbaked child) implements ItemModel.Unbaked {
        public static final MapCodec<Unbaked> MAP_CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
            ItemModels.CODEC.fieldOf("model").forGetter(Unbaked::child)
        ).apply(i, Unbaked::new));

        @Override public MapCodec<Unbaked> type() { return MAP_CODEC; }

        @Override
        public ItemModel bake(BakingContext context, Matrix4fc transformation) {
            return new AnimatedItemModel(child.bake(context, transformation));
        }

        @Override
        public void resolveDependencies(Resolver resolver) {
            child.resolveDependencies(resolver);
        }
    }
}