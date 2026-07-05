package potionstudios.byg.advancements.criterion;

import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.resources.ResourceLocation;
import potionstudios.byg.BYG;

import java.util.Optional;

public class PlacedBlockNearBlockTrigger {

    static final ResourceLocation ID = BYG.createLocation("placed_block_near");

    public record TriggerInstance(Optional<ContextAwarePredicate> player) implements SimpleCriterionTrigger.SimpleInstance {
    }
}
