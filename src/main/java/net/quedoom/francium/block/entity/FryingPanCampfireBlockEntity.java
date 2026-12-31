package net.quedoom.francium.block.entity;

import com.mojang.logging.LogUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Containers;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.quedoom.francium.block.FryingPanCampfireBlock;
import net.quedoom.francium.entity.FlippingItemEntity;
import net.quedoom.francium.init.ModBlockEntities;
import net.quedoom.francium.init.ModComponents;
import net.quedoom.francium.item.ItemFlipHeight;
import net.quedoom.quet.block.entity.BlockEntityWithSync;
import org.slf4j.Logger;

import java.util.Optional;

public class FryingPanCampfireBlockEntity extends BlockEntityWithSync {
    public int cookingProgress = 0;
    public int cookingTime = 0;

    public FryingPanCampfireBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.FRYING_PAN_CAMPFIRE, worldPosition, blockState);
    }
    public static void tick(final ServerLevel level, final BlockPos pos, final BlockState state, final FryingPanCampfireBlockEntity entity, final RecipeManager.CachedCheck<SingleRecipeInput, CampfireCookingRecipe> recipeCache) {
        if (!state.getValue(FryingPanCampfireBlock.HAS_ITEM)) {
            entity.resetCooking();
            return;
        }

        FlippingItemEntity flipper = FryingPanCampfireBlock.findFlipper(level, pos);
        if (flipper == null) return;
        if (!flipper.isNearPan()) return;

        ItemStack stack = flipper.getItem();
        SingleRecipeInput input = new SingleRecipeInput(stack);
        Optional<RecipeHolder<CampfireCookingRecipe>> recipe = recipeCache.getRecipeFor(input, level);
        if (recipe.isEmpty()) {
            entity.resetCooking();
            return;
        }

        entity.cookingTime = recipe.get().value().cookingTime();
        entity.cookingProgress++;
        if (entity.cookingProgress < entity.cookingTime) {
            entity.setChanged();
            return;
        }

        ItemStack result = recipe.get().value().assemble(input).copy();
        if (result.isItemEnabled(level.enabledFeatures())) {
            ItemFlipHeight height = new ItemFlipHeight(Math.round(flipper.getFlipHeight() * 0.85F * 4.0F) / 4.0F);
            result.set(ModComponents.FLIP_HEIGHT, height);

            FoodProperties food = result.get(DataComponents.FOOD);
            if (food != null && height.hasBonus()) {
                float bonus = height.flipHeight();
                result.set(DataComponents.FOOD, new FoodProperties(
                        Math.max(1, Math.round(food.nutrition() * bonus)),
                        food.saturation() * bonus,
                        food.canAlwaysEat()
                ));
            }

            flipper.setItem(result);
        }
        entity.resetCooking();
    }

    private void resetCooking() {
        if (this.cookingProgress != 0) {
            this.cookingProgress = 0;
            this.setChanged();
        }
    }
}
