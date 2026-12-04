package dev.nosignal.event;

import dev.nosignal.config.NoSignalConfig;
import dev.nosignal.event.impl.*;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.tick.ServerTickEvent;

import java.util.*;

public final class EventScheduler {
    private static final List<GameEvent> EVENTS = List.of(
            new SignalTvEvent(),
            new CircuitHuntEvent(),
            new DistantSoundEvent(),
            new BackroomsEchoEvent(),
            new FakeChatEvent()
    );
    private static final Map<UUID, Long> COOLDOWNS = new HashMap<>();
    private static long ticks;

    private EventScheduler() {}

    public static void onServerTick(ServerTickEvent.Post event) {
        if (!NoSignalConfig.ENABLED.get()) return;
        if (++ticks % NoSignalConfig.INTERVAL.get() != 0) return;

        var players = event.getServer().getPlayerList().getPlayers().stream()
                .filter(EventScheduler::eligible).toList();
        if (players.isEmpty()) return;

        ServerPlayer target = players.get(event.getServer().overworld().random.nextInt(players.size()));
        if (ticks < COOLDOWNS.getOrDefault(target.getUUID(), 0L)) return;

        int totalWeight = EVENTS.stream().mapToInt(e -> Math.max(0, e.weight())).sum();
        if (totalWeight == 0) return;
        int roll = target.getRandom().nextInt(totalWeight);
        for (GameEvent gameEvent : EVENTS) {
            roll -= Math.max(0, gameEvent.weight());
            if (roll < 0) {
                gameEvent.execute(target);
                COOLDOWNS.put(target.getUUID(), ticks + NoSignalConfig.PLAYER_COOLDOWN.get());
                break;
            }
        }
        COOLDOWNS.keySet().removeIf(id -> event.getServer().getPlayerList().getPlayer(id) == null);
    }

    public static boolean eligible(ServerPlayer player) {
        if (player.isCreative() && !NoSignalConfig.ALLOW_CREATIVE.get()) return false;
        return !player.isSpectator() || NoSignalConfig.ALLOW_SPECTATOR.get();
    }

    public static List<GameEvent> events() { return EVENTS; }

    public static GameEvent find(String id) {
        return EVENTS.stream().filter(e -> e.id().equalsIgnoreCase(id)).findFirst().orElse(null);
    }
}
