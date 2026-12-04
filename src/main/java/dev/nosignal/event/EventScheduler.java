package dev.nosignal.event;
import dev.nosignal.config.NoSignalConfig;
import dev.nosignal.event.impl.*;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import java.util.*;
public final class EventScheduler {
    private static final List<GameEvent> EVENTS=List.of(new SignalTvEvent(),new DistantSoundEvent(),new FakeChatEvent());
    private static final Map<UUID,Long> COOLDOWNS=new HashMap<>();
    private static long ticks;
    private EventScheduler(){}
    public static void onServerTick(ServerTickEvent.Post e){
        if(!NoSignalConfig.ENABLED.get())return;
        if(++ticks%NoSignalConfig.INTERVAL.get()!=0)return;
        var players=e.getServer().getPlayerList().getPlayers().stream().filter(EventScheduler::eligible).toList();
        if(players.isEmpty())return;
        ServerPlayer p=players.get(e.getServer().overworld().random.nextInt(players.size()));
        if(ticks<COOLDOWNS.getOrDefault(p.getUUID(),0L))return;
        int total=EVENTS.stream().mapToInt(GameEvent::weight).filter(w->w>0).sum();
        if(total==0)return;
        int roll=p.getRandom().nextInt(total);
        for(GameEvent event:EVENTS){int w=Math.max(0,event.weight());roll-=w;if(roll<0){event.execute(p);COOLDOWNS.put(p.getUUID(),ticks+NoSignalConfig.PLAYER_COOLDOWN.get());break;}}
        COOLDOWNS.keySet().removeIf(id->e.getServer().getPlayerList().getPlayer(id)==null);
    }
    public static boolean eligible(ServerPlayer p){
        if(p.isCreative()&&!NoSignalConfig.ALLOW_CREATIVE.get())return false;
        return !p.isSpectator()||NoSignalConfig.ALLOW_SPECTATOR.get();
    }
    public static List<GameEvent> events(){return EVENTS;}
}
