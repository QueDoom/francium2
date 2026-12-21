package net.quedoom.francium.init;

import net.fabricmc.fabric.api.event.registry.DynamicRegistries;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.quedoom.francium.Francium;
import net.quedoom.francium.util.mega_mixing.MEGAGoo;

public class ModRegistries {
    public static final ResourceKey<Registry<MEGAGoo>> MEGA_GOO =
            ResourceKey.createRegistryKey(Francium.of("mega_goo"));

    public static void init() {
        DynamicRegistries.registerSynced(MEGA_GOO, MEGAGoo.CODEC);
    }
}
