package net.quedoom.francium.mixin;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;
import net.quedoom.francium.init.ModComponents;
import net.quedoom.francium.item.ItemFlipHeight;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiGraphicsExtractor.class)
public abstract class GuiGraphicsExtractorMixin {
    @Inject(
            method = "itemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V",
            at = @At("TAIL")
    )
    private void drawFlipBonus(Font font, ItemStack itemStack, int x, int y, String countText, CallbackInfo ci) {
        ItemFlipHeight height = itemStack.get(ModComponents.FLIP_HEIGHT);
        if (height == null || !height.hasBonus()) return;

        GuiGraphicsExtractor graphics = (GuiGraphicsExtractor) (Object) this;
        String text = "x%.0f".formatted(height.flipHeight());

        graphics.pose().pushMatrix();
        graphics.pose().translate(x + 1, y + 1);
        graphics.pose().scale(0.6F, 0.6F);
        graphics.text(font, text, 0, 0, 0xFFFFD83A, true);
        graphics.pose().popMatrix();
    }
}