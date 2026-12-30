package com.spearmacebackport;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import com.spearmacebackport.item.ModItems;
import com.spearmacebackport.enchant.ModEnchants;

public class MaceBackportMod implements ModInitializer {
    public static final String MOD_ID = "macebackport";

    @Override
    public void onInitialize() {
        ModItems.register();
        ModEnchants.register();
        System.out.println("[Mace Backport] loaded on 1.20.1-fabric");
    }
}
