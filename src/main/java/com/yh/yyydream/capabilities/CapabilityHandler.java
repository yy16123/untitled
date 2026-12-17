package com.yh.yyydream.capabilities;

import com.yh.yyydream.Yyydream;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber(modid = Yyydream.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public final class CapabilityHandler {
    public static final Capability<ArbiterCapability.IArbiterCapability> ARBITER_CAPABILITY = CapabilityManager.get(new CapabilityToken<>(){});
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.register(ArbiterCapability.IArbiterCapability.class);
    }
    @SubscribeEvent
    public static void onAttachCapabilities(AttachCapabilitiesEvent<Entity> event) {
        attachEntityCapability(event);
    }
    public static void attachEntityCapability(AttachCapabilitiesEvent<Entity> e) {
        if (e.getObject() instanceof Player) {
            e.addCapability(ArbiterCapability.ID, new ArbiterCapability.ArbiterProvider());
        }
    }

    @Nullable
    public static <T> T getCapability(Entity entity, Capability<T> capability) {
        if (entity == null) return null;
        if (entity.isRemoved()) return null;
        return entity.getCapability(capability).isPresent() ? entity.getCapability(capability).orElseThrow(() -> new IllegalArgumentException("Lazy optional must not be empty")) : null;
    }
}