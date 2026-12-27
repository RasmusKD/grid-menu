package com.rasmus.gridmenu.mixin;

import com.rasmus.gridmenu.GridMenu;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Every screen change passes through here. */
@Mixin(Gui.class)
public class GuiScreenSwapMixin {

    @ModifyVariable(method = "setScreen", at = @At("HEAD"), argsOnly = true)
    private Screen gridmenu$swapOnSetScreen(Screen screen) {
        return GridMenu.swap(screen);
    }
}
