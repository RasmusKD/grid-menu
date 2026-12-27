package com.rasmus.gridmenu.gui;

import com.terraformersmc.modmenu.util.mod.Mod;
import com.terraformersmc.modmenu.util.mod.fabric.FabricIconHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;

/** Drawing and mod icons, which 26.4 and its Mod Menu do differently. */
final class GuiDraw {

    private GuiDraw() {
    }

    static void blit(GuiGraphicsExtractor graphics, Identifier texture, int x, int y, float u, float v,
            int width, int height, int textureWidth, int textureHeight, int color) {
        graphics.blit(GuiPipeline.TEXTURED, texture, x, y, u, v, width, height, textureWidth, textureHeight, color);
    }

    static void sprite(GuiGraphicsExtractor graphics, Identifier sprite, int x, int y, int width, int height) {
        graphics.blitSprite(GuiPipeline.TEXTURED, sprite, x, y, width, height);
    }

    /** The registered texture of a mod's icon, or null when it has none. */
    static Identifier icon(Mod mod, FabricIconHandler handler) {
        return mod.getIcon(handler, 64);
    }

    /** Whether a resource reload has closed this icon's texture. */
    static boolean closed(Identifier icon) {
        return Minecraft.getInstance().getTextureManager().getTexture(icon).textureView().isClosed();
    }
}
