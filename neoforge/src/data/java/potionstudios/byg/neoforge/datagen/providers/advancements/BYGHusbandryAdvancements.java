package potionstudios.byg.neoforge.datagen.providers.advancements;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.core.HolderLookup;
import net.minecraft.advancements.critereon.*;
import net.minecraft.network.chat.Component;
import potionstudios.byg.common.item.BYGItems;

import java.util.function.Consumer;

public class BYGHusbandryAdvancements implements BYGAdvancementConsumer {

    @Override
    public void accept(HolderLookup.Provider registries, Consumer<AdvancementHolder> advancementConsumer, AdvancementHolder root) {

        AdvancementHolder husbandryRoot = Advancement.Builder.advancement().parent(root)
            .display(BYGItems.GREEN_APPLE.get(), Component.translatable("byg.advancements.husbandry.root.title"),
                Component.translatable("byg.advancements.husbandry.root.description"), null, AdvancementType.TASK, false, false, false)
            .addCriterion("consumed_item", ConsumeItemTrigger.TriggerInstance.usedItem())
            .save(advancementConsumer, "byg:husbandry/root");

        Advancement.Builder.advancement().parent(husbandryRoot)
            .display(BYGItems.GREEN_APPLE.get(), Component.translatable("byg.advancements.husbandry.granny_smith.title"),
                Component.translatable("byg.advancements.husbandry.granny_smith.description"), null, AdvancementType.CHALLENGE, true, true, false)
            .addCriterion("green_apple", InventoryChangeTrigger.TriggerInstance.hasItems(BYGItems.GREEN_APPLE.get()))
            .save(advancementConsumer, "byg:husbandry/granny_smith");

        Advancement.Builder.advancement().parent(husbandryRoot)
            .display(BYGItems.WHITE_PUFFBALL_CAP.get(), Component.translatable("byg.advancements.husbandry.forager.title"),
                Component.translatable("byg.advancements.husbandry.forager.description"), null, AdvancementType.CHALLENGE, true, true, false)
            .addCriterion("white_puffball_cap", InventoryChangeTrigger.TriggerInstance.hasItems(BYGItems.WHITE_PUFFBALL_CAP.get()))
            .save(advancementConsumer, "byg:husbandry/forager");

        Advancement.Builder.advancement().parent(husbandryRoot)
            .display(BYGItems.BLUE_BERRY.get(), Component.translatable("byg.advancements.husbandry.berrily_alive.title"),
                Component.translatable("byg.advancements.husbandry.berrily_alive.description"), null, AdvancementType.CHALLENGE, true, true, false)
            .addCriterion("blue_berry", InventoryChangeTrigger.TriggerInstance.hasItems(BYGItems.BLUE_BERRY.get()))
            .save(advancementConsumer, "byg:husbandry/berrily_alive");

        Advancement.Builder.advancement().parent(husbandryRoot)
            .display(BYGItems.GREEN_APPLE_PIE.get(), Component.translatable("byg.advancements.husbandry.just_like_grandmas.title"),
                Component.translatable("byg.advancements.husbandry.just_like_grandmas.description"), null, AdvancementType.CHALLENGE, true, true, false)
            .requirements(AdvancementRequirements.Strategy.OR)
            .addCriterion("blueberry_pie", InventoryChangeTrigger.TriggerInstance.hasItems(BYGItems.BLUEBERRY_PIE.get()))
            .addCriterion("green_apple_pie", InventoryChangeTrigger.TriggerInstance.hasItems(BYGItems.GREEN_APPLE_PIE.get()))
            .addCriterion("crimson_berry_pie", InventoryChangeTrigger.TriggerInstance.hasItems(BYGItems.CRIMSON_BERRY_PIE.get()))
            .addCriterion("nightshade_berry_pie", InventoryChangeTrigger.TriggerInstance.hasItems(BYGItems.NIGHTSHADE_BERRY_PIE.get()))
            .save(advancementConsumer, "byg:husbandry/just_like_grandmas");
    }
}
