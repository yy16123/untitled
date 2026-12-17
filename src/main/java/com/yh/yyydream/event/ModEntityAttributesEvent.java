package com.yh.yyydream.event;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.entity.Bosses.DreadStarEntity;
import com.yh.yyydream.entity.Monsters.BanesatEntity;
import com.yh.yyydream.entity.Monsters.ForgingPressEntity;
import com.yh.yyydream.entity.Monsters.SlasherEntity;
import com.yh.yyydream.entity.Monsters.WanderEntity;
import com.yh.yyydream.init.ModEntities;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Yyydream.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEntityAttributesEvent {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.DREADSTAR.get(), DreadStarEntity.createAttributes().build());
        event.put(ModEntities.FORGING_PRESS.get(), ForgingPressEntity.createAttributes().build());
        event.put(ModEntities.WANDER.get(), WanderEntity.createAttributes().build());
        event.put(ModEntities.SLASHER.get(), SlasherEntity.createAttributes().build());
        event.put(ModEntities.BANESAT.get(), BanesatEntity.createAttributes().build());
    }
}