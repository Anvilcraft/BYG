package potionstudios.byg.common.item;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import potionstudios.byg.BYG;

import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class BYGArmorMaterial {
    public static final Holder<ArmorMaterial> AMETRINE = register("ametrine",
        Map.of(
            ArmorItem.Type.HELMET, 3,
            ArmorItem.Type.CHESTPLATE, 6,
            ArmorItem.Type.LEGGINGS, 8,
            ArmorItem.Type.BOOTS, 3,
            ArmorItem.Type.BODY, 15
        ),
        15, 3.0F, 0.0F,
        () -> Ingredient.of(BYGItems.AMETRINE_GEMS.get()));

    public static final Holder<ArmorMaterial> PENDORITE = register("pendorite",
        Map.of(
            ArmorItem.Type.HELMET, 3,
            ArmorItem.Type.CHESTPLATE, 6,
            ArmorItem.Type.LEGGINGS, 8,
            ArmorItem.Type.BOOTS, 3,
            ArmorItem.Type.BODY, 11
        ),
        15, 3.0F, 0.0F,
        () -> Ingredient.of(BYGItems.PENDORITE_SCRAPS.get()));

    private static Holder<ArmorMaterial> register(String name, Map<ArmorItem.Type, Integer> defense, int enchantmentValue, float toughness, float knockbackResistance, Supplier<Ingredient> repairMaterial) {
        var id = BYG.createLocation(name);
        return Registry.registerForHolder(
            BuiltInRegistries.ARMOR_MATERIAL,
            id,
            new ArmorMaterial(defense, enchantmentValue, SoundEvents.ARMOR_EQUIP_NETHERITE, repairMaterial, List.of(new ArmorMaterial.Layer(id)), toughness, knockbackResistance)
        );
    }
}
