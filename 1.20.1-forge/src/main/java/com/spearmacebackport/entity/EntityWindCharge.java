package com.spearmacebackport.entity;

import com.spearmacebackport.MaceBackportMod;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableProjectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

public class EntityWindCharge extends ThrowableProjectile {
    public EntityWindCharge(EntityType<? extends EntityWindCharge> type, Level level) {
        super(type, level);
    }

    public EntityWindCharge(Level level, LivingEntity shooter) {
        super(null, shooter, level);
    }

    public EntityWindCharge(Level level, double x, double y, double z) {
        super(null, x, y, z, level);
    }

    @Override
    protected void defineSynchedData() {
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            this.level().addParticle(ParticleTypes.GUST, this.getX(), this.getY(), this.getZ(), 0.0, 0.0, 0.0);
        }
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (!this.level().isClientSide) {
            // Wind burst: knockback nearby entities
            double radius = 3.5;
            for (Entity entity : this.level().getEntities(this, this.getBoundingBox().inflate(radius))) {
                if (entity instanceof LivingEntity) {
                    double dx = entity.getX() - this.getX();
                    double dy = entity.getY() - this.getY();
                    double dz = entity.getZ() - this.getZ();
                    double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
                    if (dist < radius && dist > 0) {
                        double knockback = (1.0 - dist / radius) * 0.7;
                        entity.push(dx / dist * knockback, 0.3 + dy / dist * knockback, dz / dist * knockback);
                    }
                }
            }
            this.discard();
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (!this.level().isClientSide && result.getEntity() instanceof LivingEntity) {
            result.getEntity().hurt(this.damageSources().thrown(this, this.getOwner()), 1.0F);
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
    }
}
