package com.yh.yyydream;

import com.yh.yyydream.message.ItemAbilityHandler;
import com.yh.yyydream.message.MessageUpdateBossBar;
import com.yh.yyydream.util.EntityDataRegistry;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;


import static com.yh.yyydream.init.ModCreativeTab.CREATIVE_MOD_TABS;
import static com.yh.yyydream.init.ModEffects.EFFECTS;
import static com.yh.yyydream.init.ModEntities.ENTITY_TYPES;
import static com.yh.yyydream.init.ModItems.ITEMS;
import static com.yh.yyydream.init.ModParticle.PARTICLE;

@Mod(Yyydream.MODID)
public class Yyydream {

    public static final String MODID = "yyydream";
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    public static final DeferredRegister<EntityDataSerializer<?>> DATA_SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.Keys.ENTITY_DATA_SERIALIZERS, MODID);
    public static final RegistryObject<EntityDataSerializer<?>> OPTIONAL_VEC3_SERIALIZER =
            DATA_SERIALIZERS.register("optional_vec3", () -> EntityDataRegistry.OPTIONAL_VEC3);
    public static CommonProxy PROXY = DistExecutor.runForDist(() -> ClientProxy::new, () -> CommonProxy::new);
    private static final String PROTOCOL_VERSION = "1";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            new ResourceLocation(Yyydream.MODID, "main"),
            () -> PROTOCOL_VERSION,
            PROTOCOL_VERSION::equals,
            PROTOCOL_VERSION::equals
    );
    public static void sendToClient(Object packet, ServerPlayer player) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), packet);
    }
    public static void sendToServer(Object packet) {
        CHANNEL.send(PacketDistributor.SERVER.noArg(), packet);
    }
    public Yyydream() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        modEventBus.addListener(this::commonSetup);
        PROXY.init();
        ENTITY_TYPES.register(modEventBus);

        BLOCKS.register(modEventBus);

        ITEMS.register(modEventBus);
        CREATIVE_MOD_TABS.register(modEventBus);
        DATA_SERIALIZERS.register(modEventBus);
        EFFECTS.register(modEventBus);
        PARTICLE.register(modEventBus);
        MinecraftForge.EVENT_BUS.register(this);

        modEventBus.addListener(this::addCreative);

        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        int id = 0;
        CHANNEL.registerMessage(
                id++,
                MessageUpdateBossBar.class,
                MessageUpdateBossBar::encode,
                MessageUpdateBossBar::new,
                MessageUpdateBossBar::handle
        );
    }
    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ItemAbilityHandler.register();  // 在这里注册你的消息
        });
    }
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
    }
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {

        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
        }
    }
}
