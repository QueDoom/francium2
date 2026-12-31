package net.quedoom.francium.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.quedoom.francium.block.BrickOvenBlock;
import net.quedoom.francium.init.ModBlockEntities;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.recipe.BrickOvenRecipe;
import net.quedoom.quet.block.entity.SingleItemBlockEntity;

import java.util.Optional;

public class BrickOvenBlockEntity extends SingleItemBlockEntity {
    public int progress = 0;

    public BrickOvenBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.BRICK_OVEN, worldPosition, blockState);
    }

    public static void tick(ServerLevel level, BlockPos pos, BlockState state, BrickOvenBlockEntity blockEntity) {
        if (level.getBlockState(pos.below()).is(ModBlocks.STOKED_CAMPFIRE)) {
            Optional<RecipeHolder<BrickOvenRecipe>> brickHolderOptional = BrickOvenRecipe.findAndCampfire(level, blockEntity.getTheItem());
            brickHolderOptional.ifPresentOrElse(brickOvenRecipeRecipeHolder -> {
                blockEntity.progress += 1;
                if (blockEntity.progress >= brickOvenRecipeRecipeHolder.value().cookingTime()) {
                    blockEntity.setTheItem(brickOvenRecipeRecipeHolder.value().result().create());
                    blockEntity.progress = 0;
                }
                blockEntity.setChanged();
            }, () -> {
                if (blockEntity.progress != 0) {
                    blockEntity.setChanged();
                }
                blockEntity.progress = 0;
            });
        } else {
            blockEntity.progress = 0;
        }
        boolean currentProperty = state.getValue(BrickOvenBlock.LIT);
        boolean shouldBeLit = blockEntity.progress > 0;
        if (currentProperty != shouldBeLit)
            level.setBlockAndUpdate(pos, state.setValue(BrickOvenBlock.LIT, shouldBeLit));
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.progress = input.getIntOr("progress", 0);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("progress", progress);
    }
}
