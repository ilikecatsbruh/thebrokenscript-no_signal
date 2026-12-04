package dev.nosignal.event.impl;

import dev.nosignal.config.NoSignalConfig;
import dev.nosignal.event.GameEvent;
import dev.nosignal.registry.NoSignalEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class SignalTvEvent implements GameEvent {
    public String id(){return "signal_tv";}
    public int weight(){return NoSignalConfig.TV_ENABLED.get()?NoSignalConfig.TV_WEIGHT.get():0;}
    public void execute(ServerPlayer player) {
        if (!(player.level() instanceof ServerLevel level)) return;
        Vec3 look=player.getLookAngle().normalize();
        Vec3 side=new Vec3(-look.z,0,look.x).normalize();
        for(int i=0;i<12;i++){
            double d=8+player.getRandom().nextDouble()*12;
            Vec3 p=player.position().add(look.scale(d)).add(side.scale(player.getRandom().nextDouble()*8-4));
            BlockPos pos=BlockPos.containing(p);
            if(!level.hasChunkAt(pos) || !level.getBlockState(pos).isAir() ||
               !level.getBlockState(pos.below()).isSolid()) continue;
            if(!level.noCollision((Entity)null,new AABB(pos).inflate(0.1))) continue;
            var tv=NoSignalEntities.SIGNAL_TV.get().create(level);
            if(tv==null) return;
            tv.moveTo(pos.getX()+0.5,pos.getY(),pos.getZ()+0.5,player.getYRot()+180,0);
            level.addFreshEntity(tv);
            return;
        }
    }
}
