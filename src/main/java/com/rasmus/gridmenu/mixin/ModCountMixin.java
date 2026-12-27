package com.rasmus.gridmenu.mixin;

import com.rasmus.gridmenu.GridMenu;
import com.terraformersmc.modmenu.gui.ModsScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.HashSet;
import java.util.Set;

/** Leaves mods behind the privacy lock out of the classic list's total. */
@Mixin(value = ModsScreen.class, remap = false)
public class ModCountMixin {

    @ModifyVariable(method = "formatModCount", at = @At("HEAD"), argsOnly = true)
    private Set<String> gridmenu$dropLockedHidden(Set<String> ids) {
        Set<String> counted = new HashSet<>(ids);
        counted.removeIf(GridMenu::isLockedHidden);
        return counted;
    }
}
