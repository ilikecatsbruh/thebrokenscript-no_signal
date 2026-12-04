package dev.nosignal.event.impl;

import dev.nosignal.config.NoSignalConfig;
import dev.nosignal.event.GameEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

public final class BackroomsEchoEvent implements GameEvent {
    @Override public String id() { return "backrooms_echo"; }
    @Override public int weight() {
        return NoSignalConfig.BACKROOMS_ECHO.get() ? NoSignalConfig.ECHO_WEIGHT.get() : 0;
    }

    @Override
    public void execute(ServerPlayer player) {
        double angle = player.getRandom().nextDouble() * Math.PI * 2.0D;
        double distance = 18.0D + player.getRandom().nextDouble() * 28.0D;
        BlockPos source = BlockPos.containing(
                player.getX() + Math.cos(angle) * distance,
                player.getY() + (player.getRandom().nextBoolean() ? 3 : -2),
                player.getZ() + Math.sin(angle) * distance);
        if (!player.level().hasChunkAt(source)) return;
        // A low, distant cave resonance sells impossible space without teleporting the player.
        player.level().playSound(null, source, SoundEvents.AMBIENT_CAVE,
                SoundSource.AMBIENT, 0.65F, 0.42F + player.getRandom().nextFloat() * 0.18F);
    }
}
