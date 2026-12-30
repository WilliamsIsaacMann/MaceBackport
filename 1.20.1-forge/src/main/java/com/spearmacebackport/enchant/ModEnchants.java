package com.spearmacebackport.enchant;

import com.spearmacebackport.MaceBackportMod;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEnchants {
    public static final DeferredRegister<Enchantment> ENCHANTMENTS =
            DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, MaceBackportMod.MOD_ID);

    public static final RegistryObject<Enchantment> DENSITY = ENCHANTMENTS.register("density", () -> new EnchantmentDensity());
    public static final RegistryObject<Enchantment> BREACH = ENCHANTMENTS.register("breach", () -> new EnchantmentBreach());
    public static final RegistryObject<Enchantment> WIND_BURST = ENCHANTMENTS.register("wind_burst", () -> new EnchantmentWindBurst());

    public static void register(net.minecraftforge.eventbus.api.IEventBus eventBus) {
        ENCHANTMENTS.register(eventBus);
    }
}
