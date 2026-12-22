package net.quedoom.francium.datagen;

import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.init.ModItems;
import net.quedoom.francium.init.ModRegistries;
import net.quedoom.francium.util.mega_mixing.MEGAAddition;
import net.quedoom.francium.util.mega_mixing.MEGAAdditiveType;
import net.quedoom.francium.util.mega_mixing.MEGAGoo;
import net.quedoom.francium.util.mega_mixing.MEGASustenanceType;

import java.util.List;
import java.util.Optional;

public class ModAdditives {
    public static final ResourceKey<MEGAAddition> ECHO = key("echo");
    public static final ResourceKey<MEGAAddition> BIG_ECHO = key("big_echo");
    public static final ResourceKey<MEGAAddition> VEGO = key("vego");
    public static final ResourceKey<MEGAAddition> BIG_VEGO = key("big_vego");
    public static final ResourceKey<MEGAAddition> NETHER = key("nether");

    protected static ResourceKey<MEGAAddition> key(String name) {
        return ResourceKey.create(ModRegistries.MEGA_ADDITION, Francium.of(name));
    }
    protected static ResourceKey<MEGAAddition> key(Identifier name) {
        return ResourceKey.create(ModRegistries.MEGA_ADDITION, name);
    }

    public static Registry<MEGAAddition> getRegistry(Level level) {
        return getRegistry(level.registryAccess());
    }
    public static Registry<MEGAAddition> getRegistry(RegistryAccess access) {
        return access.lookupOrThrow(ModRegistries.MEGA_ADDITION);
    }

    public static Optional<MEGAAddition> fromBlock(Level level, Item item) {
        return fromBlock(level.registryAccess(), item);
    }
    public static Optional<MEGAAddition> fromBlock(RegistryAccess access, Item item) {
        return getRegistry(access).stream()
                .filter(a -> a.item() == item)
                .findFirst();
    }

    public static void bootstrap(BootstrapContext<MEGAAddition> ctx) {
        ctx.register(ECHO, new MEGAAddition(Francium.of("echo"), List.of(MEGAAdditiveType.ECHO), Items.ECHO_SHARD));
        ctx.register(BIG_ECHO, new MEGAAddition(Francium.of("big_echo"), List.of(MEGAAdditiveType.ECHO), ModBlocks.ECHO_BLOCK.asItem()));
        ctx.register(VEGO, new MEGAAddition(Francium.of("vego"), List.of(MEGAAdditiveType.CHLOROPHYLL), ModItems.LEAF));
        ctx.register(BIG_VEGO, new MEGAAddition(Francium.of("big_vego"), List.of(MEGAAdditiveType.CHLOROPHYLL), ModItems.LEAF));
    }
}
