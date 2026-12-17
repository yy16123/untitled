package com.yh.yyydream;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

@Mod.EventBusSubscriber(modid = Yyydream.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config {
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

    static {
        BUILDER.push("dreadstar");
    }

    public static final ForgeConfigSpec.ConfigValue<Double> DREADSTAR_DAMAGE_CAP = BUILDER
            .comment("Single damage cap for DreadStar")
            .define("damageCap", 20.0);

    // 将来在此处添加更多 DreadStar 的配置项...

    static {
        BUILDER.pop();
    }

    public static final ForgeConfigSpec SPEC = BUILDER.build();


    public static double dreadStarDamageCap;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
        dreadStarDamageCap = DREADSTAR_DAMAGE_CAP.get();
    }
}