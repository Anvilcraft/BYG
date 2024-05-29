package potionstudios.byg.mixin.access;

import net.minecraft.world.level.LevelHeightAccessor;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.NoiseChunk;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;


@Mixin(ChunkAccess.class)
public interface ChunkAccessAccess {

    @Accessor("noiseChunk")

    NoiseChunk byg_getNoiseChunk();

    @Accessor("levelHeightAccessor")
    LevelHeightAccessor byg_getLevelHeightAccessor();
}
