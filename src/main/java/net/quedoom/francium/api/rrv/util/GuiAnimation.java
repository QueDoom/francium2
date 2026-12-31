package net.quedoom.francium.api.rrv.util;

import cc.cassian.rrv.common.recipe.rendering.AnimationTicker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public final class GuiAnimation {
    public static void frames(GuiGraphicsExtractor graphics, Identifier texture, int x, int y,
                              int frameWidth, int frameHeight, int frameCount,
                              int textureWidth, int textureHeight, float progress) {
        int frame = Mth.clamp((int) (progress * frameCount), 0, frameCount - 1);
        graphics.blit(RenderPipelines.GUI_TEXTURED, texture, x, y, frame * frameWidth, 0, frameWidth, frameHeight, textureWidth, textureHeight);
    }
    public static void frames(GuiGraphicsExtractor graphics, Identifier texture, int x, int y,
                              int frameWidth, int frameHeight, int frameCount,
                              int textureWidth, int textureHeight, AnimationTicker ticker) {
        frames(graphics, texture, x, y, frameWidth, frameHeight, frameCount, textureWidth, textureHeight, (float) ticker.getTick() / ticker.getDuration());
    }

    public static void progress(GuiGraphicsExtractor graphics, Identifier texture, int x, int y,
                                int u, int v, int fullWidth, int height,
                                int textureWidth, int textureHeight, float progress) {
        int w = Math.round(Mth.clamp(progress, 0f, 1f) * fullWidth);
        if (w <= 0) return;
        graphics.blit(RenderPipelines.GUI_TEXTURED, texture, x, y, u, v, w, height, textureWidth, textureHeight);
    }
}