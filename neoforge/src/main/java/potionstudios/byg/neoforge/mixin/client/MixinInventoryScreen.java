package potionstudios.byg.neoforge.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import potionstudios.byg.BYGConstants;
import potionstudios.byg.client.BiomepediaInventoryConfig;
import potionstudios.byg.client.gui.BYGImageButton;
import potionstudios.byg.client.gui.biomepedia.screen.BiomepediaHomeScreen;

@Mixin(InventoryScreen.class)
public abstract class MixinInventoryScreen<T extends AbstractContainerMenu> extends AbstractContainerScreen<T> {

    private BYGImageButton biomePedia;

    public MixinInventoryScreen(T menu, Inventory inventory, Component narrationTitle) {
        super(menu, inventory, narrationTitle);
    }

    @Inject(method = "init", at = @At("RETURN"))
    protected void init(CallbackInfo ci) {
        if (BYGConstants.BIOMEPEDIA) {
            BiomepediaInventoryConfig biomepediaInventoryConfig = BiomepediaInventoryConfig.getConfig(true);
            if (biomepediaInventoryConfig.visible()) {
                BYGImageButton biomePedia = new BYGImageButton(
                        this.leftPos + biomepediaInventoryConfig.settings().widthOffset(), this.height / 2 - biomepediaInventoryConfig.settings().heightOffset(),
                        20, 18,
                        0, 220, 18,
                        ResourceLocation.fromNamespaceAndPath("byg", "textures/gui/biomepedia.png"),
                        256, 256,
                        () -> Minecraft.getInstance().setScreen(new BiomepediaHomeScreen(Component.literal("")))
                );
                biomePedia.setTooltip(Tooltip.create(Component.literal("BYG Biomepedia")));
                biomePedia.visible = BiomepediaInventoryConfig.server_value;
                biomePedia.active = BiomepediaInventoryConfig.server_value;
                addRenderableWidget(this.biomePedia = biomePedia);
            }
        }
    }

    //TODO how to implement this again
    //@Inject(method = "init", at = @At("RETURN"))
    //protected void updateGuiSize(CallbackInfo ci) {
    //    if (BYGConstants.BIOMEPEDIA) {
    //        if (biomePedia != null) {
    //            BiomepediaInventoryConfig biomepediaInventoryConfig = BiomepediaInventoryConfig.getConfig();
    //            biomePedia.setPosition(this.leftPos + biomepediaInventoryConfig.settings().widthOffset(), this.height / 2 - biomepediaInventoryConfig.settings().heightOffset());
    //        }
    //    }
    //}
}
