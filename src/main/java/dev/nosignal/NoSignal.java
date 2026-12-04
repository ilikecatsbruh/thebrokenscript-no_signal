package dev.nosignal;

import dev.nosignal.command.NoSignalCommands;
import dev.nosignal.config.NoSignalConfig;
import dev.nosignal.event.EventScheduler;
import dev.nosignal.registry.NoSignalEntities;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(NoSignal.MOD_ID)
public final class NoSignal {
    public static final String MOD_ID = "no_signal";

    public NoSignal(IEventBus modBus, ModContainer container) {
        NoSignalConfig.register(container);
        NoSignalEntities.ENTITY_TYPES.register(modBus);
        modBus.addListener(this::registerEntityAttributes);
        NeoForge.EVENT_BUS.addListener(EventScheduler::onServerTick);
        NeoForge.EVENT_BUS.addListener(NoSignalCommands::register);
    }

    private void registerEntityAttributes(net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent event) {
        event.put(NoSignalEntities.SIGNAL_STALKER.get(), dev.nosignal.entity.SignalStalkerEntity.createAttributes().build());
    }
}
