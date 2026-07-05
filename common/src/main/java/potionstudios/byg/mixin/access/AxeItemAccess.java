package potionstudios.byg.mixin.access;

import net.minecraft.world.item.AxeItem;
import net.minecraft.world.level.block.Block;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

import java.util.Map;

@Mixin(AxeItem.class)
public interface AxeItemAccess {
    @Accessor("STRIPPABLES")
    static Map<Block, Block> byg_getStrippables() {
        throw new Error("Mixin did not apply");
    }

    @Accessor("STRIPPABLES")
    @Mutable
    static void byg_setStripables(Map<Block, Block> newMap) {
        throw new Error("Mixin did not apply");
    }
}