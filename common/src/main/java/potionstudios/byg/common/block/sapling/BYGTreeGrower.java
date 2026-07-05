package potionstudios.byg.common.block.sapling;

import net.minecraft.world.level.block.grower.TreeGrower;

import java.util.Optional;

public class BYGTreeGrower {
    public static final TreeGrower INSTANCE = new TreeGrower("byg", Optional.empty(), Optional.empty(), Optional.empty());
}
