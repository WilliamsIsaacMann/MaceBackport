package com.spearmacebackport;

import com.spearmacebackport.enchant.ModEnchants;
import com.spearmacebackport.item.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(MaceBackportMod.MOD_ID)
public class MaceBackportMod {
    public static final String MOD_ID = "macebackport";
    public static final String NAME = "Mace Backport";
    public static final String VERSION = "2.0.0";

    public MaceBackportMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.register(modEventBus);
        ModEnchants.register(modEventBus);
        System.out.println("[Mace Backport] loaded on 1.20.1-forge");
    }
}
