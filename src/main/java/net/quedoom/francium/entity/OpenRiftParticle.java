package net.quedoom.francium.entity;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import org.jspecify.annotations.Nullable;

@Environment(EnvType.CLIENT)
public class OpenRiftParticle extends SingleQuadParticle {
    private final float size;

    protected OpenRiftParticle(ClientLevel level, double x, double y, double z, double xa, double ya, double za, SpriteSet sprites) {
        super(level, x, y, z, xa, ya, za, sprites.get(level.getRandom()));
        this.size = Math.clamp(level.getRandom().nextFloat(), 0.5f, 1f) * 4.45f;
        this.lifetime = ((int) (Math.clamp(this.random.nextFloat(), 0.75f, 1) * 100F + 0.1F));

        this.gravity = 0f;
        this.friction = 1f;
        this.hasPhysics = false;

        final double drift = 0.003;
        this.xd = (this.random.nextDouble() - 0.5) * drift;
        this.yd = (this.random.nextDouble() - 0.5) * drift;
        this.zd = (this.random.nextDouble() - 0.5) * drift;
    }


    @Override
    protected Layer getLayer() {
        return Layer.OPAQUE;
    }

    @Override
    public float getQuadSize(float a) {
        return this.size;
    }

    @Environment(EnvType.CLIENT)
    public static class Provider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public Provider(final SpriteSet sprites) {
            this.sprites = sprites;
        }

        @Override
        public @Nullable Particle createParticle(SimpleParticleType options, ClientLevel level, double x, double y, double z, double xAux, double yAux, double zAux, RandomSource random) {
            return new OpenRiftParticle(level, x, y, z, xAux, yAux, zAux, this.sprites);
        }
    }
}
