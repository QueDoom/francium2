package net.quedoom.francium.block.menu;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.entity.player.Inventory;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.rrv.util.GuiAnimation;

public class PotCookingScreen extends AbstractContainerScreen<PotCookingMenu> {
    private static final Identifier CAMPFIRE =
            Francium.of("textures/gui/sprites/campfire_widget.png");
    public static final Identifier PROGRESS_ARROW =
            Francium.of("textures/gui/sprites/campfire_pot/progress_arrow.png");

    private static final int CAMPFIRE_WIDTH = 32, CAMPFIRE_HEIGHT = 38, FRAMES = 8,
                             ARROW_WIDTH = 100, ARROW_HEIGHT = 8;

    private static final long BURN_MS = 800;

    private static long start = Util.getMillis();

    public PotCookingScreen(PotCookingMenu menu, Inventory inventory) {
        super(menu, inventory, Francium.translatable("title", "pot_cooking"));
    }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractRenderState(graphics, mouseX, mouseY, a);

        long elapsed = Util.getMillis() - start;
        float loop = (elapsed % CAMPFIRE_WIDTH) / (float) BURN_MS;

        GuiAnimation.frames(graphics, CAMPFIRE,
                37, 47,
                CAMPFIRE_WIDTH, CAMPFIRE_HEIGHT, FRAMES,
                CAMPFIRE_WIDTH * FRAMES, CAMPFIRE_HEIGHT,
                loop);
    }
}
