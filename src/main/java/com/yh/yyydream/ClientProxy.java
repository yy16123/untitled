package com.yh.yyydream;

import com.yh.yyydream.init.ModKeybind;
import com.yh.yyydream.message.ItemAbilityHandler;
import com.yh.yyydream.message.TheSanctionChargeMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@OnlyIn(Dist.CLIENT)
@Mod.EventBusSubscriber(modid = Yyydream.MODID, value = Dist.CLIENT)
public class ClientProxy extends CommonProxy {
    public static List<UUID> blockedEntityRenders = new ArrayList<>();

    @Override
    public void blockRenderingEntity(UUID id) {
        blockedEntityRenders.add(id);
    }

    @Override
    public void releaseRenderingEntity(UUID id) {
        blockedEntityRenders.remove(id);
    }

    @Override
    public boolean isFirstPersonPlayer(Entity entity) {
        return entity == Minecraft.getInstance().cameraEntity
                && Minecraft.getInstance().options.getCameraType().isFirstPerson();
    }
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