package com.yh.yyydream.client.particle;


import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.particles.SimpleParticleType;

public class CustomExplosionParticle extends TextureSheetParticle {


    private final SpriteSet sprites;


    protected CustomExplosionParticle(ClientLevel world, double x, double y, double z, double xSpeed, SpriteSet sprites) {
        super(world, x, y, z, 0, 0, 0);
        this.quadSize = 2.0F * (1.0F - (float)xSpeed * 0.5F);
        this.lifetime = 7 + this.random.nextInt(4);
        this.sprites = sprites;

    }

    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;

        if (this.age++ >= this.lifetime) {
            this.remove();
        }else{
            this.setSpriteFromAge(this.sprites);
        }
    }

    @Override
    public ParticleRenderType getRenderType() {
        return ParticleRenderType.PARTICLE_SHEET_LIT;
    }

    public float getQuadSize(float scaleFactor) {
        return super.getQuadSize(scaleFactor);
    }

    public int getLightColor(float partialTicks) {
        return 240;
    }


    public static class FlareFactory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public FlareFactory(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            CustomExplosionParticle particle = new CustomExplosionParticle(worldIn, x, y, z, xSpeed, spriteSet);
            particle.setSpriteFromAge(spriteSet);
            particle.scale(1.0F + worldIn.random.nextFloat() * 0.9F);
            return particle;
        }
    }

    public static class DsbombFactory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public DsbombFactory(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            CustomExplosionParticle particle = new CustomExplosionParticle(worldIn, x, y, z, xSpeed, spriteSet);
            particle.setSpriteFromAge(spriteSet);
            particle.scale(0.9F + worldIn.random.nextFloat() * 0.3F);
            particle.setLifetime(8);
            return particle;
        }
    }
    public static class DsgunshootFactory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public DsgunshootFactory(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            CustomExplosionParticle particle = new CustomExplosionParticle(worldIn, x, y, z, xSpeed, spriteSet);
            particle.setSpriteFromAge(spriteSet);
            particle.scale(0.8F);
            particle.setLifetime(7);
            return particle;
        }
    }
    public static class DsbullethitFactory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public DsbullethitFactory(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            CustomExplosionParticle particle = new CustomExplosionParticle(worldIn, x, y, z, xSpeed, spriteSet);
            particle.setSpriteFromAge(spriteSet);
            particle.scale(0.7F);
            particle.setLifetime(7);
            return particle;
        }
    }
    public static class DsjumpFactory implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet spriteSet;

        public DsjumpFactory(SpriteSet spriteSet) {
            this.spriteSet = spriteSet;
        }

        public Particle createParticle(SimpleParticleType typeIn, ClientLevel worldIn, double x, double y, double z, double xSpeed, double ySpeed, double zSpeed) {
            CustomExplosionParticle particle = new CustomExplosionParticle(worldIn, x, y, z, xSpeed, spriteSet);
            particle.setSpriteFromAge(spriteSet);
            particle.scale(1.3F);
            particle.setLifetime(8);
            return particle;
        }
    }
}