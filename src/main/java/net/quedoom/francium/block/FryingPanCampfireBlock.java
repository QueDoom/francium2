package net.quedoom.francium.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.PrimitiveCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.quedoom.francium.block.entity.FryingPanCampfireBlockEntity;
import net.quedoom.francium.block.entity.MEGAMixerAdditivesBlockEntity;
import net.quedoom.francium.entity.FlippingItemEntity;
import net.quedoom.francium.init.ModBlockEntities;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.init.ModEntityTypes;
import net.quedoom.francium.init.ModTags;
import net.quedoom.francium.util.SetBlocker;
import org.jspecify.annotations.Nullable;

public class FryingPanCampfireBlock extends CampfireLikeBlock {
    public static final MapCodec<CampfireLikeBlock> CODEC = RecordCodecBuilder.mapCodec ((i) -> i.group(Codec.BOOL.fieldOf("spawn_particles").forGetter(b -> b.spawnParticles), Codec.intRange(0, 1000).fieldOf("fire_damage").forGetter((b) -> b.fireDamage), propertiesCodec()).apply(i, FryingPanCampfireBlock::new));
    public static final BooleanProperty HAS_ITEM = BooleanProperty.create("has_item");

    public FryingPanCampfireBlock(final boolean spawnParticles, final int fireDamage, Properties properties) {
        super(false, spawnParticles, fireDamage, properties);
        this.registerDefaultState(this.getStateDefinition().any().setValue(LIT, false).setValue(FACING, Direction.NORTH).setValue(HAS_ITEM, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(HAS_ITEM);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public void destroy(LevelAccessor level, BlockPos pos, BlockState state) {
        ((Level) level).setBlockAndUpdate(pos, Blocks.CAMPFIRE.defaultBlockState().setValue(BlockStateProperties.LIT, state.getValue(BlockStateProperties.LIT)).setValue(HorizontalDirectionalBlock.FACING, state.getValue(HorizontalDirectionalBlock.FACING)));
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new FryingPanCampfireBlockEntity(worldPosition, blockState);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        InteractionResult result = super.useItemOn(itemStack, state, level, pos, player, hand, hitResult);
        if (result != InteractionResult.PASS || itemStack.isEmpty()) {
            return result;
        }

        if (state.getValue(HAS_ITEM)) {
            return InteractionResult.PASS;
        }
        if (level instanceof ServerLevel serverLevel) {
            FlippingItemEntity flipper = new FlippingItemEntity(ModEntityTypes.FLIPPING_ITEM, level);
            flipper.setPos(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5);
            flipper.setOwner(pos);
            flipper.setItem(itemStack.copyWithCount(1));
            serverLevel.addFreshEntity(flipper);
            level.setBlock(pos, state.setValue(HAS_ITEM, true), 3);
            itemStack.consume(1, player);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> type) {
        if (level instanceof ServerLevel serverLevel) {
            if (blockState.getValue(LIT)) {
                RecipeManager.CachedCheck<SingleRecipeInput, CampfireCookingRecipe> quickCheck = RecipeManager.createCheck(RecipeType.CAMPFIRE_COOKING);
                return createTickerHelper(
                        type, ModBlockEntities.FRYING_PAN_CAMPFIRE, (innerLevel, pos, state, entity) -> FryingPanCampfireBlockEntity.tick(serverLevel, pos, state, entity, quickCheck)
                );
            }
        }
        return super.getTicker(level, blockState, type);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (level instanceof ServerLevel serverLevel) {
            FlippingItemEntity flipper = findFlipper(serverLevel, pos);
            if (flipper != null) {
                flipper.giveBack(player);
                return InteractionResult.SUCCESS;
            }
        }
        return level.isClientSide() ? InteractionResult.SUCCESS : InteractionResult.PASS;
    }

    public static @Nullable FlippingItemEntity findFlipper(ServerLevel level, BlockPos pos) {
        AABB column = new AABB(pos.getX(), pos.getY(), pos.getZ(), pos.getX() + 1, level.getMaxY() + 1, pos.getZ() + 1);
        for (FlippingItemEntity flippingItem : level.getEntitiesOfClass(FlippingItemEntity.class, column)) {
            if (flippingItem.getOwner().equals(pos)) return flippingItem;
        }
        return null;
    }

    @Override
    public void place(Level level, BlockPos pos, BlockState state) {
        level.setBlockAndUpdate(pos, ModBlocks.FRYING_PAN_CAMPFIRE.defaultBlockState().setValue(LIT, state.getValue(LIT)).setValue(FACING, state.getValue(FACING)).setValue(WATERLOGGED, state.getValue(CampfireBlock.WATERLOGGED)).setValue(SIGNAL_FIRE, state.getValue(CampfireBlock.SIGNAL_FIRE)).setValue(HAS_ITEM, false));
    }
}
