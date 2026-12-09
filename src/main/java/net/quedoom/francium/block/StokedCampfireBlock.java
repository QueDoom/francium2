package net.quedoom.francium.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.PrimitiveCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.quedoom.francium.block.entity.CampfireLikeBlockEntity;
import net.quedoom.francium.block.entity.StokedCampfireBlockEntity;
import net.quedoom.francium.init.ModBlockEntities;
import org.jspecify.annotations.Nullable;

public class StokedCampfireBlock extends CampfireLikeBlock {
    public static final MapCodec<StokedCampfireBlock> CODEC = RecordCodecBuilder.mapCodec(
            i -> i.group(
                            Codec.BOOL.fieldOf("spawn_particles").forGetter(b -> b.spawnParticles),
                            Codec.intRange(0, 1000).fieldOf("fire_damage").forGetter(b -> b.fireDamage),
                            propertiesCodec()
                    )
                    .apply(i, StokedCampfireBlock::new)
    );

    public StokedCampfireBlock(boolean spawnParticles, int fireDamage, Properties properties) {
        super(true, spawnParticles, fireDamage, properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new StokedCampfireBlockEntity(worldPosition, blockState);
    }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(final Level level, final BlockState blockState, final BlockEntityType<T> type) {
        if (level instanceof ServerLevel serverLevel) {
            if (blockState.getValue(LIT)) {
                RecipeManager.CachedCheck<SingleRecipeInput, CampfireCookingRecipe> quickCheck = RecipeManager.createCheck(RecipeType.CAMPFIRE_COOKING);
                return createTickerHelper(
                        type, ModBlockEntities.STOKED_CAMPFIRE, (innerLevel, pos, state, entity) -> StokedCampfireBlockEntity.cookTick(serverLevel, pos, state, entity, quickCheck)
                );
            } else {
                return createTickerHelper(type, ModBlockEntities.STOKED_CAMPFIRE, StokedCampfireBlockEntity::cooldownTick);
            }
        } else {
            return blockState.getValue(LIT) ? createTickerHelper(type, ModBlockEntities.STOKED_CAMPFIRE, StokedCampfireBlockEntity::particleTick) : null;
        }
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public void place(Level level, BlockPos pos, BlockState state) {
    }

    @Override
    protected InteractionResult useItemOn(
            final ItemStack itemStack,
            final BlockState state,
            final Level level,
            final BlockPos pos,
            final Player player,
            final InteractionHand hand,
            final BlockHitResult hitResult
    ) {
        if (level.getBlockEntity(pos) instanceof CampfireLikeBlockEntity campfire) {
            ItemStack itemInHand = player.getItemInHand(hand);
            if (level.recipeAccess().propertySet(RecipePropertySet.CAMPFIRE_INPUT).test(itemInHand)) {
                if (level instanceof ServerLevel serverLevel && campfire.placeFood(serverLevel, player, itemInHand)) {
                    player.awardStat(Stats.INTERACT_WITH_CAMPFIRE);
                    return InteractionResult.SUCCESS_SERVER;
                }

                return InteractionResult.CONSUME;
            }
        }

        return InteractionResult.TRY_WITH_EMPTY_HAND;
    }
}
