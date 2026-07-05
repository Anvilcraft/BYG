package potionstudios.byg.common.world.feature.stateproviders;

import com.mojang.serialization.MapCodec;
import potionstudios.byg.reg.RegistrationProvider;
import potionstudios.byg.reg.RegistryObject;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProviderType;
import potionstudios.byg.BYG;

public class BYGStateProviders {
    private static final RegistrationProvider<BlockStateProviderType<?>> PROVIDER = RegistrationProvider.get(Registries.BLOCK_STATE_PROVIDER_TYPE, BYG.MOD_ID);

    public static final RegistryObject<BlockStateProviderType<?>, BlockStateProviderType<BetweenNoiseThresholdProvider>> BETWEEN_NOISE_THRESHOLD_PROVIDER = register("between_noise_threshold_provider", BetweenNoiseThresholdProvider.CODEC);

    private static <P extends BlockStateProvider> RegistryObject<BlockStateProviderType<?>, BlockStateProviderType<P>> register(String id, MapCodec<P> codec) {
        return PROVIDER.register(id, () -> new BlockStateProviderType<>(codec));
    }

    public static void loadClass() {}
}
