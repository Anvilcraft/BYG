package potionstudios.byg.mixin.access;

import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import net.minecraft.world.level.levelgen.SurfaceSystem;
import net.minecraft.world.level.levelgen.synth.NormalNoise;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(SurfaceSystem.class)
public interface SurfaceSystemAccess {

    @Accessor("clayBandsOffsetNoise")
    NormalNoise byg_getClayBandsOffsetNoise();

    @Accessor("noiseRandom")
    PositionalRandomFactory byg_getNoiseRandom();

}
