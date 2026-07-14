package potionstudios.byg.neoforge;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import potionstudios.byg.common.item.BYGItems;

public class BYGTabs {
public static DeferredRegister<CreativeModeTab> BYG_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "byg");

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = BYG_TABS.register("byg", () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(BYGItems.BYG_LOGO.get()))
            .title(Component.translatable("itemGroup.byg.byg"))
            .withSearchBar()
            .backgroundTexture(ResourceLocation.fromNamespaceAndPath("minecraft", "textures/gui/container/creative_inventory/tab_item_search.png"))
            .displayItems((displayParameters, pOutput) -> {
                for (ResourceKey<Item> entry : BYGItems.REGISTRATION_ORDERED_ITEMS) {
                    Item pItem = BYGItems.PROVIDER.getRegistry().get(entry);

                    if (pItem != BYGItems.BYG_LOGO.get()) {
                        pOutput.accept(pItem);
                    }
                }
            })
            .build());

    public static void init(IEventBus bus) {
        BYG_TABS.register(bus);
    }
}
