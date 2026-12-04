package dev.nosignal.registry;

import dev.nosignal.NoSignal;
import dev.nosignal.entity.SignalStalkerEntity;
import dev.nosignal.entity.SignalTvEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class NoSignalEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, NoSignal.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<SignalTvEntity>> SIGNAL_TV =
            ENTITY_TYPES.register("signal_tv", () -> EntityType.Builder
                    .<SignalTvEntity>of(SignalTvEntity::new, MobCategory.MISC)
                    .sized(0.9F, 1.4F).clientTrackingRange(8).updateInterval(20).build("signal_tv"));

    public static final DeferredHolder<EntityType<?>, EntityType<SignalStalkerEntity>> SIGNAL_STALKER =
            ENTITY_TYPES.register("signal_stalker", () -> EntityType.Builder
                    .<SignalStalkerEntity>of(SignalStalkerEntity::new, MobCategory.MONSTER)
                    .sized(0.72F, 3.1F).clientTrackingRange(10).updateInterval(2).build("signal_stalker"));

    private NoSignalEntities() {}
}
