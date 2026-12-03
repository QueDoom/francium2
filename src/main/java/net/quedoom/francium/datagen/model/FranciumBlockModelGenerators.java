package net.quedoom.francium.datagen.model;

import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.*;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModModels;
import net.quedoom.francium.init.ModProperties;
import net.quedoom.quet.datagen.models.QTBlockModelGenerators;

import java.util.Optional;

public record FranciumBlockModelGenerators(BlockModelGenerators vanilla, QTBlockModelGenerators qt) {
    public static ConditionBuilder condition() {
        return new ConditionBuilder();
    }


//    private static BlockModelDefinitionGenerator createEighthsEatableOctantBlockStates(Block chisel, Identifier id) {
//        MultiVariant model = BlockModelGenerators.plainVariant(id);
//
//        return MultiVariantGenerator.dispatch(chisel, model)
//                .with(PropertyDispatch.initial(ModProperties.NORTH_EAST_UP, ModProperties.NORTH_WEST_UP, ModProperties.SOUTH_EAST_UP, ModProperties.SOUTH_WEST_DOWN))
//    }

    public void createObserverLikeWithoutPower(Block block) {
        Material front = TextureMapping.getBlockTexture(block, "_front");
        Material back  = TextureMapping.getBlockTexture(block, "_back");
        Material side  = TextureMapping.getBlockTexture(block, "_side");
        Material top   = TextureMapping.getBlockTexture(block, "_top");

        TextureMapping mapping = new TextureMapping()
                .put(TextureSlot.NORTH, front)
                .put(TextureSlot.SOUTH, back)
                .put(TextureSlot.EAST, side)
                .put(TextureSlot.WEST, side)
                .put(TextureSlot.UP, top)
                .put(TextureSlot.DOWN, top)
                .put(TextureSlot.PARTICLE, top);

        Identifier model = ModelTemplates.CUBE.create(block, mapping, vanilla.modelOutput);

        vanilla.blockStateOutput.accept(
                BlockModelGenerators.createSimpleBlock(block, BlockModelGenerators.plainVariant(model))
                        .with(PropertyDispatch.modify(BlockStateProperties.FACING)
                                .select(Direction.DOWN, BlockModelGenerators.X_ROT_90)
                                .select(Direction.UP, BlockModelGenerators.X_ROT_270)
                                .select(Direction.NORTH, BlockModelGenerators.NOP)
                                .select(Direction.SOUTH, BlockModelGenerators.Y_ROT_180)
                                .select(Direction.WEST, BlockModelGenerators.Y_ROT_270)
                                .select(Direction.EAST, BlockModelGenerators.Y_ROT_90)));

        vanilla.registerSimpleItemModel(block, model);
    }
}
