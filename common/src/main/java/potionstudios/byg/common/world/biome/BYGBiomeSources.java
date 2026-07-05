package potionstudios.byg.common.world.biome;

import com.mojang.serialization.MapCodec;
import potionstudios.byg.reg.RegistrationProvider;
import potionstudios.byg.reg.RegistryObject;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.biome.BiomeSource;
import potionstudios.byg.BYG;
import potionstudios.byg.common.world.biome.end.BYGEndBiomeSource;
import potionstudios.byg.common.world.biome.nether.BYGNetherBiomeSource;

import java.util.function.Supplier;

public class BYGBiomeSources {
    public static final RegistrationProvider<MapCodec<? extends BiomeSource>> PROVIDER = RegistrationProvider.get(Registries.BIOME_SOURCE, BYG.MOD_ID);

    public static final RegistryObject<MapCodec<? extends BiomeSource>, MapCodec<BYGEndBiomeSource>> END_BIOME_SOURCE_CODEC = register("end", () -> BYGEndBiomeSource.CODEC);
    public static final RegistryObject<MapCodec<? extends BiomeSource>, MapCodec<BYGNetherBiomeSource>> NETHER_BIOME_SOURCE_CODEC = register("nether", () -> BYGNetherBiomeSource.CODEC);
    public static final RegistryObject<MapCodec<? extends BiomeSource>, MapCodec<BYGDebugBiomeSource>> DEBUG_BIOMES = register("debug_biomes", () -> BYGDebugBiomeSource.CODEC);


    public static <T extends BiomeSource> RegistryObject<MapCodec<? extends BiomeSource>, MapCodec<T>> register(String id, Supplier<MapCodec<T>> codecSupplier) {
        return PROVIDER.register(id, codecSupplier);
    }

    public static void loadClass() {}
}
