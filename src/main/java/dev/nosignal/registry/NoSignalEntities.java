package dev.nosignal.registry;

import dev.nosignal.NoSignal;
import dev.nosignal.entity.SignalTvEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public final class NoSignalEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES=DeferredRegister.create(Registries.ENTITY_TYPE, NoSignal.MOD_ID);
    public static final DeferredHolder<EntityType<?>,EntityType<SignalTvEntity>> SIGNAL_TV=ENTITY_TYPES.register("signal_tv",
        () -> EntityType.Builder.<SignalTvEntity>of(SignalTvEntity::new, MobCategory.MISC)
            .sized(0.9F,1.4F).clientTrackingRange(8).updateInterval(20).build("signal_tv"));
    private NoSignalEntities() {}
}
