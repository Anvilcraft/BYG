package potionstudios.byg.client.textures.renders;

import potionstudios.byg.reg.RegistrationProvider;
import potionstudios.byg.reg.RegistryObject;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import potionstudios.byg.BYG;

import java.util.function.Supplier;

public class BYGParticleTypes {

    public static final RegistrationProvider<ParticleType<?>> PROVIDER = RegistrationProvider.get(Registries.PARTICLE_TYPE, BYG.MOD_ID);

    public static final RegistryObject<ParticleType<?>, SimpleParticleType> THERIUM_GLINT = createSimpleParticle(() -> new SimpleParticleType(true), "therium_glint");
    public static final RegistryObject<ParticleType<?>, SimpleParticleType> WITCH_HAZEL_LEAVES = createSimpleParticle(() -> new SimpleParticleType(true), "witch_hazel_leaves");
    public static final RegistryObject<ParticleType<?>, SimpleParticleType> PINK_CHERRY_BLOSSOM_LEAVES = createSimpleParticle(() -> new SimpleParticleType(false), "pink_cherry_blossom_leaves");
    public static final RegistryObject<ParticleType<?>, SimpleParticleType> WHITE_CHERRY_BLOSSOM_LEAVES = createSimpleParticle(() -> new SimpleParticleType(false), "white_cherry_blossom_leaves");
    public static final RegistryObject<ParticleType<?>, SimpleParticleType> RED_MAPLE_LEAVES = createSimpleParticle(() -> new SimpleParticleType(false), "red_maple_leaves");
    public static final RegistryObject<ParticleType<?>, SimpleParticleType> SILVER_MAPLE_LEAVES = createSimpleParticle(() -> new SimpleParticleType(false), "silver_maple_leaves");

    public static <T extends ParticleType<?>> RegistryObject<ParticleType<?>, T> createSimpleParticle(Supplier<T> particle, String id) {
        return PROVIDER.register(id, particle);
    }

    public static void loadClass() {}
}
