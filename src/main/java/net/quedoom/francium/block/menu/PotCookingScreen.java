package net.quedoom.francium.block.menu;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.entity.player.Inventory;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.rrv.util.GuiAnimation;
import net.quedoom.francium.util.soup.Soup;

import java.util.List;

public class PotCookingScreen extends AbstractContainerScreen<PotCookingMenu> {
    private static final Identifier CONTAINER_BACKGROUND = Francium.of("textures/gui/pot_campfire.png");
    private static final Identifier CAMPFIRE =
            Francium.of("textures/gui/sprites/campfire_widget.png");
    public static final Identifier PROGRESS_ARROW =
            Francium.of("textures/gui/sprites/campfire_pot/progress_arrow.png");

    private static final int CAMPFIRE_WIDTH = 32, CAMPFIRE_HEIGHT = 38, FRAMES = 8,
            ARROW_WIDTH = 100, ARROW_HEIGHT = 8;

    private static final int SOUP_X = 120, SOUP_Y = 26,
            SOUP_WIDTH = 20, SOUP_HEIGHT = 52, LAYER_HEIGHT = 2;

    private static final long BURN_MS = 800;

    private static long start = Util.getMillis();

    public PotCookingScreen(PotCookingMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractBackground(graphics, mouseX, mouseY, a);
        int xo = (this.width - this.imageWidth) / 2;
        int yo = (this.height - this.imageHeight) / 2;
        graphics.blit(RenderPipelines.GUI_TEXTURED, CONTAINER_BACKGROUND, xo, yo, 0, 0, this.imageWidth, this.imageHeight, 256, 256);
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractRenderState(graphics, mouseX, mouseY, a);

        long elapsed = Util.getMillis() - start;
        float loop = (elapsed % BURN_MS) / (float) BURN_MS;

        GuiAnimation.frames(graphics, CAMPFIRE,
                this.leftPos + 37, this.topPos + 45,
                CAMPFIRE_WIDTH, CAMPFIRE_HEIGHT, FRAMES,
                CAMPFIRE_WIDTH * FRAMES, CAMPFIRE_HEIGHT,
                loop);

        this.extractSoups(graphics);
    }

    private void extractSoups(GuiGraphicsExtractor graphics) {
        List<Soup> soups = this.menu.getSoups();
        int x = this.leftPos + SOUP_X;
        int bottom = this.topPos + SOUP_Y + SOUP_HEIGHT;

        for (int i = 0; i < soups.size(); i++) {
            int y1 = bottom - i * LAYER_HEIGHT;
            int y0 = y1 - LAYER_HEIGHT;
            float v0 = (y0 - (bottom - SOUP_HEIGHT)) / (float) SOUP_HEIGHT;
            float v1 = (y1 - (bottom - SOUP_HEIGHT)) / (float) SOUP_HEIGHT;

            graphics.blit(soups.get(i).texture(), x, y0, x + SOUP_WIDTH, y1, 0f, 1f, v0, v1);
        }
    }
}