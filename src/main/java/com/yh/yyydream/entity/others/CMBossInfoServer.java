package com.yh.yyydream.entity.others;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.message.MessageUpdateBossBar;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent.BossBarColor;
import net.minecraft.world.BossEvent.BossBarOverlay;

import java.util.UUID;

public class CMBossInfoServer extends ServerBossEvent {

    private final UUID barId = UUID.randomUUID();
    private final int renderType;

    public CMBossInfoServer(Component name, BossBarColor color, boolean dark, int renderType) {
        super(name, color, BossBarOverlay.PROGRESS);
        this.setDarkenScreen(dark);
        this.renderType = renderType;
    }

    @Override
    public UUID getId() {
        return barId;
    }

    public int getRenderType() {
        return renderType;
    }

    @Override
    public void addPlayer(ServerPlayer player) {
        Yyydream.sendToClient(
                new MessageUpdateBossBar(barId, renderType),
                player
        );
        super.addPlayer(player);
    }

    @Override
    public void removePlayer(ServerPlayer player) {
        Yyydream.sendToClient(
                new MessageUpdateBossBar(barId, -1),
                player
        );
        super.removePlayer(player);
    }
}