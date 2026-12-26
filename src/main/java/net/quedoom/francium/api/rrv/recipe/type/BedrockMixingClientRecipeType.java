package net.quedoom.francium.api.rrv.recipe.type;

import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.recipe.BedrockMixerRecipe;
import net.quedoom.quet.api.rrv.ReliableClientRecipeTypeHelper;

import java.util.List;

public class BedrockMixingClientRecipeType extends ReliableClientRecipeTypeHelper {
    public static final BedrockMixingClientRecipeType INSTANCE = new BedrockMixingClientRecipeType();

    protected BedrockMixingClientRecipeType() {
        super(
                BedrockMixerRecipe.Type.ID, List.of(ModBlocks.BEDROCK_MIXER.asItem().getDefaultInstance()),
                84, 92
        );
    }

    @Override
    protected String namespace() {
        return Francium.MOD_ID;
    }

}
