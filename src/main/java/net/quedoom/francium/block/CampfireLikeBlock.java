package net.quedoom.francium.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.crafting.RecipePropertySet;
import net.minecraft.world.level.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.quedoom.francium.util.SetBlocker;
import org.jspecify.annotations.Nullable;

public abstract class CampfireLikeBlock extends BaseEntityBlock implements SetBlocker {
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    public static final BooleanProperty SIGNAL_FIRE = BlockStateProperties.SIGNAL_FIRE;
    public static final VoxelShape SHAPE = Block.column(16.0F, 0.0F, 7.0F);
    public static final VoxelShape SHAPE_VIRTUAL_POST = Block.column((double) 4.0F, (double) 0.0F, (double) 16.0F);

    protected final boolean spawnParticles;
    protected final int fireDamage;
    protected final boolean hasSignalFire;

    public CampfireLikeBlock(final boolean hasSignalFire, final boolean spawnParticles, final int fireDamage, Properties properties) {
        super(properties);
        this.spawnParticles = spawnParticles;
        this.fireDamage = fireDamage;
        this.hasSignalFire = hasSignalFire;
        this.registerDefaultState(this.getStateDefinition().any().setValue(LIT, false).setValue(FACING, Direction.NORTH).setValue(WATERLOGGED, false).setValue(SIGNAL_FIRE, false));
    }

    @Override
    public void destroy(LevelAccessor level, BlockPos pos, BlockState state) {
        ((Level) level).setBlockAndUpdate(pos, Blocks.CAMPFIRE.defaultBlockState().setValue(BlockStateProperties.LIT, state.getValue(BlockStateProperties.LIT)).setValue(HorizontalDirectionalBlock.FACING, state.getValue(HorizontalDirectionalBlock.FACING)));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LIT, FACING, WATERLOGGED, SIGNAL_FIRE);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        boolean lit = state.getValue(LIT);
        if (itemStack.is(ItemTags.SHOVELS)) {
            if (lit) {
                level.setBlockAndUpdate(pos, state.setValue(BlockStateProperties.LIT, false));
                level.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.PLAYERS, 1, 1);
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.PASS;
    }


    protected boolean isPathfindable(final BlockState state, final PathComputationType type) {
        return false;
    }

    public static boolean canLight(final BlockState state) {
        return state.is(BlockTags.CAMPFIRES, (s) -> s.hasProperty(WATERLOGGED) && s.hasProperty(LIT)) && !(Boolean) state.getValue(WATERLOGGED) && !(Boolean) state.getValue(LIT);
    }

    protected void entityInside(final BlockState state, final Level level, final BlockPos pos, final Entity entity, final InsideBlockEffectApplier effectApplier, final boolean isPrecise) {
        if ((Boolean) state.getValue(LIT) && entity instanceof LivingEntity) {
            entity.hurt(level.damageSources().campfire(), this.fireDamage);
        }

        super.entityInside(state, level, pos, entity, effectApplier, isPrecise);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(final BlockPlaceContext context) {
        LevelAccessor level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        boolean replacedWater = level.getFluidState(pos).is(Fluids.WATER);
        return this.defaultBlockState()
                .setValue(WATERLOGGED, replacedWater)
                .setValue(SIGNAL_FIRE, hasSignalFire && this.isSmokeSource(level.getBlockState(pos.below())))
                .setValue(LIT, !replacedWater)
                .setValue(FACING, context.getHorizontalDirection());
    }

    @Override
    protected BlockState updateShape(
            final BlockState state,
            final LevelReader level,
            final ScheduledTickAccess ticks,
            final BlockPos pos,
            final Direction directionToNeighbour,
            final BlockPos neighbourPos,
            final BlockState neighbourState,
            final RandomSource random
    ) {
        if (state.getValue(WATERLOGGED)) {
            ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }

        return hasSignalFire ? directionToNeighbour == Direction.DOWN
                ? state.setValue(SIGNAL_FIRE, this.isSmokeSource(neighbourState))
                : super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random)
                : super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
    }

    private boolean isSmokeSource(final BlockState blockState) {
        return blockState.is(Blocks.HAY_BLOCK);
    }

