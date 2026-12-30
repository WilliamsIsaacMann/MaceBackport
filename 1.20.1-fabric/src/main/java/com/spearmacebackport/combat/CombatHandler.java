package com.spearmacebackport.combat;

import com.spearmacebackport.MaceBackportMod;
import com.spearmacebackport.enchant.ModEnchants;
import com.spearmacebackport.entity.EntityWindCharge;
import com.spearmacebackport.item.ItemMace;
import com.spearmacebackport.item.ModItems;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class CombatHandler {
    private static final Map<UUID, Double> FALL_DISTANCE = new HashMap<>();

    public static void register() {
        // Fabric event registration placeholder
        // Full implementation requires mixin or Fabric event callbacks
    }

    public static double calculateSmashBonus(double fallDist) {
        double bonus = 0;
        double remaining = fallDist;
        double tier1 = Math.min(remaining, 3.0);
        bonus += tier1 * 4.0;
        remaining -= tier1;
        double tier2 = Math.min(remaining, 5.0);
        bonus += tier2 * 2.0;
        remaining -= tier2;
        bonus += remaining * 1.0;
        return bonus;
    }
}
