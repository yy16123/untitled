package com.yh.yyydream.client.event;


import com.yh.yyydream.ClientProxy;
import com.yh.yyydream.Yyydream;
import com.yh.yyydream.client.gui.ItemBar;
import com.yh.yyydream.util.CameraShake;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.client.event.ViewportEvent;

@Mod.EventBusSubscriber(modid = Yyydream.MODID, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void onSetupCamera(ViewportEvent.ComputeCameraAngles event) {

        Player player = Minecraft.getInstance().player;
        if (player == null) return;

        float delta = Minecraft.getInstance().getFrameTime();
        float ticksExistedDelta = player.tickCount + delta;

        if (Minecraft.getInstance().isPaused()) {
            return;
        }

        float shakeAmplitude = 0.0F;

        for (CameraShake cameraShake :
                player.level().getEntitiesOfClass(
                        CameraShake.class,
                        player.getBoundingBox().inflate(20)
                )) {

            if (cameraShake.distanceTo(player) < cameraShake.getRadius()) {
                shakeAmplitude += cameraShake.getShakeAmount(player, delta);
            }
        }

        if (shakeAmplitude > 1.0F) {
            shakeAmplitude = 1.0F;
        }

        event.setPitch((float) (
                event.getPitch()
                        + shakeAmplitude * Math.cos(ticksExistedDelta * 3.0D + 2.0D) * 25.0D
        ));

        event.setYaw((float) (
                event.getYaw()
                        + shakeAmplitude * Math.cos(ticksExistedDelta * 5.0D + 1.0D) * 25.0D
        ));

        event.setRoll((float) (
                event.getRoll()
                        + shakeAmplitude * Math.cos(ticksExistedDelta * 4.0D) * 25.0D
        ));
    }
    //目前渲染会在最上层，以后会更改，从其他模组学习如何设定gui渲染
    @SubscribeEvent
    public static void onRenderGuiOverlay(RenderGuiOverlayEvent.Post event) {
        ItemBar.render(event.getGuiGraphics());
    }
    @SubscribeEvent
    public static void onRenderLivingPre(RenderLivingEvent.Pre event) {
        if (ClientProxy.blockedEntityRenders.contains(event.getEntity().getUUID())) {
            if (!Yyydream.PROXY.isFirstPersonPlayer(event.getEntity())) {
                MinecraftForge.EVENT_BUS.post(new RenderLivingEvent.Post<>(
                        event.getEntity(), event.getRenderer(), event.getPartialTick(),
                        event.getPoseStack(), event.getMultiBufferSource(), event.getPackedLight()));
                event.setCanceled(true);
            }
            ClientProxy.blockedEntityRenders.remove(event.getEntity().getUUID());
        }
    }
}