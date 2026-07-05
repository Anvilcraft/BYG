package potionstudios.byg.common.item;

import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;

public class BYGHorseArmor extends ArmorItem {
    public BYGHorseArmor(Holder<ArmorMaterial> material, Properties properties) {
        super(material, Type.BODY, properties);
    }
}
