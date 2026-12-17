package com.yh.yyydream.entity.Bosses;

import com.yh.yyydream.entity.Monsters.ModMonster;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;

public class BossMonster extends ModMonster {
    public BossMonster(EntityType entity, Level world) {
        super(entity, world);
    }
    @Override
    public boolean removeWhenFarAway(double p_21542_) {
        return false;
    }
    @Override
    protected boolean shouldDespawnInPeaceful() {
        return false;
    }
    @Override
    protected void tickDeath() {
        this.customDeathTime++;
        if (this.customDeathTime >= deathtimer()) {
            this.remove(RemovalReason.KILLED);
        }
    }
}