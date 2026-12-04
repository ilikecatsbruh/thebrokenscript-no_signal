package dev.nosignal.event.impl;

import dev.nosignal.config.NoSignalConfig;
import dev.nosignal.event.GameEvent;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.EntityType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

/**
 * Spawns Broken Script entities exclusively through public registry IDs.
 * No classes from the dependency are imported or linked at compile time.
 */
public final class CircuitHuntEvent implements GameEvent {
    private static final Logger LOGGER = LoggerFactory.getLogger("NoSignal/CircuitHunt");

    @Override public String id() { return "circuit_hunt"; }
    @Override public int weight() {
        return NoSignalConfig.CIRCUIT_HUNT_ENABLED.get()
                ? NoSignalConfig.CIRCUIT_HUNT_WEIGHT.get() : 0;
    }

    @Override
    public void execute(ServerPlayer player) {
        if (!(player.level() instanceof ServerLevel level)) return;

        List<EntityType<?>> candidates = new ArrayList<>();
        for (String raw : NoSignalConfig.BROKEN_ENTITY_IDS.get().split(",")) {
            String value = raw.trim();
            if (value.isEmpty() || value.contains("REPLACE_WITH")) continue;
            ResourceLocation id = ResourceLocation.tryParse(value);
            if (id == null) {
                LOGGER.warn("Ignoring invalid configured entity ID '{}'.", value);
                continue;
            }
            EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.getOptional(id).orElse(null);
            if (type == null) {
                LOGGER.warn("No Signal could not find entity type '{}'; skipping it.", id);
                continue;
            }
            candidates.add(type);
        }

        if (candidates.isEmpty()) {
            LOGGER.warn("Circuit hunt skipped: no configured Broken Script entity IDs are registered.");
            return;
        }

        EntityType<?> selected = candidates.get(player.getRandom().nextInt(candidates.size()));
        BlockPos spawnPos = findSpawnPosition(level, player);
        if (spawnPos == null) {
            LOGGER.warn("Circuit hunt skipped: no safe spawn position found near {}.", player.getGameProfile().getName());
            return;
        }

        Entity entity = selected.create(level);
        if (entity == null) {
            LOGGER.warn("Entity type '{}' refused creation; skipping hunt.", BuiltInRegistries.ENTITY_TYPE.getKey(selected));
            return;
        }

        entity.moveTo(spawnPos.getX() + 0.5D, spawnPos.getY(), spawnPos.getZ() + 0.5D,
                player.getYRot() + 180.0F, 0.0F);
        if (entity instanceof Mob mob) {
            mob.setTarget(player);
            mob.setAggressive(true);
        }
        if (!level.addFreshEntity(entity)) {
            LOGGER.warn("Failed to add hunt entity '{}' to the world.", BuiltInRegistries.ENTITY_TYPE.getKey(selected));
        }
    }

    private static BlockPos findSpawnPosition(ServerLevel level, ServerPlayer player) {
        double baseAngle = Math.toRadians(player.getYRot());
        // Try behind first, then either flank. Never select a position closer than 8 blocks.
        double[] offsets = {180.0D, 135.0D, 225.0D, 90.0D, 270.0D, 150.0D, 210.0D};
        for (double offset : offsets) {
            double angle = baseAngle + Math.toRadians(offset);
            int distance = 8 + player.getRandom().nextInt(5);
            int x = net.minecraft.util.Mth.floor(player.getX() - Math.sin(angle) * distance);
            int z = net.minecraft.util.Mth.floor(player.getZ() + Math.cos(angle) * distance);
            BlockPos feet = new BlockPos(x, player.blockPosition().getY(), z);
            for (int dy = 2; dy >= -3; dy--) {
                BlockPos candidate = feet.offset(0, dy, 0);
                if (!level.hasChunkAt(candidate) || !level.hasChunkAt(candidate.below())) continue;
                if (!level.getBlockState(candidate).isAir()
                        || !level.getBlockState(candidate.above()).isAir()
                        || !level.getBlockState(candidate.below()).isSolid()) continue;
                if (candidate.distToCenterSqr(player.position()) < 64.0D) continue;
                return candidate;
            }
        }
        return null;
    }
}
