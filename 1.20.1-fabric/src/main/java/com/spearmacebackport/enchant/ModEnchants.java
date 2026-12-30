package com.spearmacebackport.enchant;

import com.spearmacebackport.MaceBackportMod;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.enchantment.Enchantment;

public class ModEnchants {
    public static final Enchantment DENSITY = new EnchantmentDensity();
    public static final Enchantment BREACH = new EnchantmentBreach();
    public static final Enchantment WIND_BURST = new EnchantmentWindBurst();

    public static void register() {
        Registry.register(BuiltInRegistries.ENCHANTMENT, new ResourceLocation(MaceBackportMod.MOD_ID, "density"), DENSITY);
        Registry.register(BuiltInRegistries.ENCHANTMENT, new ResourceLocation(MaceBackportMod.MOD_ID, "breach"), BREACH);
        Registry.register(BuiltInRegistries.ENCHANTMENT, new ResourceLocation(MaceBackportMod.MOD_ID, "wind_burst"), WIND_BURST);
    }
}
