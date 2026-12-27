# Version splits

One source tree, three jars (26.1/26.2, 26.3 and 26.4). Add new finds here.

## 26.3 is a separate jar

`./gradlew build` produces `gridmenu-X.Y.Z+26.1.jar` (26.1.x and 26.2, Mod Menu >=18). `./gradlew build -PmcTarget=26.3`
produces `gridmenu-X.Y.Z+26.3.jar` (pins in `gradle-26.3.properties`, Minecraft >=26.3 <26.4, Mod Menu >=21). Files under
`src/mc26_3/java` and `src/mc26_3/resources` replace the same-named file of `src/main`; `src/mc26_3/remove.txt` lists main
files the 26.3 jar drops. `verifyMixinClasses` (part of `check`) fails when a mixins.json entry has no class in that variant.
Check each jar against the Minecraft versions it claims without starting the game:
`python <minecraft-mods skill>/scripts/linkcheck.py <jar> <mapped minecraft jar>`.
Expected report: the 26.1 jar lists the `setScreen` handler of `ScreenSwapMixin` as missing on 26.2 (a `require = 0` twin of
`setScreenAndShow`); the 26.3 jar is clean.

| What | 26.1/26.2 | 26.3 | Fix |
|---|---|---|---|
| Key codes | `InputConstants.KEY_F8` = 297 (GLFW keycodes), `org.lwjgl.glfw.GLFW` on the classpath | `KEY_F8` = 65 (SDL scancodes), `KeyEvent.key()` returns them, `org.lwjgl.glfw` is gone | compare `event.key()` with `InputConstants.KEY_*`; the constant is inlined per variant at compile time. Never write a GLFW constant or a number |
| Left mouse button | 0 | 1 | compare `event.button()` with `InputConstants.MOUSE_BUTTON_LEFT` (inlined per variant) |
| Screen setter on `Minecraft` | `setScreen` (26.1), `setScreenAndShow` (26.2) | the swap happens in `Gui` | `ScreenSwapMixin` is dropped (`src/mc26_3/remove.txt`), `GuiScreenSwapMixin` in `src/mc26_3` is required |
| `RenderPipelines.GUI_TEXTURED`, `blit`, `blitSprite` | `com.mojang.blaze3d.pipeline.RenderPipeline` | `com.mojang.renderpearl.api.pipeline.RenderPipeline` | none: the direct names compile per variant, which is why the jars are separate |
| Mod Menu | 18.0.0 (20.0.3 on 26.2) | 21.0.0 | mixins on Mod Menu classes are `@Pseudo`; `modmenu` dependency range is `${modmenu_range}` in `fabric.mod.json` |

Full 26.3 table: kept with the `minecraft-mods` skill.

## 26.4 is a separate jar

`./gradlew build -PmcTarget=26.4` produces `gridmenu-X.Y.Z+26.4.jar` (pins in `gradle-26.4.properties`, `minecraft >=26.4`, Fabric
Loader 0.20 or later). The layers stack: `src/mc26_4` over `src/mc26_3` over `src/main`, and the last same-named file wins.

| What | Up to 26.3 | 26.4 | Fix |
|---|---|---|---|
| Icon textures | kept over a resource reload | external textures are closed by a reload | `GuiDraw.closed` and `releaseIcons` load them again |
| Screen drawing | `extractBackground` and `extractRenderState` take mouse and partial tick | only `GuiGraphicsExtractor`; the rest is `graphics.mouseX()`, `mouseY()`, `partialTicks()` | `ModScreen` base class, replaced in `src/mc26_4` |
| Textured drawing | `RenderPipelines.GUI_TEXTURED` | `client.gui.GuiPipeline.TEXTURED` | `GuiDraw`, replaced in `src/mc26_4` |
| Mod Menu 22 icons | `Mod.getIcon` returns a `DynamicTexture` to register | returns the `Identifier` of a registered texture | `GuiDraw.icon` |
