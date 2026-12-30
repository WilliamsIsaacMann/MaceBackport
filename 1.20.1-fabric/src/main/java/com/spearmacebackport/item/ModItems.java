package com.spearmacebackport.item;

import com.spearmacebackport.MaceBackportMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class ModItems {
    public static final Item MACE = new ItemMace(new Item.Properties().durability(500));
    public static final Item WIND_CHARGE = new ItemWindCharge(new Item.Properties().stacksTo(64));
    public static final Item BREEZE_ROD = new Item(new Item.Properties().stacksTo(64));

    public static void register() {
        Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(MaceBackportMod.MOD_ID, "mace"), MACE);
        Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(MaceBackportMod.MOD_ID, "wind_charge"), WIND_CHARGE);
        Registry.register(BuiltInRegistries.ITEM, new ResourceLocation(MaceBackportMod.MOD_ID, "breeze_rod"), BREEZE_ROD);
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> entries.accept(MACE));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.MISC).register(entries -> {
            entries.accept(WIND_CHARGE);
            entries.accept(BREEZE_ROD);
        });
    }
}
