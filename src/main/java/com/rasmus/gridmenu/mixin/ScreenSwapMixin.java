package com.rasmus.gridmenu.mixin;

import com.rasmus.gridmenu.GridMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Every screen change on 26.1. The method moved to Gui in 26.2. */
@Mixin(Minecraft.class)
public class ScreenSwapMixin {

    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true, require = 0)
    private Screen gridmenu$swapOnSetScreen(Screen screen) {
        return GridMenu.swap(screen);
    }
}
