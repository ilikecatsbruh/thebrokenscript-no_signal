package dev.nosignal.event.impl;
import dev.nosignal.event.GameEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
public final class FakeChatEvent implements GameEvent {
    public String id(){return "fake_chat";}
    public int weight(){return 2;}
    public void execute(ServerPlayer p){
        String[] lines={"<null> can you hear that?","<Steve> joined the game","<unknown> don't turn around","<Player_0> left the game"};
        p.sendSystemMessage(Component.literal(lines[p.getRandom().nextInt(lines.length)]));
    }
}
