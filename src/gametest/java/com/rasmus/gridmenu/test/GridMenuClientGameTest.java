package com.rasmus.gridmenu.test;

import com.mojang.blaze3d.platform.InputConstants;
import com.rasmus.gridmenu.GridMenu;
import com.rasmus.gridmenu.gui.GridScreen;
import com.terraformersmc.modmenu.gui.ModsScreen;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;

/** Mod Menu's screen is replaced by the grid, which draws, searches and opens the classic list. */
public class GridMenuClientGameTest implements FabricClientGameTest {

    /** The screen opened last; Minecraft's own getter differs between versions. */
    private static Screen screen;

    @Override
    public void runTest(ClientGameTestContext context) {
        ScreenEvents.AFTER_INIT.register((client, opened, width, height) -> screen = opened);
        context.runOnClient(client -> {
            check(GridMenu.replaceModsScreen(), "the grid replaces the mods screen by default");
            client.setScreenAndShow(new ModsScreen(null));
        });
        context.waitForScreen(GridScreen.class);
        context.waitTicks(20);
        context.takeScreenshot("gridmenu-grid");

        // The loading overlay takes about two seconds to fade once the reload is done.
        var reload = context.computeOnClient(client -> client.reloadResourcePacks());
        context.waitFor(client -> reload.isDone(), 1200);
        context.waitTicks(60);
        context.takeScreenshot("gridmenu-after-reload");

        context.getInput().typeChars("grid");
        context.waitTicks(10);
        context.takeScreenshot("gridmenu-search");
        check(context.computeOnClient(client -> screen.children().stream()
                .anyMatch(child -> child instanceof EditBox box && box.getValue().equals("grid"))),
                "typing goes straight to the search box");
        context.getInput().pressKey(InputConstants.KEY_ESCAPE);
        context.waitTicks(5);

        context.runOnClient(client -> {
            GridMenu.suppressSwap = true;
            client.setScreenAndShow(new ModsScreen(null));
            GridMenu.suppressSwap = false;
        });
        context.waitForScreen(ModsScreen.class);
        context.waitTicks(10);
        context.takeScreenshot("gridmenu-classic");
        context.setScreen(() -> null);
        context.waitTicks(5);
    }

    private static void check(boolean ok, String message) {
        if (!ok) {
            throw new AssertionError(message);
        }
    }
}
