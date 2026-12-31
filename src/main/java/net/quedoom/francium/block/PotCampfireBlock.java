package net.quedoom.francium.block;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.quedoom.francium.block.entity.PotCampfireBlockEntity;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.util.SetBlocker;
import org.jspecify.annotations.Nullable;

public class PotCampfireBlock extends CampfireLikeBlock {
    public static final MapCodec<PotCampfireBlock> CODEC = RecordCodecBuilder.mapCodec ((i) -> i.group(Codec.BOOL.fieldOf("spawn_particles").forGetter(b -> b.spawnParticles), Codec.intRange(0, 1000).fieldOf("fire_damage").forGetter((b) -> b.fireDamage), propertiesCodec()).apply(i, PotCampfireBlock::new));

    public PotCampfireBlock(final boolean spawnParticles, final int fireDamage, Properties properties) {
        super(false, spawnParticles, fireDamage, properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    public void place(Level level, BlockPos pos, BlockState state) {
        level.setBlockAndUpdate(pos, ModBlocks.POT_CAMPFIRE.defaultBlockState().setValue(LIT, state.getValue(LIT)).setValue(FACING, state.getValue(FACING)).setValue(WATERLOGGED, state.getValue(CampfireBlock.WATERLOGGED)).setValue(SIGNAL_FIRE, state.getValue(CampfireBlock.SIGNAL_FIRE)));
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new PotCampfireBlockEntity(worldPosition, blockState);
    }
}
