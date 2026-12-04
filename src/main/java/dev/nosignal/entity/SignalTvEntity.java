package dev.nosignal.entity;

import dev.nosignal.config.NoSignalConfig;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public class SignalTvEntity extends Entity {
    private int age;
    private boolean broadcastStarted;
    public SignalTvEntity(EntityType<? extends SignalTvEntity> type, Level level) { super(type,level); }
    @Override protected void defineSynchedData(SynchedEntityData.Builder builder) {}
    @Override protected void readAdditionalSaveData(net.minecraft.nbt.CompoundTag tag) { age=tag.getInt("Age"); broadcastStarted=tag.getBoolean("Broadcast"); }
    @Override protected void addAdditionalSaveData(net.minecraft.nbt.CompoundTag tag) { tag.putInt("Age",age); tag.putBoolean("Broadcast",broadcastStarted); }
    @Override public void tick() {
        super.tick();
        if (level().isClientSide) return;
        age++;
        if (!broadcastStarted) {
            broadcastStarted=true;
            level().playSound(null, blockPosition(), net.minecraft.sounds.SoundEvents.AMBIENT_CAVE,
                net.minecraft.sounds.SoundSource.AMBIENT, 1.1F, 0.65F);
        }
        if (age >= NoSignalConfig.TV_LIFETIME.get()) discard();
    }
    @Override public boolean isPickable() { return false; }
    @Override public boolean isPushable() { return false; }
    @Override public AABB getBoundingBoxForCulling() { return super.getBoundingBoxForCulling().inflate(2); }
    public Vec3 getRenderOffset(float partialTick) { return Vec3.ZERO; }
}
