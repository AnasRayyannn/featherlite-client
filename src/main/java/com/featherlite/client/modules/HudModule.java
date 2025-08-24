package com.featherlite.client.modules;

import com.featherlite.client.FeatherLiteClient;
import com.featherlite.client.render.KeystrokesRenderer;
import com.featherlite.client.util.CpsCounter;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

public class HudModule extends Module {
    private final KeystrokesRenderer keys = new KeystrokesRenderer();
    private final CpsCounter leftCps = new CpsCounter();
    private final CpsCounter rightCps = new CpsCounter();
    private final KeyBinding toggleKey;
    private boolean showCoords = true;
    private boolean showFps = true;
    private boolean showKeystrokes = true;
    private boolean showCps = true;

    public HudModule() {
        super("HUD", true);
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.featherlite.hud_toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                "category.featherlite"
        ));

        // Track clicks for CPS (edge detection on attack/use keys)
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client == null || client.options == null) return;
            boolean attackPressed = client.options.attackKey.wasPressed();
            boolean usePressed = client.options.useKey.wasPressed();
            if (attackPressed) leftCps.click();
            if (usePressed) rightCps.click();
        });
    }

    @Override
    public void onTick(MinecraftClient client) {
        if (toggleKey.wasPressed()) {
            showKeystrokes = !showKeystrokes;
        }
    }

    @Override
    public void onHudRender(DrawContext ctx, float tickDelta) {
        var mc = FeatherLiteClient.mc();
        int x = 6;
        int y = 6;

        if (showFps) {
            String fps = "FPS: " + MinecraftClient.getCurrentFps();
            ctx.drawText(mc.textRenderer, fps, x, y, 0xFFFFFF, true);
            y += 12;
        }

        if (showCoords && mc.player != null) {
            BlockPos p = mc.player.getBlockPos();
            String coords = String.format("XYZ: %d / %d / %d", p.getX(), p.getY(), p.getZ());
            ctx.drawText(mc.textRenderer, coords, x, y, 0xFFFFFF, true);
            y += 12;
        }

        if (showCps) {
            String cps = String.format("CPS L:%d R:%d", leftCps.getCps(), rightCps.getCps());
            ctx.drawText(mc.textRenderer, cps, x, y, 0xFFFFFF, true);
            y += 12;
        }

        if (showKeystrokes) {
            keys.render(ctx, 8, y + 6);
        }
    }
}