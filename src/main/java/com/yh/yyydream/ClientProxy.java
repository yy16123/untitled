package com.yh.yyydream;

import com.yh.yyydream.init.ModKeybind;
import com.yh.yyydream.message.ItemAbilityHandler;
import com.yh.yyydream.message.TheSanctionChargeMessage;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@OnlyIn(Dist.CLIENT)
@Mod.EventBusSubscriber(modid = Yyydream.MODID, value = Dist.CLIENT)
public class ClientProxy extends CommonProxy {
    public void init() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::registerKeybinds);
    }
    private void registerKeybinds(RegisterKeyMappingsEvent e) {
        e.register(ModKeybind.MOD_ABILITY);
    }
    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {

        if (ModKeybind.MOD_ABILITY.consumeClick()) {
            // 发送网络包到服务端（PacketHandler 待创建）
            Yyydream.CHANNEL.sendToServer(new TheSanctionChargeMessage());
        }
    }
}