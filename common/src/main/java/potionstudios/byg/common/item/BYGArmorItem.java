package potionstudios.byg.common.item;

import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;

public class BYGArmorItem extends ArmorItem {
    public BYGArmorItem(Holder<ArmorMaterial> materialIn, Type slot, Properties builder) {
        super(materialIn, slot, builder);
    }
}
