package com.yh.yyydream.client.renderer;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.Util;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Function;

public final class YdRenderTypes extends RenderType {

    private YdRenderTypes(String name, VertexFormat format, VertexFormat.Mode mode,
                          int bufferSize, boolean affectsCrumbling, boolean sortOnUpload,
                          Runnable setup, Runnable clear) {
        super(name, format, mode, bufferSize, affectsCrumbling, sortOnUpload, setup, clear);
    }
    public static RenderType getGlowingEffect(ResourceLocation location) {
        return GLOWING_EFFECT.apply(location);
    }

    public static RenderType getEnergyBeam(ResourceLocation texture) {
        return RenderType.create("yyydream:energy_beam",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.QUADS,
                256,
                true,
                true,
                RenderType.CompositeState.builder()
                        .setTextureState(new RenderType.TextureStateShard(texture, false, false))
                        .setShaderState(RenderType.RENDERTYPE_ENERGY_SWIRL_SHADER)
                        .setTransparencyState(RenderType.TRANSLUCENT_TRANSPARENCY)
                        .setCullState(RenderType.NO_CULL)
                        .setLightmapState(RenderType.LIGHTMAP)
                        .setOutputState(RenderType.ITEM_ENTITY_TARGET)
                        .createCompositeState(false)
        );
    }
    public static RenderType getEnergyBeamEnd(ResourceLocation texture) {
        return RenderType.create("yyydream:energy_beam",
                DefaultVertexFormat.NEW_ENTITY,
                VertexFormat.Mode.TRIANGLES,
                256,
                true,
                true,
                RenderType.CompositeState.builder()
                        .setTextureState(new RenderType.TextureStateShard(texture, false, false))
                        .setShaderState(RenderType.RENDERTYPE_ENERGY_SWIRL_SHADER)
                        .setTransparencyState(RenderType.TRANSLUCENT_TRANSPARENCY)
                        .setCullState(RenderType.NO_CULL)
                        .setLightmapState(RenderType.LIGHTMAP)
                        .setOutputState(RenderType.ITEM_ENTITY_TARGET)
                        .createCompositeState(false)
        );
    }
    public static final Function<ResourceLocation, RenderType> GLOWING_EFFECT = Util.memoize(
            p_286169_ -> {
                RenderType.CompositeState rendertype$compositestate = RenderType.CompositeState.builder()
                        .setTextureState(new RenderStateShard.TextureStateShard(p_286169_, false, false))
                        .setShaderState(RENDERTYPE_BEACON_BEAM_SHADER)
                        .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                        .setOverlayState(OVERLAY)
                        .setWriteMaskState(COLOR_WRITE)
                        .createCompositeState(false);


                return create("glow_effect", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256,true,true, rendertype$compositestate);
            }
    );
    public static final Function<ResourceLocation, RenderType> YDEYE = Util.memoize(
            p_286169_ -> {
                RenderType.CompositeState rendertype$compositestate = RenderType.CompositeState.builder()
                        .setShaderState(RENDERTYPE_EYES_SHADER)
                        .setTextureState(new RenderStateShard.TextureStateShard(p_286169_, false, false))
                        .setTransparencyState(ADDITIVE_TRANSPARENCY)
                        .setCullState(NO_CULL)
                        .setWriteMaskState(COLOR_WRITE)
                        .setOverlayState(OVERLAY).
                        createCompositeState(false);


                return create("yd_eyes", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 1536,false,true, rendertype$compositestate);
            }
    );
    public static RenderType getLightTrailEffect(ResourceLocation location) {
        return LIGHT_TRAIL_EFFECT.apply(location);
    }
    public static RenderType getLightTrailEffectyyy(ResourceLocation location) {
        return LIGHT_TRAIL_EFFECTYYY.apply(location);
    }
    public static RenderType YDEyes(ResourceLocation location) {
        return YDEYE.apply(location);
    }
    public static final Function<ResourceLocation, RenderType> LIGHT_TRAIL_EFFECT = Util.memoize(
            p_286155_ -> {
                RenderType.CompositeState rendertype$compositestate = RenderType.CompositeState.builder()
                        .setShaderState(RENDERTYPE_EYES_SHADER)
                        .setTextureState(new TextureStateShard(p_286155_, false, false))
                        .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                        .setOutputState(ITEM_ENTITY_TARGET)
                        .setCullState(NO_CULL)
                        .setLightmapState(LIGHTMAP)
                        .setWriteMaskState(COLOR_WRITE)
                        .setOverlayState(OVERLAY)
                        .createCompositeState(true);

                return create("light_trail_effect", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 1536, true, true, rendertype$compositestate);
            }
    );
    public static final Function<ResourceLocation, RenderType> LIGHT_TRAIL_EFFECTYYY = Util.memoize(
            p_286155_ -> {
                RenderType.CompositeState rendertype$compositestate = RenderType.CompositeState.builder()
                        .setShaderState(RENDERTYPE_EYES_SHADER)
                        .setTextureState(new TextureStateShard(p_286155_, false, false))
                        .setTransparencyState(ADDITIVE_TRANSPARENCY)
                        .setOutputState(ITEM_ENTITY_TARGET)
                        .setCullState(NO_CULL)
                        .setLightmapState(LIGHTMAP)
                        .setWriteMaskState(COLOR_WRITE)
                        .setOverlayState(OVERLAY)
                        .createCompositeState(true);

                return create("light_trail_effectyyy", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 1536, true, true, rendertype$compositestate);
            }
    );
}