package dev.nosignal;

import dev.nosignal.command.NoSignalCommands;
import dev.nosignal.config.NoSignalConfig;
import dev.nosignal.registry.NoSignalEntities;
import dev.nosignal.event.EventScheduler;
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
        NeoForge.EVENT_BUS.addListener(EventScheduler::onServerTick);
        NeoForge.EVENT_BUS.addListener(NoSignalCommands::register);
    }
}
