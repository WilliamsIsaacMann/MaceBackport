package com.spearmacebackport.item;

import com.spearmacebackport.MaceBackportMod;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MaceBackportMod.MOD_ID);

    public static final RegistryObject<Item> MACE = ITEMS.register("mace", () -> new ItemMace());
    public static final RegistryObject<Item> WIND_CHARGE = ITEMS.register("wind_charge", () -> new ItemWindCharge());
    public static final RegistryObject<Item> BREEZE_ROD = ITEMS.register("breeze_rod",
            () -> new Item(new Item.Properties().stacksTo(64)));

    public static void register(net.minecraftforge.eventbus.api.IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
