package net.quedoom.francium.datagen.model;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.BlockModelDefinitionGenerator;
import net.minecraft.client.data.models.blockstates.ConditionBuilder;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.*;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModModels;
import net.quedoom.francium.init.ModProperties;
import net.quedoom.quet.datagen.models.QTBlockModelGenerators;

import java.util.Optional;

public record FranciumBlockModelGenerators(BlockModelGenerators vanilla, QTBlockModelGenerators qt) {
    public static ConditionBuilder condition() {
        return new ConditionBuilder();
    }


//    private static BlockModelDefinitionGenerator createEighthsEatableOctantBlockStates(Block item, Identifier id) {
//        MultiVariant model = BlockModelGenerators.plainVariant(id);
//
//        return MultiVariantGenerator.dispatch(item, model)
//                .with(PropertyDispatch.initial(ModProperties.NORTH_EAST_UP, ModProperties.NORTH_WEST_UP, ModProperties.SOUTH_EAST_UP, ModProperties.SOUTH_WEST_DOWN))
//    }
}
