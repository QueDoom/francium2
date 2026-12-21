package net.quedoom.francium.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.quedoom.francium.init.ModRegistries;

import java.util.concurrent.CompletableFuture;

public class GooProvider extends FabricDynamicRegistryProvider {
    public GooProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        entries.addAll(registries.lookupOrThrow(ModRegistries.MEGA_GOO));
    }

    @Override
    public String getName() {
        return "Francium MEGA Goo";
    }
}
