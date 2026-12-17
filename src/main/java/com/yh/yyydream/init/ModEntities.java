package com.yh.yyydream.init;

import com.yh.yyydream.Yyydream;
import com.yh.yyydream.entity.Bosses.DreadStarEntity;
import com.yh.yyydream.entity.Monsters.BanesatEntity;
import com.yh.yyydream.entity.Monsters.ForgingPressEntity;
import com.yh.yyydream.entity.Monsters.SlasherEntity;
import com.yh.yyydream.entity.Monsters.WanderEntity;
import com.yh.yyydream.entity.projectile.*;
import com.yh.yyydream.util.CameraShake;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Yyydream.MODID);
    public static final RegistryObject<EntityType<DreadStarEntity>> DREADSTAR = ENTITY_TYPES.register("dreadstar", () -> EntityType.Builder.of(DreadStarEntity::new, MobCategory.MONSTER).sized(3.4f, 6.5f).build("dreadstar"));
    public static final RegistryObject<EntityType<BanesatEntity>> BANESAT = ENTITY_TYPES.register("banesat", () -> EntityType.Builder.of(BanesatEntity::new, MobCategory.MONSTER).sized(2.2f, 4.8f).build("banesat"));
    public static final RegistryObject<EntityType<ForgingPressEntity>> FORGING_PRESS = ENTITY_TYPES.register("forging_press", () -> EntityType.Builder.of(ForgingPressEntity::new, MobCategory.MONSTER).sized(1.8f, 3.2f).build("forging_press"));
    public static final RegistryObject<EntityType<WanderEntity>> WANDER = ENTITY_TYPES.register("wander", () -> EntityType.Builder.of(WanderEntity::new, MobCategory.MONSTER).sized(0.7f, 1.5f).build("wander"));
    public static final RegistryObject<EntityType<SlasherEntity>> SLASHER = ENTITY_TYPES.register("slasher", () -> EntityType.Builder.of(SlasherEntity::new, MobCategory.MONSTER).sized(1.2f, 4.0f).build("slasher"));
    public static final RegistryObject<EntityType<CameraShake>> CAMERA_SHAKE = ENTITY_TYPES.register("camera_shake", () -> EntityType.Builder.<CameraShake>of(CameraShake::new, MobCategory.MISC).fireImmune().noSummon().sized(1.0f, 1.0f).setUpdateInterval(Integer.MAX_VALUE).build("camera_shake"));
    public static final RegistryObject<EntityType<DreadstarBulletEntity>> DREADSTAR_BULLET = ENTITY_TYPES.register("dreadstar_bullet", () -> EntityType.Builder.<DreadstarBulletEntity>of(DreadstarBulletEntity::new, MobCategory.MISC).fireImmune().sized(0.5f, 0.5f).build("dreadstar_bullet"));
    public static final RegistryObject<EntityType<DreadstarBombEntity>> DREADSTAR_BOMB = ENTITY_TYPES.register("dreadstar_bomb", () -> EntityType.Builder.<DreadstarBombEntity>of(DreadstarBombEntity::new, MobCategory.MISC).fireImmune().sized(0.5f, 0.5f).build("dreadstar_bomb"));
    public static final RegistryObject<EntityType<DreadstarMeteorEntity>> DREADSTAR_METEOR = ENTITY_TYPES.register("dreadstar_meteor", () -> EntityType.Builder.<DreadstarMeteorEntity>of(DreadstarMeteorEntity::new, MobCategory.MISC).fireImmune().sized(0.5f, 0.5f).build("dreadstar_meteor"));
    public static final RegistryObject<EntityType<SanctionEnergyBeamEntity>> SANCTION_ENERGY_BEAM = ENTITY_TYPES.register("sanction_energy_beam", () -> EntityType.Builder.<SanctionEnergyBeamEntity>of(SanctionEnergyBeamEntity::new, MobCategory.MISC).sized(1F, 1F).clientTrackingRange(6).updateInterval(2).fireImmune().build("sanction_energy_beam"));
    public static final RegistryObject<EntityType<BanesatBeamEntity>> BANESAT_BEAM = ENTITY_TYPES.register("banesat_beam", () -> EntityType.Builder.<BanesatBeamEntity>of(BanesatBeamEntity::new, MobCategory.MISC).sized(1F, 1F).clientTrackingRange(6).updateInterval(2).fireImmune().build("banesat_beam"));
    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}