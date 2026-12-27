package com.rasmus.gridmenu.gui;

import com.terraformersmc.modmenu.util.mod.Mod;
import com.terraformersmc.modmenu.util.mod.fabric.FabricIconHandler;
import java.util.Locale;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

/** Drawing and mod icons, which 26.4 and its Mod Menu do differently. */
final class GuiDraw {

    private GuiDraw() {
    }

    static void blit(GuiGraphicsExtractor graphics, Identifier texture, int x, int y, float u, float v,
            int width, int height, int textureWidth, int textureHeight, int color) {
        graphics.blit(RenderPipelines.GUI_TEXTURED, texture, x, y, u, v, width, height, textureWidth, textureHeight, color);
    }

    static void sprite(GuiGraphicsExtractor graphics, Identifier sprite, int x, int y, int width, int height) {
        graphics.blitSprite(RenderPipelines.GUI_TEXTURED, sprite, x, y, width, height);
    }

    /** The registered texture of a mod's icon, or null when it has none. */
    static Identifier icon(Mod mod, FabricIconHandler handler) {
        DynamicTexture texture = mod.getIcon(handler, 64);
        if (texture == null) {
            return null;
        }
        Identifier location = Identifier.fromNamespaceAndPath("gridmenu",
                mod.getId().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_.-]", "_") + "_icon");
        Minecraft.getInstance().getTextureManager().register(location, texture);
        return location;
    }

    /** Icons outlive a resource reload before 26.4. */
    static boolean closed(Identifier icon) {
        return false;
    }
}
