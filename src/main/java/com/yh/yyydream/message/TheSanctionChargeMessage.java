package com.yh.yyydream.message;

import com.yh.yyydream.item.The_Sanction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class TheSanctionChargeMessage {
    public TheSanctionChargeMessage() {
    }
    public static TheSanctionChargeMessage read(FriendlyByteBuf buf) {
        return new TheSanctionChargeMessage();
    }
    public static void write(TheSanctionChargeMessage message, FriendlyByteBuf buf) {
    }
    public static class Handler {
        public static void onMessage(TheSanctionChargeMessage message, Supplier<NetworkEvent.Context> ctx) {
            NetworkEvent.Context context = ctx.get();
            context.enqueueWork(() -> {
                ServerPlayer sender = context.getSender();
                if (sender.level() instanceof ServerLevel level) {
                    ItemStack stack = sender.getMainHandItem();
                    if (stack.getItem() instanceof The_Sanction weapon) {
                        weapon.WeaponCharge(sender.level(), sender, stack);
                    }
                }
            });
            context.setPacketHandled(true);
        }
    }
}