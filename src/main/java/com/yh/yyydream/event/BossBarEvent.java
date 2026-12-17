package com.yh.yyydream.event;

import com.yh.yyydream.client.ClientBossBarData;
import com.yh.yyydream.client.gui.CustomBossBar;
import com.yh.yyydream.Yyydream;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.UUID;

@Mod.EventBusSubscriber(
        modid = Yyydream.MODID,
        bus = Mod.EventBusSubscriber.Bus.FORGE,
        value = Dist.CLIENT
)
public class BossBarEvent {

    @SubscribeEvent
    public static void onBossBar(CustomizeGuiOverlayEvent.BossEventProgress event) {

        UUID id = event.getBossEvent().getId();
        Integer type = ClientBossBarData.map.get(id);

        if (type != null) {
            CustomBossBar bar = CustomBossBar.customBossBars.get(type);

            if (bar != null) {
                bar.renderBossBar(event);
                event.setCanceled(true);
            }
        }
    }
}