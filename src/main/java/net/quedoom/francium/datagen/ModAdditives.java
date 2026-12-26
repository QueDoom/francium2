package net.quedoom.francium.datagen;

import net.minecraft.core.Registry;
import net.minecraft.core.RegistryAccess;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.quedoom.francium.Francium;
import net.quedoom.francium.init.ModBlocks;
import net.quedoom.francium.init.ModItems;
import net.quedoom.francium.init.ModRegistries;
import net.quedoom.francium.init.ModTags;
import net.quedoom.francium.util.mega_mixing.MEGAAddition;
import net.quedoom.francium.util.mega_mixing.MEGAAdditiveType;

import java.util.List;
import java.util.Optional;

public class ModAdditives {
    public static final ResourceKey<MEGAAddition> ECHO = key("echo");
    public static final ResourceKey<MEGAAddition> BIG_ECHO = key("big_echo");
    public static final ResourceKey<MEGAAddition> VEGO = key("vego");
    public static final ResourceKey<MEGAAddition> BIG_VEGO = key("big_vego");
    public static final ResourceKey<MEGAAddition> FIRE = key("fire");
    public static final ResourceKey<MEGAAddition> MAGMA = key("magma");
    public static final ResourceKey<MEGAAddition> VANILLA_MEATS = key("vanilla_meat");
    public static final ResourceKey<MEGAAddition> VANILLA_FISHES = key("vanilla_fish");
    public static final ResourceKey<MEGAAddition> STEEL = key("steel");
    public static final ResourceKey<MEGAAddition> STEEL_DUST = key("steel_dust");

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

    public static Optional<MEGAAddition> fromItem(Level level, Item item) {
        return fromItem(level.registryAccess(), item);
    }
    public static Optional<MEGAAddition> fromItem(RegistryAccess access, Item item) {
        Registry<MEGAAddition> registry = getRegistry(access);
        return registry.stream()
                .filter(a -> a.matchesItem(item))
                .findFirst()
                .or(() -> registry.stream()
                        .filter(a -> a.matchesTag(item))
                        .findFirst());
    }

    public static void bootstrap(BootstrapContext<MEGAAddition> ctx) {
        ctx.register(ECHO, new MEGAAddition(Francium.of("echo"), List.of(MEGAAdditiveType.ECHO), Items.ECHO_SHARD) );
        ctx.register(BIG_ECHO, new MEGAAddition(Francium.of("big_echo"), ModBlocks.ECHO_BLOCK.asItem(), MEGAAdditiveType.ECHO, MEGAAdditiveType.ECHO, MEGAAdditiveType.ECHO, MEGAAdditiveType.ECHO));
        ctx.register(VEGO, new MEGAAddition(Francium.of("vego"), Items.AIR, ModTags.Items.SMALL_VEGETATION, MEGAAdditiveType.CHLOROPHYLL));
        ctx.register(BIG_VEGO, new MEGAAddition(Francium.of("big_vego"), Items.AIR, ItemTags.LEAVES, MEGAAdditiveType.CHLOROPHYLL, MEGAAdditiveType.CHLOROPHYLL, MEGAAdditiveType.CHLOROPHYLL, MEGAAdditiveType.CHLOROPHYLL));
        ctx.register(FIRE, new MEGAAddition(Francium.of("nether"), ModItems.FIRE_ESSENCE, MEGAAdditiveType.NETHER));
        ctx.register(MAGMA, new MEGAAddition(Francium.of("nether"), Items.MAGMA_CREAM, MEGAAdditiveType.NETHER));
        ctx.register(VANILLA_MEATS, new MEGAAddition(Francium.of("vanilla_meat"), Items.AIR, ModTags.Items.MEAT, MEGAAdditiveType.PROTEIN));
        ctx.register(VANILLA_FISHES, new MEGAAddition(Francium.of("vanilla_fish"), Items.AIR, ModTags.Items.FISH, MEGAAdditiveType.PROTEIN));
        ctx.register(STEEL, new MEGAAddition(Francium.of("steel"), ModItems.STEEL_INGOT, MEGAAdditiveType.METALLIC));
        ctx.register(STEEL_DUST, new MEGAAddition(Francium.of("steel_dust"), ModItems.STEEL_DUST, MEGAAdditiveType.METALLIC));
    }
}
