package com.yh.yyydream.client.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import com.yh.yyydream.Yyydream;
import com.yh.yyydream.item.The_Sanction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ItemBar {

    private static final ResourceLocation BASE_TEXTURE =
            new ResourceLocation(Yyydream.MODID, "textures/gui/itembar/sanction_bar_base.png");
    private static final ResourceLocation OVERLAY_TEXTURE =
            new ResourceLocation(Yyydream.MODID, "textures/gui/itembar/sanction_bar_overlay.png");

    private static final int BAR_WIDTH = 85;
    private static final int BAR_HEIGHT = 6;
    private static final int TEXTURE_WIDTH = 128;
    private static final int TEXTURE_HEIGHT = 16;
    private static final int X_OFFSET = 25;
    private static final int Y_OFFSET = 14;

    private static final int OVERLAY_WIDTH = 91;
    private static final int OVERLAY_HEIGHT = 12;
    private static final int OVERLAY_X_OFFSET = 22;
    private static final int OVERLAY_Y_OFFSET = 11;
    private static final int MAX_ENERGY = 100;

    public static void render(GuiGraphics guiGraphics) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null) return;
        ItemStack mainHand = player.getMainHandItem();
        if (!(mainHand.getItem() instanceof The_Sanction)) return;
        int energy = The_Sanction.getEnergy(mainHand);
        float progress = (float) energy / MAX_ENERGY;
        int screenHeight = mc.getWindow().getGuiScaledHeight();
        int baseY = screenHeight - Y_OFFSET - BAR_HEIGHT;
        int overlayY = screenHeight - OVERLAY_Y_OFFSET - OVERLAY_HEIGHT;
        RenderSystem.setShaderTexture(0, BASE_TEXTURE);
        guiGraphics.blit(BASE_TEXTURE, X_OFFSET, baseY,
                0, 0,
                BAR_WIDTH, BAR_HEIGHT,
                TEXTURE_WIDTH, TEXTURE_HEIGHT);
        int fillWidth = (int) (BAR_WIDTH * progress);
        if (fillWidth > 0) {
            guiGraphics.blit(BASE_TEXTURE, X_OFFSET, baseY,
                    0, BAR_HEIGHT,
                    fillWidth, BAR_HEIGHT,
                    TEXTURE_WIDTH, TEXTURE_HEIGHT);
        }
        RenderSystem.setShaderTexture(0, OVERLAY_TEXTURE);
        guiGraphics.blit(OVERLAY_TEXTURE,
                OVERLAY_X_OFFSET, overlayY,
                0, 0,
                OVERLAY_WIDTH, OVERLAY_HEIGHT,
                TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }
}