package com.yh.yyydream.item;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.common.ForgeMod;
import org.checkerframework.checker.nullness.qual.NonNull;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.UUID;
import java.util.function.Consumer;

public class Mod_sword extends SwordItem implements GeoItem {
    private final double entityReach;
    private Multimap<Attribute, AttributeModifier> defaultModifiers;
    private static final UUID ENTITY_REACH_UUID = UUID.fromString("3a50f539-0bed-4500-b04f-c76796fbff3d");
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
    }
    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
//            @Override
//            public GeoItemRenderer<?> getCustomRenderer() {
//                return new TheSanctionRenderer();
//            }
            //这里就是决定渲染是哪个文件
        });
    }
    public Mod_sword(Tier tier, int attackDamage, float attackSpeed, double entityReach, Properties properties) {
        super(tier, attackDamage, attackSpeed, properties);
        this.entityReach = entityReach;
        SingletonGeoAnimatable.registerSyncedAnimatable(this);
        this.defaultModifiers = buildModifiers();
    }
    private Multimap<Attribute, AttributeModifier> buildModifiers() {
        ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
        Multimap<Attribute, AttributeModifier> parent = super.getDefaultAttributeModifiers(EquipmentSlot.MAINHAND);
        builder.putAll(parent);
        builder.put(ForgeMod.ENTITY_REACH.get(),
                new AttributeModifier(ENTITY_REACH_UUID, "Weapon modifier", entityReach, AttributeModifier.Operation.ADDITION));
        return builder.build();
    }
    @Override
    @NonNull
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        if (slot == EquipmentSlot.MAINHAND) {
            return this.defaultModifiers;
        }
        return super.getDefaultAttributeModifiers(slot);
    }
}