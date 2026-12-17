package com.yh.yyydream.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import static com.yh.yyydream.Yyydream.MODID;
import static com.yh.yyydream.init.ModItems.*;

public class ModCreativeTab {
public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
public static final RegistryObject<CreativeModeTab> YYY_TAB = CREATIVE_MOD_TABS.register("yyy_tab", () -> CreativeModeTab.builder().icon(() -> new ItemStack(THE_SANCTION.get())).title(Component.translatable("itemGroup.yyy_tab")).displayItems((pParameters, pOutput) -> {
    //物品
    pOutput.accept(ADVANCED_ENERGY_CORE.get());
    //武器
    pOutput.accept(THE_SANCTION.get());
    pOutput.accept(THE_ARBITER.get());
    //刷怪蛋
    pOutput.accept(FORGING_PRESS_SPAWN_EGG.get());
    pOutput.accept(WANDER_SPAWN_EGG.get());
    pOutput.accept(SLASHER_SPAWN_EGG.get());
    pOutput.accept(BANESAT_SPAWN_EGG.get());
    pOutput.accept(DREADSTAR_SPAWN_EGG.get());
}).build());
}
