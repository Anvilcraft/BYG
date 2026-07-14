package potionstudios.byg.neoforge.datagen.providers.advancements;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.core.HolderLookup;

import java.util.function.Consumer;

public interface BYGAdvancementConsumer {

    void accept(HolderLookup.Provider registries, Consumer<AdvancementHolder> consumer, AdvancementHolder root);
}
