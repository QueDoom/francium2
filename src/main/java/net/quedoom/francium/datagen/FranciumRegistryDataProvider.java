package net.quedoom.francium.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.quedoom.francium.init.ModRegistries;

import java.util.concurrent.CompletableFuture;

public class FranciumRegistryDataProvider extends FabricDynamicRegistryProvider {
    public FranciumRegistryDataProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(HolderLookup.Provider registries, Entries entries) {
        entries.addAll(registries.lookupOrThrow(Registries.CONFIGURED_FEATURE));
        entries.addAll(registries.lookupOrThrow(Registries.PLACED_FEATURE));
        entries.addAll(registries.lookupOrThrow(ModRegistries.MEGA_GOO));
        entries.addAll(registries.lookupOrThrow(ModRegistries.MEGA_ADDITION));
    }

    @Override
    public String getName() {
        return "Francium 2 Data provider";
    }
}
