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
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.quedoom.francium.init.ModTags;
import net.quedoom.francium.recipe.ChiselingRecipe;
import net.quedoom.francium.util.chiseling.ChiselingAction;
import net.quedoom.francium.util.chiseling.ChiselingActionResult;
import net.quedoom.francium.util.chiseling.ChiselingContext;
import net.quedoom.francium.util.chiseling.ChiselingResult;

import java.util.List;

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

        if (!canBreak(player, level, pos)) {
            level.playSound(null, pos, SoundEvents.FLINTANDSTEEL_USE, SoundSource.BLOCKS, 0.5f, 0.25f);
            return InteractionResult.FAIL;
        }

        final ChiselingActionResult actionResult = ChiselingActionResult.EMPTY;

        BlockState state = level.getBlockState(pos);
        BlockEntity entity = level.getBlockEntity(pos);
        List<ItemStack> drops = List.of(getDropStack(level, pos, state));

        float dropXOffset = 0f;
        float dropYOffset = 0f;
        float dropZOffset = 0f;

        ChiselingContext base = ChiselingContext.create(level, pos, state, tool, player);

        ChiselingRecipe.find(level, base).ifPresent(holder -> {
            ChiselingRecipe recipe = holder.value();
            ChiselingContext ctx = base.withRecipe(recipe);

            boolean success = recipe.options().test(ctx);

            ChiselingResult result = success ? recipe.successActions() : recipe.failureActions();
            for (ChiselingAction action : result.actions()) {
                actionResult.apply(action.execute(ctx));
            }
        });

        boolean destroy = actionResult.getDestroy();
        boolean particle = actionResult.getParticle();
        boolean hurt = actionResult.getHurt();
        boolean drop = actionResult.getDrop();
        boolean customDrop = actionResult.getCustomDrops();

        ChiselItem.mixinPlace();

        if (particle)
            level.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, pos, Block.getId(state));
        if (destroy)
            level.removeBlock(pos, false);
        if (!(actionResult.customDrops.stream().allMatch(ItemStack::isEmpty) || actionResult.customDrops.isEmpty()) && customDrop) {
            drops = actionResult.customDrops;
        }

        Vec3 center = pos.getCenter();
        for (ItemStack stack : drops) {
            if (!stack.isEmpty())
                Containers.dropItemStack(level, center.x + dropXOffset, center.y + dropYOffset, center.z + dropZOffset, stack);
        }
        if (!drops.isEmpty() && drop)
            Block.dropResources(state, level, pos);


        if (hurt)
            tool.hurtAndBreak(1, player, context.getHand().asEquipmentSlot());
        return InteractionResult.SUCCESS_SERVER;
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
        if (!player.mayInteract(level, pos)) return false;
        if (player.blockActionRestricted(level, pos, player.gameMode.getGameModeForPlayer())) return false;
        return true;
    }

    // Don't mixin into this. Mixin into useOn but you can use this as an anchor with INJECT.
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
            Item item = drop.getItem();
            if (item instanceof BlockItem blockItem)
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