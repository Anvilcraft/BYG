package potionstudios.byg.neoforge.datagen.providers.loot;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@MethodsReturnNonnullByDefault
public class BYGLootTablesProvider extends LootTableProvider {
    public BYGLootTablesProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookup) {
        super(packOutput, Set.of(), List.of(
                new SubProviderEntry(registries -> new BYGBlockLootProvider(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries), LootContextParamSets.BLOCK),
                new SubProviderEntry(registries -> new BYGEntityLootProvider(FeatureFlags.REGISTRY.allFlags(), registries), LootContextParamSets.ENTITY)
        ), lookup);
    }
}
