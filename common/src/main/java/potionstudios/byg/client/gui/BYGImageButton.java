package potionstudios.byg.client.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class BYGImageButton extends AbstractButton {
    private final ResourceLocation texture;
    private final int uOffset;
    private final int vOffset;
    private final int hoveredVOffset;
    private final int textureWidth;
    private final int textureHeight;
    private final Runnable onPress;

    public BYGImageButton(int x, int y, int width, int height,
                          int uOffset, int vOffset, int hoveredVOffset,
                          ResourceLocation texture, int textureWidth, int textureHeight,
                          Runnable onPress) {
        super(x, y, width, height, Component.empty());
        this.texture = texture;
        this.uOffset = uOffset;
        this.vOffset = vOffset;
        this.hoveredVOffset = hoveredVOffset;
        this.textureWidth = textureWidth;
        this.textureHeight = textureHeight;
        this.onPress = onPress;
    }

    @Override
    public void onPress() {
        this.onPress.run();
    }

    @Override
    public void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int v = this.vOffset + (this.isHovered() ? this.hoveredVOffset : 0);
        graphics.blit(this.texture, this.getX(), this.getY(), this.uOffset, v, this.width, this.height, this.textureWidth, this.textureHeight);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narration) {
        this.defaultButtonNarrationText(narration);
    }
}
