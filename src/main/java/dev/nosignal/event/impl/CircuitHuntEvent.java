package dev.nosignal.event.impl;

import dev.nosignal.config.NoSignalConfig;
import dev.nosignal.event.GameEvent;
import dev.nosignal.registry.NoSignalEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;

public final class CircuitHuntEvent implements GameEvent {
    @Override public String id() { return "circuit_hunt"; }
    @Override public int weight() {
        return NoSignalConfig.CIRCUIT_HUNT_ENABLED.get()
                ? NoSignalConfig.CIRCUIT_HUNT_WEIGHT.get() : 0;
    }

    @Override
    public void execute(ServerPlayer player) {
        if (!(player.level() instanceof ServerLevel level)) return;
        BlockPos spawnPos = findSpawnPosition(level, player);
        if (spawnPos == null) return;

        Monster hunter = NoSignalEntities.SIGNAL_STALKER.get().create(level);
        if (hunter == null) return;
        hunter.moveTo(spawnPos.getX() + 0.5D, spawnPos.getY(), spawnPos.getZ() + 0.5D,
                player.getYRot() + 180.0F, 0.0F);
        hunter.setTarget(player);
        hunter.setAggressive(true);
        level.addFreshEntity(hunter);
    }

    private static BlockPos findSpawnPosition(ServerLevel level, ServerPlayer player) {
        double base = Math.toRadians(player.getYRot());
        double[] angles = {180, 135, 225, 90, 270, 150, 210};
        for (double offset : angles) {
            double angle = base + Math.toRadians(offset);
            int distance = 10 + player.getRandom().nextInt(9);
            int x = net.minecraft.util.Mth.floor(player.getX() - Math.sin(angle) * distance);
            int z = net.minecraft.util.Mth.floor(player.getZ() + Math.cos(angle) * distance);
            BlockPos feet = new BlockPos(x, player.blockPosition().getY(), z);
            for (int dy = 2; dy >= -3; dy--) {
                BlockPos pos = feet.offset(0, dy, 0);
                if (!level.hasChunkAt(pos) || !level.hasChunkAt(pos.below())) continue;
                if (!level.getBlockState(pos).isAir() || !level.getBlockState(pos.above()).isAir()
                        || !level.getBlockState(pos.below()).isSolid()) continue;
                if (pos.distToCenterSqr(player.position()) < 64.0D) continue;
                return pos;
            }
        }
        return null;
    }
}
