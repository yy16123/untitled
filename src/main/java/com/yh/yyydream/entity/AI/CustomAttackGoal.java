//This code is from https://github.com/lender544/new1.20.1/blob/master/src/main/java/com/github/L_Ender/cataclysm/entity/InternalAnimationMonster/AI/InternalAttackGoal.java
package com.yh.yyydream.entity.AI;



import com.yh.yyydream.entity.Monsters.CustomMonster;
import com.yh.yyydream.entity.Monsters.ModMonster;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;

import java.util.EnumSet;

public class CustomAttackGoal extends Goal {
    protected final ModMonster entity;
    protected final int getattackstate;
    protected final int attackstate;
    protected final int attackendstate;
    protected final int attackMaxtick;
    protected final int attackseetick;
    protected final float attackrange;

    public CustomAttackGoal(ModMonster entity, int getattackstate, int attackstate, int attackendstate, int attackMaxtick, int attackseetick, float attackrange) {
        this.entity = entity;
        this.setFlags(EnumSet.of(Flag.MOVE,Flag.LOOK,Flag.JUMP));
        this.getattackstate = getattackstate;
        this.attackstate = attackstate;
        this.attackendstate = attackendstate;
        this.attackMaxtick = attackMaxtick;
        this.attackseetick = attackseetick;
        this.attackrange = attackrange;
    }

    public CustomAttackGoal(ModMonster entity, int getattackstate, int attackstate, int attackendstate,int attackMaxtick,int attackseetick,float attackrange, EnumSet<Flag> interruptFlagTypes) {
        this.entity = entity;
        setFlags(interruptFlagTypes);
        this.getattackstate = getattackstate;
        this.attackstate = attackstate;
        this.attackendstate = attackendstate;
        this.attackMaxtick = attackMaxtick;
        this.attackseetick = attackseetick;
        this.attackrange = attackrange;
    }


    @Override
    public boolean canUse() {
        LivingEntity target = entity.getTarget();
        return target != null && target.isAlive() && this.entity.distanceTo(target) < attackrange && this.entity.getAttackState() == getattackstate;
    }
    @Override
    public boolean isInterruptable() {
        return false;
    }

    @Override
    public void start() {
        this.entity.setAttackState(attackstate);
        this.entity.getNavigation().stop();
    }

    @Override
    public void stop() {
        EndState();
        LivingEntity target = entity.getTarget();
        if (!EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(target)) {
            this.entity.setTarget((LivingEntity)null);
        }
        this.entity.getNavigation().stop();
        if (this.entity.getTarget() == null) {
            this.entity.setAggressive(false);
        }
    }

    protected void EndState() {
        this.entity.setAttackState(attackendstate);
    }

    @Override
    public boolean canContinueToUse() {
        return  this.entity.getAttackState() == attackstate && this.entity.attackTicks <= attackMaxtick;
    }


    public void tick() {
        LivingEntity target = entity.getTarget();

        if(target !=null){
            boolean flag = entity.attackTicks < attackseetick;
            if(flag){
                entity.getLookControl().setLookAt(target,  30.0F, 30.0F);
                entity.lookAt(target, 30.0F, 30.0F);
            }else{
                entity.getLookControl().setLookAt(target,0F, 30.0F);
                entity.setYRot(entity.yRotO);
            }

        }else{
            entity.setYRot(entity.yRotO);
        }

        this.entity.getNavigation().stop();
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

}