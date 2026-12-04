package dev.nosignal.event.impl;
import dev.nosignal.event.GameEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
public final class DistantSoundEvent implements GameEvent {
    public String id(){return "distant_sound";}
    public int weight(){return 5;}
    public void execute(ServerPlayer p){
        double a=p.getRandom().nextDouble()*Math.PI*2,d=18+p.getRandom().nextDouble()*18;
        p.level().playSound(null,p.getX()+Math.cos(a)*d,p.getY(),p.getZ()+Math.sin(a)*d,
            SoundEvents.AMBIENT_CAVE,SoundSource.AMBIENT,0.8F,0.55F);
    }
}
