package net.quedoom.francium.block.entity;

import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Nameable;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.RecipeCraftingHolder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.quedoom.francium.Francium;
import net.quedoom.francium.block.menu.PotCookingMenu;
import net.quedoom.francium.init.ModBlockEntities;
import net.quedoom.francium.init.ModRecipeTypes;
import net.quedoom.francium.recipe.PotCampfireRecipeInput;
import net.quedoom.francium.recipe.PotCookingRecipe;
import net.quedoom.francium.util.soup.Soup;
import net.quedoom.quet.block.entity.BlockEntityWithSync;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class PotCampfireBlockEntity extends BlockEntityWithSync implements ExtendedMenuProvider<BlockPos>, Nameable, Container {
    public final NonNullList<ItemStack> container = NonNullList.withSize(6, ItemStack.EMPTY);

    private int cookTime;
    private int cookTimeTotal;
    private Component customName;
    public static final int MAX_BOWLS = 26;

    private final List<Soup> soups = new ArrayList<>();

    private final RecipeManager.CachedCheck<PotCampfireRecipeInput, PotCookingRecipe> recipeCheck =
            RecipeManager.createCheck(ModRecipeTypes.POT_COOKING);

    public PotCampfireBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.POT_CAMPFIRE, worldPosition, blockState);
    }

    @Override
    public BlockPos getScreenOpeningData(ServerPlayer player) {
        return this.worldPosition;
    }

    @Override
    public Component getName() {
        return Francium.translatable("gui", "pot_campfire");
    }

    @Override
    public Component getDisplayName() {
        return Francium.translatable("gui", "pot_campfire");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new PotCookingMenu(containerId, inventory, this);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        container.clear();
        ContainerHelper.loadAllItems(input, container);
        cookTime = input.getIntOr("cook_time", 0);
        cookTimeTotal = input.getIntOr("cook_time_total", 0);
        soups.clear();
        input.read("soups", Soup.CODEC.listOf()).ifPresent(soups::addAll);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, container);
        output.putInt("cook_time", cookTime);
        output.putInt("cook_time_total", cookTimeTotal);
        output.store("soups", Soup.CODEC.listOf(), soups);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState blockState, PotCampfireBlockEntity blockEntity) {
        if (level instanceof ServerLevel serverLevel) {
            blockEntity.cook(serverLevel);
        }
    }

    private void cook(ServerLevel serverLevel) {
        if (this.soups.size() >= MAX_BOWLS || this.isEmpty()) {
            this.resetProgress();
            return;
        }

        PotCampfireRecipeInput recipeInput = new PotCampfireRecipeInput(this.container);
        Optional<RecipeHolder<PotCookingRecipe>> recipeHolder = this.recipeCheck.getRecipeFor(recipeInput, serverLevel);
        if (recipeHolder.isEmpty()) {
            this.resetProgress();
            return;
        }

        PotCookingRecipe recipe = recipeHolder.get().value();
        this.cookTimeTotal = recipe.getCookTime();
        this.cookTime++;

        if (this.cookTime >= this.cookTimeTotal) {
            this.craft(recipe, recipeInput);
        } else {
            serverLevel.blockEntityChanged(this.worldPosition);
        }
    }

    private void craft(PotCookingRecipe recipe, PotCampfireRecipeInput recipeInput) {
        int[] itemsToConsume = recipe.findItemsToConsume(recipeInput);
        if (itemsToConsume == null) return;

        for (int slot = 0; slot < itemsToConsume.length; slot++) {
            this.container.get(slot).shrink(itemsToConsume[slot]);
        }
        this.soups.add(recipe.getResult());
        this.cookTime = 0;
        this.setChanged();
    }

    private void resetProgress() {
        if (this.cookTime == 0) return;
        this.cookTime = 0;
        this.setChanged();
    }

    public List<Soup> getSoups() {
        return Collections.unmodifiableList(this.soups);
    }

    public @Nullable Soup takeSoup() {
        if (this.soups.isEmpty()) return null;
        Soup takenSoup = this.soups.removeLast();
        this.setChanged();
        return takenSoup;
    }

    @Override
    public int getContainerSize() {
        return this.container.size();
    }

    @Override
    public boolean isEmpty() {
        return this.container.stream().allMatch(ItemStack::isEmpty);
    }

    @Override
    public ItemStack getItem(int slot) {
        return this.container.get(slot);
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        ItemStack removedStack = ContainerHelper.removeItem(this.container, slot, amount);
        if (!removedStack.isEmpty()) this.setChanged();
        return removedStack;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        return ContainerHelper.takeItem(this.container, slot);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        this.container.set(slot, stack);
        stack.limitSize(this.getMaxStackSize(stack));
        this.setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    public void clearContent() {
        this.container.clear();
    }
}
