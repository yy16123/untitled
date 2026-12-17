package com.yh.yyydream.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.yh.yyydream.Yyydream;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.BossEvent;
import net.minecraftforge.client.event.CustomizeGuiOverlayEvent;

import java.util.HashMap;
import java.util.Map;

public class CustomBossBar {

    public static Map<Integer, CustomBossBar> customBossBars = new HashMap<>();

    static {
        customBossBars.put(0, new CustomBossBar(
                new ResourceLocation(Yyydream.MODID, "textures/gui/bossbar/dreadstar_bar_base.png"),
                new ResourceLocation(Yyydream.MODID, "textures/gui/bossbar/dreadstar_bar_overlay.png"),
                10, 20, 0, 7, -13, -13, 256, 32, 30, 182, ChatFormatting.DARK_PURPLE
        ));
    }

    private final ResourceLocation baseTexture;
    private final ResourceLocation overlayTexture;
    private final boolean hasOverlay;

    private final int baseHeight;
    private final int baseTextureHeight;
    private final int baseOffsetX;
    private final int baseOffsetY;
    private final int overlayOffsetX;
    private final int overlayOffsetY;
    private final int overlayWidth;
    private final int overlayHeight;

    private final int verticalIncrement;
    private final int getProgress;
    private final ChatFormatting textColor;

    public CustomBossBar(ResourceLocation baseTexture, ResourceLocation overlayTexture,
                         int baseHeight, int baseTextureHeight,
                         int baseOffsetX, int baseOffsetY,
                         int overlayOffsetX, int overlayOffsetY,
                         int overlayWidth, int overlayHeight,
                         int verticalIncrement, int getProgress,
                         ChatFormatting textColor) {

        this.baseTexture = baseTexture;
        this.overlayTexture = overlayTexture;
        this.hasOverlay = overlayTexture != null;
        this.baseHeight = baseHeight;
        this.baseTextureHeight = baseTextureHeight;
        this.baseOffsetX = baseOffsetX;
        this.baseOffsetY = baseOffsetY;
        this.overlayOffsetX = overlayOffsetX;
        this.overlayOffsetY = overlayOffsetY;
        this.overlayWidth = overlayWidth;
        this.overlayHeight = overlayHeight;
        this.verticalIncrement = verticalIncrement;
        this.getProgress = getProgress;
        this.textColor = textColor;
    }

    public void renderBossBar(CustomizeGuiOverlayEvent.BossEventProgress event) {
        GuiGraphics guiGraphics = event.getGuiGraphics();
        int y = event.getY();
        int width = Minecraft.getInstance().getWindow().getGuiScaledWidth();

        RenderSystem.setShaderTexture(0, baseTexture);

        drawBar(guiGraphics,
                event.getX() + baseOffsetX,
                y + baseOffsetY-3,
                event.getBossEvent());

        Component component = event.getBossEvent().getName().copy().withStyle(textColor);

        int textWidth = Minecraft.getInstance().font.width(component);
        int x = width / 2 - textWidth / 2;

        guiGraphics.drawString(Minecraft.getInstance().font, component, x, y - 9, 16777215);

        if (hasOverlay) {
            RenderSystem.setShaderTexture(0, overlayTexture);

            guiGraphics.blit(overlayTexture,
                    event.getX() + baseOffsetX + overlayOffsetX,
                    y + overlayOffsetY + baseOffsetY,
                    0, 0,
                    overlayWidth, overlayHeight,
                    overlayWidth, overlayHeight);
        }

        event.setIncrement(verticalIncrement);
    }

    private void drawBar(GuiGraphics guiGraphics, int x, int y, BossEvent event) {
        guiGraphics.blit(baseTexture, x, y, 0, 0,
                getProgress, baseHeight, 256, baseTextureHeight);

        int i = (int)(event.getProgress() * (getProgress + 1));

        if (i > 0) {
            guiGraphics.blit(baseTexture, x, y,
                    0, baseHeight,
                    i, baseHeight,
                    256, baseTextureHeight);
        }
    }
}
