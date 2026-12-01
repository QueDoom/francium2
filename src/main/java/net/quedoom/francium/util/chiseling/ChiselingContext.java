package net.quedoom.francium.util.chiseling;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.quedoom.francium.recipe.ChiselingRecipe;

import java.util.Optional;

public record ChiselingContext(
        ServerLevel level, BlockPos pos, BlockState state, ItemStack stack,
        ServerPlayer player, ChiselingOptions options, Optional<ChiselingRecipe> recipe) {
}
