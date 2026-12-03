package net.quedoom.francium.api.rrv.util;

import cc.cassian.rrv.common.ReliableRecipeViewer;
import cc.cassian.rrv.common.builtin.BuiltInReliableRecipeViewerIntegration;
import cc.cassian.rrv.common.recipe.inventory.RecipeViewMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.quedoom.francium.Francium;

public class OptionalRecipeSlotRenderer implements RecipeViewMenu.OptionalSlotRenderer {
    @Override
    public void extractRenderState(GuiGraphicsExtractor guiGraphics, int mouseX, int mouseY, float partialTicks) {
        guiGraphics.blit(RenderPipelines.GUI_TEXTURED, Francium.of("textures/gui/recipe_slot.png"), -4, -4, 0, 0, 26, 26, 26, 26);
    }
}
