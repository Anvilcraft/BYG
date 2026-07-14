package potionstudios.byg.neoforge.datagen.providers.advancements;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.PlayerTrigger;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import potionstudios.byg.common.item.BYGItems;
import potionstudios.byg.common.world.biome.BYGBiomes;

import java.util.List;
import java.util.function.Consumer;

public class BYGAdventureAdvancements implements BYGAdvancementConsumer {

    @Override
    public void accept(HolderLookup.Provider registries, Consumer<AdvancementHolder> advancementConsumer, AdvancementHolder root) {
        List<ResourceKey<Biome>> biomes = List.copyOf(BYGBiomes.BIOME_FACTORIES.keySet());

        HolderGetter<Biome> biomeGetter = registries.lookupOrThrow(Registries.BIOME);
        Advancement.Builder builder = Advancement.Builder.advancement();
        for (ResourceKey<Biome> biome : biomes) {
            builder.addCriterion(biome.location().toString(),
                    PlayerTrigger.TriggerInstance.located(LocationPredicate.Builder.inBiome(biomeGetter.getOrThrow(biome))));
        }

        builder.parent(root)
            .display(BYGItems.BYG_LOGO.get(), Component.translatable("byg.advancements.adventure.explore_biomes.title"),
                Component.translatable("byg.advancements.adventure.explore_biomes.description"), null, AdvancementType.CHALLENGE, true, true, false)
            .rewards(AdvancementRewards.Builder.experience(1000))
            .save(advancementConsumer, "byg:adventure/oh_the_biomes_youll_go");
    }
}
