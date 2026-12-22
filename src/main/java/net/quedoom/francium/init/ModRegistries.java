package net.quedoom.francium.init;

import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.quedoom.francium.Francium;
import net.quedoom.francium.util.mega_mixing.MEGAAddition;
import net.quedoom.francium.util.mega_mixing.MEGAGoo;

public class ModRegistries {
    public static final ResourceKey<Registry<MEGAGoo>> MEGA_GOO =
            ResourceKey.createRegistryKey(Francium.of("mega_goo"));

    public static final ResourceKey<Registry<MEGAAddition>> MEGA_ADDITION =
            ResourceKey.createRegistryKey(Francium.of("mega_addition"));

    public static void init() {
        DynamicRegistries.registerSynced(MEGA_GOO, MEGAGoo.CODEC);
        DynamicRegistries.registerSynced(MEGA_ADDITION, MEGAAddition.CODEC);
    }
}
