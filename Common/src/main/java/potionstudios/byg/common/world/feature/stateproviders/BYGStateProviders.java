package potionstudios.byg.common.world.feature.stateproviders;

import com.mojang.serialization.Codec;
import corgitaco.corgilib.reg.RegistrationProvider;
import corgitaco.corgilib.reg.RegistryObject;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProviderType;
import potionstudios.byg.BYG;
import potionstudios.byg.mixin.access.BlockStateProviderAccess;

public class BYGStateProviders {
    private static final RegistrationProvider<BlockStateProviderType<?>> PROVIDER = RegistrationProvider.get(Registries.BLOCK_STATE_PROVIDER_TYPE, BYG.MOD_ID);

    public static final RegistryObject<BlockStateProviderType<BetweenNoiseThresholdProvider>> BETWEEN_NOISE_THRESHOLD_PROVIDER = register("between_noise_threshold_provider", BetweenNoiseThresholdProvider.CODEC);

    private static <P extends BlockStateProvider> RegistryObject<BlockStateProviderType<P>> register(String id, Codec<P> codec) {
        return PROVIDER.register(id, () -> BlockStateProviderAccess.byg_create(codec));
    }

    public static void loadClass() {}
}
