package dev.nosignal.client;

import dev.nosignal.NoSignal;
import dev.nosignal.client.model.SignalStalkerModel;
import dev.nosignal.client.renderer.SignalStalkerRenderer;
import dev.nosignal.registry.NoSignalEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = NoSignal.MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class NoSignalClient {
    private NoSignalClient() {}

    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(SignalStalkerModel.LAYER, SignalStalkerModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(NoSignalEntities.SIGNAL_STALKER.get(), SignalStalkerRenderer::new);
    }
}
