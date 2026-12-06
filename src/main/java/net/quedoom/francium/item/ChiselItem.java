package net.quedoom.francium.item;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.quedoom.francium.init.ModTags;
import net.quedoom.francium.recipe.ChiselingRecipe;
import net.quedoom.francium.util.chiseling.*;

import java.util.List;
import java.util.Optional;

public class ChiselItem extends Item {
    private final boolean chiselsEverything;

    public ChiselItem(boolean chiselsEverything, Properties properties) {
        super(properties);
        this.chiselsEverything = chiselsEverything;
    }

    public boolean chiselsEverything() {
        return chiselsEverything;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (!(context.getLevel() instanceof ServerLevel level)
                || !(context.getPlayer() instanceof ServerPlayer player)) {
            return InteractionResult.SUCCESS;
        }

        BlockPos pos = context.getClickedPos();
        ItemStack tool = context.getItemInHand();
        BlockState state = level.getBlockState(pos);

        ChiselingActionResult actionResult = new ChiselingActionResult();
        ChiselingContext base = ChiselingContext.create(level, pos, state, tool, player);
        Optional<RecipeHolder<ChiselingRecipe>> found = ChiselingRecipe.find(level, base);

        if (found.isEmpty()) {
            if (ChiselingRecipe.existsForBlock(level, state)) {
                return fail(level, pos);
            }
            if (!canBreak(player, level, pos)) {
                return fail(level, pos);
            }
        } else {
            if (!canInteract(player, level, pos)) {
                return fail(level, pos);
            }

            ChiselingRecipe recipe = found.get().value();
            ChiselingContext ctx = base.withRecipe(recipe);

            boolean passed = recipe.options().test(ctx);
            ChiselingResult result = passed ? recipe.successActions() : recipe.failureActions();
            if (result.actions().stream().anyMatch(chiselingAction -> chiselingAction instanceof ChiselingActionTypes.FailAction)) {
                level.playSound(null, pos, SoundEvents.FLINTANDSTEEL_USE, SoundSource.BLOCKS, 0.5f, 0.25f);
                return InteractionResult.FAIL;
            }

            if (!passed && result.actions().isEmpty()) {
                level.playSound(null, pos, SoundEvents.FLINTANDSTEEL_USE, SoundSource.BLOCKS, 0.5f, 0.25f);
                return InteractionResult.FAIL;
            }

            for (ChiselingAction action : result.actions()) {
                actionResult.apply(action.execute(ctx));
            }
        }

        ChiselItem.mixinPlace();

        List<ItemStack> drops = List.of(getDropStack(level, pos, state));
        if (actionResult.getCustomDrops()
                && actionResult.customDrops.stream().anyMatch(s -> !s.isEmpty())) {
            drops = actionResult.customDrops;
        }

        if (actionResult.getParticle())
            level.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(state));
        if (actionResult.getDestroy())
            level.removeBlock(pos, false);

        if (actionResult.getDrop()) {
            Vec3 c = pos.getCenter();
            ChiselingActionResult.Offset o = actionResult.offset;
            for (ItemStack stack : drops) {
                if (!stack.isEmpty())
                    Containers.dropItemStack(level, c.x + o.x, c.y + o.y, c.z + o.z, stack);
            }
        }

        if (actionResult.getHurt())
            tool.hurtAndBreak(1, player, context.getHand().asEquipmentSlot());
        return InteractionResult.SUCCESS_SERVER;
    }

    private static InteractionResult fail(ServerLevel level, BlockPos pos) {
        level.playSound(null, pos, SoundEvents.FLINTANDSTEEL_USE, SoundSource.BLOCKS, 0.5f, 0.25f);
        return InteractionResult.FAIL;
    }

    private static ItemStack getDropStack(ServerLevel level, BlockPos pos, BlockState state) {
        Item item = state.getBlock().asItem();
        return item == Items.AIR
                ? state.getCloneItemStack(level, pos, true)
                : item.getDefaultInstance();
    }

    public boolean canBreak(ServerPlayer player, ServerLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);

        if (state.is(ModTags.Blocks.OBSIDIAN_CHISEL_CAN_ALSO_BREAK)) return true;

        if (!this.chiselsEverything) {
            if (state.getDestroySpeed(level, pos) < 0) return false;
            if (!player.getMainHandItem().canDestroyBlock(state, level, pos, player)) return false;
        }

        if (state.isAir()) return false;
        return canInteract(player, level, pos);
    }

    private boolean canInteract(ServerPlayer player, ServerLevel level, BlockPos pos) {
        if (!player.mayInteract(level, pos)) return false;
        return !player.blockActionRestricted(level, pos, player.gameMode.getGameModeForPlayer());
    }

    // Don't mixin into this. Just make a recipe!
    private static void mixinPlace() {
    }
}
/*
// Thick crops
        if (state.getBlock() instanceof EighthsEatableBlock eighthsEatableBlock) {
            drop = eighthsEatableBlock.getStack(state);
        }
        // Casings with items/blocks in
        if (entity instanceof BlockContainingEntity blockContainingEntity && !blockContainingEntity.isEmpty()) {
            drop = blockContainingEntity.getTheItem();
            Item chisel = drop.getItem();
            if (chisel instanceof BlockItem blockItem)
                level.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(blockItem.getBlock().defaultBlockState()));
            level.setBlockAndUpdate(pos, ((BlockContainingBlock) state.getBlock()).getCasingBlock().defaultBlockState());
            particle = false;
            destroy = false;
        }
        if (entity instanceof BlockContainingItemsEntity blockContainingItems && !blockContainingItems.isEmpty()) {
            int slot = blockContainingItems.firstSlotWithItem();
            drop = blockContainingItems.getItem(slot).copyWithCount(1);
            if (blockContainingItems.size() == 1) {
                level.setBlockAndUpdate(pos, ((BlockContainingItems) state.getBlock()).getCasingBlock().defaultBlockState());
            } else {
                blockContainingItems.removeItem(slot, 64);
            }
            destroy = false;
        }
        if (state.is(ModBlocks.WOODEN_CASING_WITH_HEAVY_ANVIL)) {
            WoodenCasingWithHeavyAnvilBlock.spawnAnvilAfterBreak(level, pos, state.getValue(WoodenCasingWithHeavyAnvilBlock.FACING));
        }
        if (state.is(ModBlocks.BEDROCK_PLATEAU) && state.getValue(BedrockPlateauBlock.FULL)) {
            drop = ModBlocks.BEDROCK_CRUSHER.asItem().getDefaultInstance();
            level.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(ModBlocks.BEDROCK_CRUSHER.defaultBlockState()));
            level.setBlockAndUpdate(pos, ModBlocks.BEDROCK_PLATEAU.defaultBlockState());
            dropYOffset = 0.25f;
            particle = false;
            destroy = false;
        }
        if (state.is(ModBlocks.ANCIENT_BUNS)) {
            drop = ModItems.ANCIENT_BUN.getDefaultInstance().copyWithCount(AncientBunsBlock.trueProperties(state));
        }
        if (state.is(Blocks.PISTON_HEAD)) {
            drop = ItemStack.EMPTY;
        }
* */