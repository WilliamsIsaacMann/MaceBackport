package com.spearmacebackport.enchant;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;

public class EnchantmentWindBurst extends Enchantment {
    public EnchantmentWindBurst() {
        super(Enchantment.Rarity.VERY_RARE, EnchantmentCategory.WEAPON, new EquipmentSlot[]{EquipmentSlot.MAINHAND});
    }

    @Override
    public int getMaxLevel() {
        return 3;
    }

    @Override
    public int getMinCost(int level) {
        return 25 + (level - 1) * 10;
    }

    @Override
    public int getMaxCost(int level) {
        return getMinCost(level) + 25;
    }

    @Override
    public boolean canEnchant(net.minecraft.world.item.ItemStack stack) {
        return stack.getItem() instanceof com.spearmacebackport.item.ItemMace;
    }

    @Override
    public boolean isTreasureOnly() {
        return true;
    }
}
