package com.spearmacebackport.combat;

import com.spearmacebackport.MaceBackportMod;
import com.spearmacebackport.enchant.ModEnchants;
import com.spearmacebackport.entity.EntityWindCharge;
import com.spearmacebackport.item.ItemMace;
import com.spearmacebackport.item.ModItems;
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
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = MaceBackportMod.MOD_ID)
public class CombatHandler {

    // Track fall distance for smash detection
    private static final Map<UUID, Double> FALL_DISTANCE = new HashMap<>();
    private static final Map<UUID, Long> LAST_SMASH_TIME = new HashMap<>();

    @SubscribeEvent
    public static void onLivingFall(LivingFallEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity instanceof Player player) {
            double fallDist = event.getDistance();
            FALL_DISTANCE.put(player.getUUID(), fallDist);

            // If holding a mace and fell > 1.5 blocks, negate fall damage (smash absorbs it)
            ItemStack mainHand = player.getMainHandItem();
            if (mainHand.getItem() instanceof ItemMace && fallDist > 1.5) {
                event.setCanceled(true);
            }
        }
    }

    @SubscribeEvent
    public static void onLivingHurt(LivingHurtEvent event) {
        // Basic smash damage handling
        if (event.getSource().getEntity() instanceof Player player) {
            ItemStack weapon = player.getMainHandItem();
            if (weapon.getItem() instanceof ItemMace) {
                double fallDist = FALL_DISTANCE.getOrDefault(player.getUUID(), 0.0);
                if (fallDist > 1.5) {
                    // Calculate smash bonus damage
                    double smashBonus = calculateSmashBonus(fallDist);
                    int densityLevel = EnchantmentHelper.getItemEnchantmentLevel(ModEnchants.DENSITY.get(), weapon);
                    smashBonus += densityLevel * 0.5 * fallDist;

                    // Apply breach (armor penetration)
                    int breachLevel = EnchantmentHelper.getItemEnchantmentLevel(ModEnchants.BREACH.get(), weapon);
                    // Breach reduces armor effectiveness - handled in damage calculation

                    // Add smash bonus to damage
                    event.setAmount(event.getAmount() + (float) smashBonus);

                    // Wind Burst
                    int windBurstLevel = EnchantmentHelper.getItemEnchantmentLevel(ModEnchants.WIND_BURST.get(), weapon);
                    if (windBurstLevel > 0) {
                        doWindBurst(player, windBurstLevel);
                    }

                    // Spawn particles
                    if (player.level() instanceof ServerLevel serverLevel) {
                        serverLevel.sendParticles(ParticleTypes.EXPLOSION, player.getX(), player.getY(), player.getZ(), 1, 0, 0, 0, 0);
                    }

                    // Play sound
                    player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                            SoundEvents.PLAYER_ATTACK_KNOCKBACK, SoundSource.PLAYERS, 1.0F, 1.0F);

                    FALL_DISTANCE.remove(player.getUUID());
                    LAST_SMASH_TIME.put(player.getUUID(), System.currentTimeMillis());
                }
            }
        }
    }

    private static double calculateSmashBonus(double fallDist) {
        double bonus = 0;
        double remaining = fallDist;
        // First 3 blocks: +4 each
        double tier1 = Math.min(remaining, 3.0);
        bonus += tier1 * 4.0;
        remaining -= tier1;
        // Next 5 blocks: +2 each
        double tier2 = Math.min(remaining, 5.0);
        bonus += tier2 * 2.0;
        remaining -= tier2;
        // Beyond: +1 each
        bonus += remaining * 1.0;
        return bonus;
    }

    private static void doWindBurst(Player player, int level) {
        double multipliers[] = {1.2, 1.75, 2.2};
        double mult = multipliers[Math.min(level - 1, 2)];
        double radius = 3.5;
        AABB box = player.getBoundingBox().inflate(radius);
        for (Entity entity : player.level().getEntities(player, box)) {
            if (entity instanceof LivingEntity && entity != player) {
                double dx = entity.getX() - player.getX();
                double dy = entity.getY() - player.getY();
                double dz = entity.getZ() - player.getZ();
                double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
                if (dist < radius && dist > 0) {
                    double strength = (1.0 - dist / radius) * mult;
                    entity.push(dx / dist * strength, 0.5 * strength, dz / dist * strength);
                }
            }
        }
    }
}
