package potionstudios.byg.neoforge.datagen;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import potionstudios.byg.BYG;
import potionstudios.byg.common.world.BYGDamageTypes;
import potionstudios.byg.common.world.biome.BYGBiomes;
import potionstudios.byg.common.world.feature.features.BYGFeaturesUtil;
import potionstudios.byg.common.world.feature.placement.BYGPlacedFeaturesUtil;
import potionstudios.byg.common.world.preset.BYGWorldPresets;
import potionstudios.byg.common.world.structure.BYGStructureSets;
import potionstudios.byg.common.world.structure.BYGStructures;
import potionstudios.byg.common.world.structure.village.pool.StructureTemplatePoolFactory;
import potionstudios.byg.neoforge.datagen.providers.BYGRecipeProviders;
import potionstudios.byg.neoforge.datagen.providers.BYGWoodAssetsProvider;
import potionstudios.byg.neoforge.datagen.providers.advancements.BYGAdvancementProvider;
import potionstudios.byg.neoforge.datagen.providers.lang.EnUsLanguageProvider;
import potionstudios.byg.neoforge.datagen.providers.loot.BYGLootTablesProvider;
import potionstudios.byg.neoforge.datagen.providers.tag.*;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(bus = EventBusSubscriber.Bus.MOD, modid = BYG.MOD_ID)
public class BYGDataGen {


    private static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, pContext -> BYGFeaturesUtil.CONFIGURED_FEATURES_FACTORIES.forEach((biomeResourceKey, factory) -> pContext.register(biomeResourceKey, factory.generate(pContext))))
            .add(Registries.PLACED_FEATURE, pContext -> BYGPlacedFeaturesUtil.PLACED_FEATURE_FACTORIES.forEach((resourceKey, factory) -> pContext.register(resourceKey, factory.generate(pContext.lookup(Registries.CONFIGURED_FEATURE)))))
            .add(Registries.BIOME, pContext -> BYGBiomes.BIOME_FACTORIES.forEach((resourceKey, factory) -> pContext.register(resourceKey, factory.generate(pContext.lookup(Registries.PLACED_FEATURE), pContext.lookup(Registries.CONFIGURED_CARVER))))).add(Registries.STRUCTURE, pContext -> BYGStructures.STRUCTURE_FACTORIES.forEach((resourceKey, factory) -> pContext.register(resourceKey, factory.generate(pContext)))).add(Registries.STRUCTURE_SET, pContext -> BYGStructureSets.STRUCTURE_SET_FACTORIES.forEach((resourceKey, factory) -> pContext.register(resourceKey, factory.generate(pContext.lookup(Registries.STRUCTURE))))).add(Registries.TEMPLATE_POOL, pContext -> StructureTemplatePoolFactory.STRUCTURE_TEMPLATE_POOL_FACTORIES.forEach((resourceKey, factory) -> pContext.register(resourceKey, factory.generate(pContext)))).add(Registries.WORLD_PRESET, pContext -> BYGWorldPresets.WORLD_PRESET_FACTORIES.forEach((resourceKey, factory) -> pContext.register(resourceKey, factory.generate(pContext)))).add(Registries.DAMAGE_TYPE, pContext -> BYGDamageTypes.DAMAGE_TYPE_FACTORIES.forEach((resourceKey, factory) -> pContext.register(resourceKey, factory.generate(pContext))));

    @SubscribeEvent
    static void onDatagen(final GatherDataEvent event) {
        final var gen = event.getGenerator();
        final var existingFileHelper = event.getExistingFileHelper();

        final var builtinEntries = new DatapackBuiltinEntriesProvider(gen.getPackOutput(), event.getLookupProvider(), BUILDER, Set.of(BYG.MOD_ID));
        gen.addProvider(event.includeServer(), builtinEntries);
        CompletableFuture<HolderLookup.Provider> completablefuture = builtinEntries.getRegistryProvider();

        // Server:
        gen.addProvider(event.includeServer(), new BYGLootTablesProvider(gen.getPackOutput(), event.getLookupProvider()));

        final var blockTags = new BYGBlockTagsProvider(completablefuture, gen, existingFileHelper);
        gen.addProvider(event.includeServer(), blockTags);
        gen.addProvider(event.includeServer(), new BYGItemTagsProvider(gen, completablefuture, blockTags.contentsGetter(), existingFileHelper));
        gen.addProvider(event.includeServer(), new BYGEntityTagsProvider(gen, completablefuture, existingFileHelper));
        gen.addProvider(event.includeServer(), new BYGBiomeTagsProvider(gen, completablefuture, existingFileHelper));
        gen.addProvider(event.includeServer(), new BYGPoiTypeTagsProvider(gen, completablefuture, existingFileHelper));
        gen.addProvider(event.includeServer(), new BYGStructureTagsProvider(gen, completablefuture, existingFileHelper));

        gen.addProvider(event.includeServer(), new BYGRecipeProviders(gen.getPackOutput(), event.getLookupProvider()));

        gen.addProvider(event.includeServer(), new AdvancementProvider(gen.getPackOutput(), completablefuture, existingFileHelper, List.of(new BYGAdvancementProvider())));

        // Client:
        gen.addProvider(event.includeServer(), new BYGWoodAssetsProvider(gen, existingFileHelper));
        gen.addProvider(event.includeClient(), new EnUsLanguageProvider(gen));
    }

}
