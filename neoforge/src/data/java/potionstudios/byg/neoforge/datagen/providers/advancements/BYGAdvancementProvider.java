package potionstudios.byg.neoforge.datagen.providers.advancements;

import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.critereon.PlayerTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import potionstudios.byg.common.item.BYGItems;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

import static potionstudios.byg.BYG.createLocation;

@ParametersAreNonnullByDefault
@MethodsReturnNonnullByDefault
public class BYGAdvancementProvider implements AdvancementProvider.AdvancementGenerator {

    private final List<Supplier<BYGAdvancementConsumer>> advancements = List.of(
            BYGAdventureAdvancements::new, BYGHusbandryAdvancements::new
    );

    @Override
    public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, ExistingFileHelper existingFileHelper) {
        final AdvancementHolder root = Advancement.Builder.advancement()
                .display(BYGItems.BYG_LOGO.get(), Component.translatable("byg.advancements.root.title"), Component.translatable("byg.advancements.root.description"), createLocation("textures/block/lush_dirt.png"), AdvancementType.TASK, false, false, false)
                .addCriterion("tick", PlayerTrigger.TriggerInstance.tick())
                .save(consumer, "byg:root");

        advancements.stream().map(Supplier::get).forEach(cons -> cons.accept(registries, consumer, root));
    }
}
