package net.quedoom.francium.block.entity;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.quedoom.francium.Francium;
import net.quedoom.francium.datagen.ModGoos;
import net.quedoom.francium.init.ModBlockEntities;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.init.ModComponents;
import net.quedoom.francium.init.ModRegistries;
import net.quedoom.francium.util.mega_mixing.MEGAGoo;
import net.quedoom.francium.util.mega_mixing.MEGASustenance;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class MEGAMixerCenterBlockEntity extends MEGAMixerAdditivesBlockEntity {
    private static final Codec<List<String>> IDS_CODEC = Codec.STRING.listOf();

    private List<String> gooIds = List.of();
    private @Nullable MEGASustenance sustenance;

    private long mixAnimStart = -1;
    private long shrinkAnimStart = -1;
    private int durationTicks = 200;
    private int mixDurationTicks = 120;
    private int shrinkDelayTicks = 30;
    private boolean ghostsCleared;

    public MEGAMixerCenterBlockEntity(BlockPos worldPosition, BlockState blockState) {
        super(ModBlockEntities.MEGA_MIXER_CENTER, worldPosition, blockState);
    }

    public void fromAdditive(List<ItemStack> contains, MEGASustenance incoming) {
        int count = incoming.gooCount();
        if (count == 0 || count <= sustenance().gooCount()) return;
        CONTAINS.clear();
        CONTAINS.addAll(contains);
        storeSustenance(incoming);
        startMix();
    }

    public void startShrink() {
        if (level != null) shrinkAnimStart = level.getGameTime();
        sync();
    }

    public float progress(float partialTick) {
        if (level == null || shrinkAnimStart < 0) return 0f;
        float time = (level.getGameTime() - shrinkAnimStart + partialTick) / durationTicks;
        time = Mth.clamp(time, 0f, 1f);
        return time * time * (3f - 2f * time);
    }

    public void startMix() {
        if (level == null) return;
        long now = level.getGameTime();
        mixAnimStart = now;
        ghostsCleared = false;
        shrinkAnimStart = now + shrinkDelayTicks;
        sync();
    }

    public void serverTick() {
        if (level == null || ghostsCleared || mixAnimStart < 0) return;

        long mixEnd = mixAnimStart + mixDurationTicks;
        long shrinkEnd = shrinkAnimStart + durationTicks;
        if (level.getGameTime() < Math.max(mixEnd, shrinkEnd)) return;

        removeGhosts();
        ghostsCleared = true;
        setChanged();
    }

    private void removeGhosts() {
        if (level == null) return;
        for (BlockPos pos : BlockPos.betweenClosed(worldPosition.offset(-1, -1, -1), worldPosition.offset(1, 1, 1))) {
            if (level.getBlockState(pos).is(ModBlocks.MEGA_MIXER_GHOST)) level.removeBlock(pos, false);
        }
    }

    public float mixTicks(float partialTick) {
        if (level == null || mixAnimStart < 0) return -1f;
        return level.getGameTime() - mixAnimStart + partialTick;
    }

    public boolean isMixing(float partialTick) {
        float tick = mixTicks(partialTick);
        return tick >= 0f && tick < mixDurationTicks;
    }

    public float mixProgress(float partialTick) {
        return Mth.clamp(mixTicks(partialTick) / mixDurationTicks, 0f, 1f);
    }

    public void setMixDurationTicks(int ticks) { this.mixDurationTicks = Math.max(1, ticks); }
    public void setShrinkDelayTicks(int ticks) { this.shrinkDelayTicks = Math.max(0, ticks); }

    public MEGASustenance sustenance() {
        if (sustenance != null) return sustenance;

        if (level == null || gooIds.size() != 26) return new MEGASustenance();
        sustenance = sustenanceFrom(gooIds, level.registryAccess());
        return sustenance;
    }

    public static MEGASustenance sustenanceFrom(List<String> ids, RegistryAccess access) {
        MEGASustenance result = new MEGASustenance();
        if (ids.size() != 26) return result;

        Registry<MEGAGoo> registry = access.lookupOrThrow(ModRegistries.MEGA_GOO);
        int i = 0;
        for (int x = 0; x < 3; x++)
            for (int y = 0; y < 3; y++)
                for (int z = 0; z < 3; z++) {
                    if (x == 1 && y == 1 && z == 1) continue;
                    Identifier id = Identifier.tryParse(ids.get(i++));
                    MEGAGoo goo = id == null ? null : registry.getValue(id);
                    if (goo != null) result.set(goo, x, y, z);
                }
        return result;
    }

    public void setSustenance(MEGASustenance sustenance) {
        storeSustenance(sustenance);
        sync();
    }
    public void setDurationTicks(int ticks) {
        this.durationTicks = Math.max(1, ticks);
    }

    private void storeSustenance(MEGASustenance sustenance) {
        this.sustenance = sustenance;
        if (level == null) return;

        Registry<MEGAGoo> registry = ModGoos.getRegistry(level);
        List<String> goos = new ArrayList<>(26);
        for (int x = 0; x < 3; x++)
            for (int y = 0; y < 3; y++)
                for (int z = 0; z < 3; z++) {
                    if (x == 1 && y == 1 && z == 1) continue;
                    MEGAGoo goo = sustenance.get(x, y, z);
                    Identifier key = goo.isEmpty() ? null : keyOf(registry, goo);
                    goos.add(key == null ? "" : key.toString());
                }
        this.gooIds = goos;
    }

    private static @Nullable Identifier keyOf(Registry<MEGAGoo> registry, MEGAGoo ofGoo) {
        Identifier key = registry.getKey(ofGoo);
        if (key != null) return key;
        for (Identifier id : registry.keySet()) {
            MEGAGoo getGoo = registry.getValue(id);
            if (getGoo != null && getGoo.type() == ofGoo.type() && getGoo.texture().equals(ofGoo.texture())) return id;
        }
        return null;
    }

    private void sync() {
        setChanged();
        if (level != null)
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
    }

    public boolean isFinished() {
        return gooIds.size() == 26 && sustenance().gooCount() > 0 && !isMixing(0f) && progress(0f) >= 1f;
    }

    public void fillBottle(ItemStack bottle) {
        if (level == null) return;
        bottle.set(ModComponents.MEGA_GOOS, List.copyOf(gooIds));
        bottle.set(DataComponents.CONTAINER, ItemContainerContents.fromItems(CONTAINS));

        CONTAINS.clear();
        removeGhosts();
        level.removeBlock(worldPosition, false);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.store("goos", IDS_CODEC, gooIds);

        output.putLong("anim_start", shrinkAnimStart);
        output.putLong("mix_anim_start", mixAnimStart);
        output.putInt("duration", durationTicks);
        output.putInt("mix_duration", mixDurationTicks);
        output.putInt("shrink_delay", shrinkDelayTicks);
        output.putBoolean("ghosts_cleared", ghostsCleared);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        gooIds = input.read("goos", IDS_CODEC).orElse(List.of());
        shrinkAnimStart = input.getLongOr("anim_start", -1L);
        mixAnimStart = input.getLongOr("mix_anim_start", -1L);
        durationTicks = input.getIntOr("duration", 200);
        mixDurationTicks = input.getIntOr("mix_duration", 120);
        shrinkDelayTicks = input.getIntOr("shrink_delay", 30);
        ghostsCleared = input.getBooleanOr("ghosts_cleared", false);
        sustenance = null;
    }
}