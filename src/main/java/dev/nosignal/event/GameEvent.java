package dev.nosignal.event;
import net.minecraft.server.level.ServerPlayer;
public interface GameEvent {
    String id();
    int weight();
    void execute(ServerPlayer player);
}
