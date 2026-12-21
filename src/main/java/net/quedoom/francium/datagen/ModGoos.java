package net.quedoom.francium.datagen;

import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModRegistries;
import net.quedoom.francium.util.mega_mixing.MEGAGoo;
import net.quedoom.francium.util.mega_mixing.MEGASustenanceType;

import java.util.Optional;


public class ModGoos {
    public static final ResourceKey<MEGAGoo> SLIME = key("slime");
    public static final ResourceKey<MEGAGoo> HONEY = key("honey");

    protected static ResourceKey<MEGAGoo> key(String name) {
        return ResourceKey.create(ModRegistries.MEGA_GOO, Francium.of(name));
    }
    protected static ResourceKey<MEGAGoo> key(Identifier name) {
        return ResourceKey.create(ModRegistries.MEGA_GOO, name);
    }

    public static Registry<MEGAGoo> getRegistry(Level level) {
        return getRegistry(level.registryAccess());
    }
    public static Registry<MEGAGoo> getRegistry(RegistryAccess access) {
        return access.lookupOrThrow(ModRegistries.MEGA_GOO);
    }

    public static Optional<MEGAGoo> fromBlock(Level level, Block block) {
        return fromBlock(level.registryAccess(), block);
    }
    public static Optional<MEGAGoo> fromBlock(RegistryAccess access, Block block) {
        return getRegistry(access).stream()
                .filter(g -> g.block() == block)
                .findFirst();
    }

    public static void bootstrap(BootstrapContext<MEGAGoo> ctx) {
        ctx.register(SLIME, new MEGAGoo("minecraft:slime_block", MEGASustenanceType.SLIME, Blocks.SLIME_BLOCK));
        ctx.register(HONEY, new MEGAGoo("minecraft:honey_block_bottom", MEGASustenanceType.HONEY, Blocks.HONEY_BLOCK));
    }
}