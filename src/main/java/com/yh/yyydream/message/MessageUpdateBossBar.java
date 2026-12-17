package com.yh.yyydream.message;

import net.minecraft.network.FriendlyByteBuf;
import com.yh.yyydream.client.ClientBossBarData;
import net.minecraftforge.network.NetworkEvent;

import java.util.UUID;
import java.util.function.Supplier;

public class MessageUpdateBossBar {

    private final UUID bossBarUUID;
    private final int renderType;

    public MessageUpdateBossBar(UUID bossBarUUID, int renderType) {
        this.bossBarUUID = bossBarUUID;
        this.renderType = renderType;
    }

    public MessageUpdateBossBar(FriendlyByteBuf buf) {
        this.bossBarUUID = buf.readUUID();
        this.renderType = buf.readInt();
    }

    public static void encode(MessageUpdateBossBar msg, FriendlyByteBuf buf) {
        buf.writeUUID(msg.bossBarUUID);
        buf.writeInt(msg.renderType);
    }

    public static void handle(MessageUpdateBossBar msg, Supplier<NetworkEvent.Context> ctx) {

        NetworkEvent.Context context = ctx.get();

        context.enqueueWork(() -> {
            if (msg.renderType == -1) {
                ClientBossBarData.remove(msg.bossBarUUID);
            } else {
                ClientBossBarData.setType(msg.bossBarUUID, msg.renderType);
            }
        });

        context.setPacketHandled(true);
    }
}