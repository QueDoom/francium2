package net.quedoom.francium.init;

import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.quedoom.francium.Francium;
import net.quedoom.francium.entity.OpenRiftParticle;

public class ModParticles {
    public static final SimpleParticleType OPEN_RIFT_PARTICLE = FabricParticleTypes.simple();

    public static void server() {
        Registry.register(BuiltInRegistries.PARTICLE_TYPE, Francium.of("open_rift"), OPEN_RIFT_PARTICLE);
    }

    public static void client() {
        ParticleProviderRegistry.getInstance().register(OPEN_RIFT_PARTICLE, OpenRiftParticle.Provider::new);
    }
}