    protected VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
        return SHAPE;
    }

    public void animateTick(final BlockState state, final Level level, final BlockPos pos, final RandomSource random) {
        if ((Boolean) state.getValue(LIT)) {
            if (random.nextInt(10) == 0) {
                level.playLocalSound((double) pos.getX() + (double) 0.5F, (double) pos.getY() + (double) 0.5F, (double) pos.getZ() + (double) 0.5F, SoundEvents.CAMPFIRE_CRACKLE, SoundSource.BLOCKS, 0.5F + random.nextFloat(), random.nextFloat() * 0.7F + 0.6F, false);
            }

            if (this.spawnParticles && random.nextInt(5) == 0) {
                for (int i = 0; i < random.nextInt(1) + 1; ++i) {
                    level.addParticle(ParticleTypes.LAVA, (double) pos.getX() + (double) 0.5F, (double) pos.getY() + (double) 0.5F, (double) pos.getZ() + (double) 0.5F, (double) (random.nextFloat() / 2.0F), 5.0E-5, (double) (random.nextFloat() / 2.0F));
                }
            }

        }
    }

    public static void dowse(final @Nullable Entity source, final LevelAccessor level, final BlockPos pos, final BlockState state) {
        if (level.isClientSide()) {
            for (int j = 0; j < 20; j++) {
                makeParticles((Level)level, pos, ((CampfireLikeBlock) state.getBlock()).hasSignalFire && state.getValue(SIGNAL_FIRE), true);
            }
        }

        level.gameEvent(source, GameEvent.BLOCK_CHANGE, pos);
    }

    public boolean placeLiquid(final LevelAccessor level, final BlockPos pos, final BlockState state, final FluidState fluidState) {
        if (!(Boolean) state.getValue(BlockStateProperties.WATERLOGGED) && fluidState.is(Fluids.WATER)) {
            boolean isLit = (Boolean) state.getValue(LIT);
            if (isLit) {
                if (!level.isClientSide()) {
                    level.playSound((Entity) null, pos, SoundEvents.GENERIC_EXTINGUISH_FIRE, SoundSource.BLOCKS, 1.0F, 1.0F);
                }

                dowse((Entity) null, level, pos, state);
            }

            level.setBlock(pos, (BlockState) ((BlockState) state.setValue(WATERLOGGED, true)).setValue(LIT, false), 3);
            level.scheduleTick(pos, fluidState.getType(), fluidState.getType().getTickDelay(level));
            return true;
        } else {
            return false;
        }
    }

    protected void onProjectileHit(final Level level, final BlockState state, final BlockHitResult blockHit, final Projectile projectile) {
        BlockPos pos = blockHit.getBlockPos();
        if (level instanceof ServerLevel serverLevel) {
            if (projectile.isOnFire() && projectile.mayInteract(serverLevel, pos) && !(Boolean) state.getValue(LIT) && !(Boolean) state.getValue(WATERLOGGED)) {
                level.setBlock(pos, (BlockState) state.setValue(BlockStateProperties.LIT, true), 11);
            }
        }

    }

    public static void makeParticles(final Level level, final BlockPos pos, final boolean couldBeSignalFire, final boolean smoking) {
        boolean isSignalFire = ((CampfireLikeBlock) level.getBlockState(pos).getBlock()).hasSignalFire && couldBeSignalFire;
        RandomSource random = level.getRandom();
        SimpleParticleType smokeParticle = isSignalFire ? ParticleTypes.CAMPFIRE_SIGNAL_SMOKE : ParticleTypes.CAMPFIRE_COSY_SMOKE;
        level.addAlwaysVisibleParticle(
                smokeParticle,
                true,
                pos.getX() + 0.5 + random.nextDouble() / 3.0 * (random.nextBoolean() ? 1 : -1),
                pos.getY() + random.nextDouble() + random.nextDouble(),
                pos.getZ() + 0.5 + random.nextDouble() / 3.0 * (random.nextBoolean() ? 1 : -1),
                0.0,
                0.07,
                0.0
        );
        if (smoking) {
            level.addParticle(
                    ParticleTypes.SMOKE,
                    pos.getX() + 0.5 + random.nextDouble() / 4.0 * (random.nextBoolean() ? 1 : -1),
                    pos.getY() + 0.4,
                    pos.getZ() + 0.5 + random.nextDouble() / 4.0 * (random.nextBoolean() ? 1 : -1),
                    0.0,
                    0.005,
                    0.0
            );
        }
    }

    public static boolean isSmokeyPos(final Level level, final BlockPos pos) {
        for (int i = 1; i <= 5; ++i) {
            BlockPos posToCheck = pos.below(i);
            BlockState blockState = level.getBlockState(posToCheck);
            if (isLitCampfire(blockState)) {
                return true;
            }

            boolean smokeBlocked = Shapes.joinIsNotEmpty(SHAPE_VIRTUAL_POST, blockState.getCollisionShape(level, pos, CollisionContext.empty()), BooleanOp.AND);
            if (smokeBlocked) {
                BlockState belowState = level.getBlockState(posToCheck.below());
                return isLitCampfire(belowState);
            }
        }

        return false;
    }

    public static boolean isLitCampfire(final BlockState blockState) {
        return blockState.hasProperty(LIT) && blockState.is(BlockTags.CAMPFIRES) && (Boolean) blockState.getValue(LIT);
    }

    protected FluidState getFluidState(final BlockState state) {
        return (Boolean) state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    protected BlockState rotate(final BlockState state, final Rotation rotation) {
        return (BlockState) state.setValue(FACING, rotation.rotate((Direction) state.getValue(FACING)));
    }
}
