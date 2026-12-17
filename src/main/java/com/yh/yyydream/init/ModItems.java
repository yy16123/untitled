package com.yh.yyydream.init;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.item.The_Arbiter;
import com.yh.yyydream.item.The_Sanction;
import com.yh.yyydream.util.ModTiers;
import net.minecraft.world.item.*;

import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Yyydream.MODID);
    public static final RegistryObject<ForgeSpawnEggItem> DREADSTAR_SPAWN_EGG = ITEMS.register("dreadstar_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.DREADSTAR, 0x9698ab, 0x661a9e, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> FORGING_PRESS_SPAWN_EGG = ITEMS.register("forging_press_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.FORGING_PRESS, 0x661a9e, 0x9698ab, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> BANESAT_SPAWN_EGG = ITEMS.register("banesat_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BANESAT, 0x222228, 0x661a9e, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> WANDER_SPAWN_EGG = ITEMS.register("wander_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.WANDER, 0x661a9e, 0x2c034a, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> SLASHER_SPAWN_EGG = ITEMS.register("slasher_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SLASHER, 0xb5b7c5, 0x2c034a, new Item.Properties()));
    public static final RegistryObject<Item> ADVANCED_ENERGY_CORE = ITEMS.register("advanced_energy_core", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> THE_SANCTION = ITEMS.register("the_sanction",
            () -> new The_Sanction(ModTiers.WEAPON_TIER, new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).setNoRepair().fireResistant()));
    public static final RegistryObject<Item> THE_ARBITER = ITEMS.register("the_arbiter",
            () -> new The_Arbiter(ModTiers.WEAPON_TIER, new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).setNoRepair().fireResistant()));
}