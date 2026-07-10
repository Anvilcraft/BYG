package potionstudios.byg.client.gui.screen;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;

public class BYGContainerObjectSelectionList<E extends ContainerObjectSelectionList.Entry<E>> extends ContainerObjectSelectionList<E> {
    public BYGContainerObjectSelectionList(int width, int height, int listTop, int listBottom, int entrySize) {
        super(Minecraft.getInstance(), width, listBottom - listTop, listTop, entrySize);
    }

    @Override
    protected void renderListBackground(GuiGraphics guiGraphics) {
        // no background
    }

    @Override
    protected void renderListSeparators(GuiGraphics guiGraphics) {
        // no separators
    }

    @Override
    protected int getScrollbarPosition() {
        return this.getRight() - 5;
    }

    @Override
    public int getRowWidth() {
        return this.width;
    }

    // Fixes an issue in vanilla lists where entries would render above their bounds.
    @Override
    protected int getRowTop(int index) {
        int rowTop = super.getRowTop(index);
        if (rowTop < this.getY()) {
            return Integer.MAX_VALUE;
        }
        return rowTop;
    }

    // Fixes an issue in vanilla lists where entries would render below their bounds.
    @Override
    public int getRowBottom(int index) {
        int rowBottom = super.getRowBottom(index);
        if (rowBottom > this.getBottom()) {
            return Integer.MIN_VALUE;
        }
        return rowBottom;
    }

}
