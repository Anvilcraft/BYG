package potionstudios.byg.forge.datagen.providers.advancements;

import net.minecraft.advancements.Advancement;

import java.util.function.Consumer;

public interface BYGAdvancementConsumer {

    void accept(Consumer<Advancement> consumer, Advancement root);
}
