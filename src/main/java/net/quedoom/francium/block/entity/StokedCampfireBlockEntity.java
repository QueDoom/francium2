package net.quedoom.francium.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.Francium;
import net.quedoom.francium.api.prickle.FranciumConfigManager;
import net.quedoom.francium.block.CampfireLikeBlock;
import net.quedoom.francium.init.ModBlockEntities;
import net.quedoom.francium.util.Blowable;
import net.quedoom.quet.init.QueTBlock;

public class StokedCampfireBlockEntity extends CampfireLikeBlockEntity implements Blowable {
    private int stokedTimer = 0;

    public StokedCampfireBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.STOKED_CAMPFIRE, 2, worldPosition, blockState);
    }

    public static void cookTick(
            final ServerLevel level,
            final BlockPos pos,
            final BlockState state,
            final StokedCampfireBlockEntity entity,
            final RecipeManager.CachedCheck<SingleRecipeInput, CampfireCookingRecipe> recipeCache
    ) {
        CampfireLikeBlockEntity.cookTick(level, pos, state, entity, recipeCache);

        if (entity.stokedTimer > FranciumConfigManager.CONFIG.stoked_fire_time) {
            Direction facing = state.getValue(CampfireLikeBlock.FACING);
            level.setBlockAndUpdate(pos, Blocks.CAMPFIRE.defaultBlockState().setValue(CampfireBlock.LIT, true).setValue(CampfireLikeBlock.FACING, facing));
            QueTBlock.setChangedAndComparator(level, pos, state);
        }

        entity.stokedTimer = entity.stokedTimer + 1;
    }

    public void addTime(int time) {
        this.stokedTimer = Math.clamp(this.stokedTimer - time, 0, FranciumConfigManager.CONFIG.stoked_fire_time);
    }

    public int getProgress() {
        return this.stokedTimer;
    }

    @Override
    public void francium2$blow(Level level, BlockPos pos) {
        if (Math.random() <= FranciumConfigManager.CONFIG.stoked_fire_chance)
            addTime(FranciumConfigManager.CONFIG.stoked_fire_blow_adding);
    }
}
