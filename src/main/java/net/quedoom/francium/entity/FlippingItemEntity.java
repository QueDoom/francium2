package net.quedoom.francium.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import net.quedoom.francium.block.FryingPanCampfireBlock;
import net.quedoom.francium.init.ModComponents;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class FlippingItemEntity extends Entity {
    private static final EntityDataAccessor<ItemStack> DATA_ITEM = SynchedEntityData.defineId(FlippingItemEntity.class, EntityDataSerializers.ITEM_STACK);
    private static final EntityDataAccessor<BlockPos> DATA_OWNER = SynchedEntityData.defineId(FlippingItemEntity.class, EntityDataSerializers.BLOCK_POS);

    private static final double GRAVITY = 0.04;
    private static final double FULL_HEIGHT = 0.75;
    private static final double REST_OFFSET = 0.5;
    private static final float SETTLE_FACTOR = 0.3F;
    private static final float MAX_SPEED = 60.0F;
    private static final float SPEED_CAP = 100.0F;
    private static final double JUMP_VELOCITY = 0.27;
    private static final double MAX_VELOCITY = 0.8;
    private static final double KEEP = 0.5;
    public static final double COOK_RANGE = 0.4;

    private float flipHeight;

    private float spin;
    private float spinO;

    public FlippingItemEntity(EntityType<?> type, Level level) {
        super(type, level);
    }

    @Override
    public boolean dampensVibrations() {
        return this.getItem().is(ItemTags.DAMPENS_VIBRATIONS);
    }

    @Override
    public void restoreFrom(final Entity oldEntity) {
        super.restoreFrom(oldEntity);
        if (oldEntity instanceof FlippingItemEntity flippingItem) {
            this.setOwner(flippingItem.getOwner());
        }
    }

    @Override
    protected Entity.MovementEmission getMovementEmission() {
        return Entity.MovementEmission.NONE;
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder entityData) {
        entityData.define(DATA_ITEM, ItemStack.EMPTY);
        entityData.define(DATA_OWNER, BlockPos.ZERO);
    }

    @Override
    protected double getDefaultGravity() {
        return GRAVITY;
    }

    @Override
    public void tick() {
        if (this.getItem().isEmpty()) {
            this.discard();
        } else {
            if (this.level() instanceof ServerLevel serverLevel
                    && this.onGround()
                    && !this.blockPosition().equals(this.getOwner())) {
                this.spawnAtLocation(serverLevel, this.getItem());
                this.discard();
                return;
            }
            if (this.level() instanceof ServerLevel serverLevel) {
                double restY = this.getOwner().getY() + REST_OFFSET;
                if (this.getY() <= restY + 0.05 && this.tickCount % 5 == 0
                        && !(serverLevel.getBlockState(this.getOwner()).getBlock() instanceof FryingPanCampfireBlock)) {
                    this.setPos(this.getX(), restY, this.getZ());
                    this.spawnAtLocation(serverLevel, this.getItem());
                    this.discard();
                    return;
                }
            }
            super.tick();
            if (this.level().isClientSide()) {
                this.tickSpin();
            }

            this.xo = this.getX();
            this.yo = this.getY();
            this.zo = this.getZ();
            this.applyGravity();

            if (this.level().isClientSide()) {
                this.noPhysics = false;
            } else {
                this.noPhysics = !this.level().noCollision(this, this.getBoundingBox().deflate(1.0E-7));
                if (this.noPhysics) {
                    this.moveTowardsClosestSpace(this.getX(), (this.getBoundingBox().minY + this.getBoundingBox().maxY) / 2.0, this.getZ());
                }
            }

            if (this.onGround() && !(this.getDeltaMovement().horizontalDistanceSqr() > 1.0E-5F) && (this.tickCount + this.getId()) % 4 != 0) {
                this.applyEffectsFromBlocksForLastMovements();
            } else {
                this.move(MoverType.SELF, this.getDeltaMovement());
                float height = (float) (this.getY() - (this.getOwner().getY() + REST_OFFSET));
                if (height > this.flipHeight) this.flipHeight = height;
                this.applyEffectsFromBlocks();
                float friction = 0.98F;
                if (this.onGround()) {
                    friction = this.level().getBlockState(this.getBlockPosBelowThatAffectsMyMovement()).getBlock().getFriction() * 0.98F;
                }

                this.setDeltaMovement(this.getDeltaMovement().multiply(friction, 0.98, friction));
                if (this.onGround()) {
                    Vec3 movement = this.getDeltaMovement();
                    if (movement.y < 0.0) {
                        this.setDeltaMovement(movement.multiply(1.0, -0.5, 1.0));
                    }
                }
            }

            this.needsSync = this.needsSync | this.updateFluidInteraction();
        }
    }

    public float getSpin(float partialTicks) {
        return Mth.lerp(partialTicks, this.spinO, this.spin);
    }

    private void tickSpin() {
        this.spinO = this.spin;

        if (this.onGround()) {
            float target = Math.round(this.spin / 180.0F) * 180.0F;
            this.spin += (target - this.spin) * SETTLE_FACTOR;
            if (Math.abs(target - this.spin) < 0.5F) {
                this.spin = target;
            }
        } else {
            double height = Math.max(0.0, this.getY() - (this.getOwner().getY() + REST_OFFSET));
            float speed = Math.min((float) (height / FULL_HEIGHT) * MAX_SPEED, SPEED_CAP);
            this.spin += speed;
        }

        if (this.spin >= 360.0F) {
            this.spin -= 360.0F;
            this.spinO -= 360.0F;
        }
    }

    public double getHeightAboveRest() {
        return this.getY() - (this.getOwner().getY() + REST_OFFSET);
    }

    public boolean isNearPan() {
        return this.getHeightAboveRest() <= COOK_RANGE;
    }

    @Override
    public @NonNull BlockPos getBlockPosBelowThatAffectsMyMovement() {
        return this.getOwner();
    }

    @Override
    public boolean fireImmune() {
        return true;
    }

    @Override
    protected boolean shouldPlayLavaHurtSound() {
        return false;
    }

    @Override
    public boolean ignoreExplosion(Explosion explosion) {
        return true;
    }

    @Override
    public boolean hurtServer(ServerLevel level, DamageSource source, float damage) {
        return false;
    }

    @Override
    public void onRemoval(Entity.RemovalReason reason) {
        super.onRemoval(reason);
        if (reason.shouldDestroy() && this.level() instanceof ServerLevel level) {
            BlockState state = level.getBlockState(this.getOwner());
            if (state.getBlock() instanceof FryingPanCampfireBlock && state.getValue(FryingPanCampfireBlock.HAS_ITEM)) {
                level.setBlock(this.getOwner(), state.setValue(FryingPanCampfireBlock.HAS_ITEM, false), 3);
            }
        }
    }

    @Override
    public boolean isPickable() {
        return true;
    }

    @Override
    public InteractionResult interact(Player player, InteractionHand hand, Vec3 location) {
        if (player.isShiftKeyDown()) {
            if (!this.level().isClientSide()) {
                this.giveBack(player);
            }
            return InteractionResult.SUCCESS;
        }
        this.flip();
        return InteractionResult.SUCCESS;
    }

    private void flip() {
        Vec3 motion = this.getDeltaMovement();
        double vy = Math.min(JUMP_VELOCITY + Math.max(0.0, motion.y) * KEEP, MAX_VELOCITY);
        this.setDeltaMovement(motion.x, vy, motion.z);
    }

    public void giveBack(Player player) {
        player.getInventory().placeItemBackInInventory(this.getItem().copy());
        this.discard();
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        this.setOwner(BlockPos.of(input.getLongOr("Owner", BlockPos.ZERO.asLong())));
        this.setItem(input.read("Item", ItemStack.CODEC).orElse(ItemStack.EMPTY));
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        output.putLong("Owner", this.getOwner().asLong());
        output.store("Item", ItemStack.CODEC, this.getItem());
    }

    @Override
    public @NonNull Component getName() {
        Component name = getCustomName();
        return name != null ? name : this.getItem().getItemName();
    }

    @Override
    public boolean isAttackable() {
        return false;
    }

    public ItemStack getItem() {
        return this.getEntityData().get(DATA_ITEM);
    }
    
    public float getFlipHeight() {
        return this.flipHeight;
    }

    public void setItem(final ItemStack itemStack) {
        this.getEntityData().set(DATA_ITEM, itemStack);

    }

    public BlockPos getOwner() {
        return this.getEntityData().get(DATA_OWNER);
    }

    public void setOwner(BlockPos pos) {
        this.getEntityData().set(DATA_OWNER, pos);
    }

    @Override
    public @Nullable SlotAccess getSlot(final int slot) {
        return slot == 0 ? SlotAccess.of(this::getItem, this::setItem) : super.getSlot(slot);
    }
}
