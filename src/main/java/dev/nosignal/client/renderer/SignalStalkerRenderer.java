package dev.nosignal.client.renderer;

import dev.nosignal.NoSignal;
import dev.nosignal.client.model.SignalStalkerModel;
import dev.nosignal.entity.SignalStalkerEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public final class SignalStalkerRenderer extends MobRenderer<SignalStalkerEntity, SignalStalkerModel> {
    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(NoSignal.MOD_ID, "textures/entity/signal_stalker.png");

    public SignalStalkerRenderer(EntityRendererProvider.Context context) {
        super(context, new SignalStalkerModel(context.bakeLayer(SignalStalkerModel.LAYER)), 0.35F);
    }

    @Override
    public ResourceLocation getTextureLocation(SignalStalkerEntity entity) {
        return TEXTURE;
    }
}
