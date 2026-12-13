package net.quedoom.francium.api.rrv;

import cc.cassian.rrv.api.ReliableRecipeViewerPlugin;
import cc.cassian.rrv.api.recipe.ItemView;
import cc.cassian.rrv.common.recipe.ServerRecipeManager;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeSerializers;
import net.minecraft.world.item.crafting.RecipeType;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModRecipeTypes;
import net.quedoom.quet.init.ModRegistrator;

public class FranciumRRVIntegration implements ReliableRecipeViewerPlugin {
    public static final Identifier WIDGETS = Francium.of("textures/rrv/francium2_widgets.png");
    public static final Identifier STOKED_CAMPFIRE_WIDGET = Francium.of("textures/rrv/stoked_campfire_widget.png");

    @Override
    public void onIntegrationInitialize() {
        ServerRecipeManager.INSTANCE.synchronizeRecipeType(ModRecipeTypes.WOODEN_MERGING_SERIALIZER, ModRecipeTypes.WOODEN_MERGING);
        ServerRecipeManager.INSTANCE.synchronizeRecipeType(ModRecipeTypes.DEEP_MERGING_SERIALIZER, ModRecipeTypes.DEEP_MERGING);
        ServerRecipeManager.INSTANCE.synchronizeRecipeType(ModRecipeTypes.GLUE_MIXING_SERIALIZER, ModRecipeTypes.GLUE_MIXING);
        ServerRecipeManager.INSTANCE.synchronizeRecipeType(ModRecipeTypes.BASIC_ANVIL_PRESSING_SERIALIZER, ModRecipeTypes.BASIC_ANVIL_PRESSING);
        ServerRecipeManager.INSTANCE.synchronizeRecipeType(ModRecipeTypes.TWO_BLOCK_ANVIL_PRESSING_SERIALIZER, ModRecipeTypes.TWO_BLOCK_ANVIL_PRESSING);
        ServerRecipeManager.INSTANCE.synchronizeRecipeType(ModRecipeTypes.BURNING_SERIALIZER, ModRecipeTypes.BURNING);
        ServerRecipeManager.INSTANCE.synchronizeRecipeType(ModRecipeTypes.BLOWING_SERIALIZER, ModRecipeTypes.BLOWING);
        ServerRecipeManager.INSTANCE.synchronizeRecipeType(ModRecipeTypes.OBSIDIAN_MIXING_SERIALIZER, ModRecipeTypes.OBSIDIAN_MIXING);
        ServerRecipeManager.INSTANCE.synchronizeRecipeType(ModRecipeTypes.BEDROCK_MIXING_SERIALIZER, ModRecipeTypes.BEDROCK_MIXING);
        ServerRecipeManager.INSTANCE.synchronizeRecipeType(ModRecipeTypes.BEDROCK_CRUSHING_SERIALIZER, ModRecipeTypes.BEDROCK_CRUSHING);
        ServerRecipeManager.INSTANCE.synchronizeRecipeType(ModRecipeTypes.CHISELING_SERIALIZER, ModRecipeTypes.CHISELING);
        ServerRecipeManager.INSTANCE.synchronizeRecipeType(ModRecipeTypes.BRICK_OVEN_SERIALIZER, ModRecipeTypes.BRICK_OVEN);
        ServerRecipeManager.INSTANCE.synchronizeRecipeType(CampfireCookingRecipe.SERIALIZER, RecipeType.CAMPFIRE_COOKING);



    }
}
