package com.featherlite.client.modules;

import com.featherlite.client.FeatherLiteClient;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class ZoomModule extends Module {
    private final KeyBinding zoomKey;
    private double originalFov = -1;
    private boolean zooming = false;

    public ZoomModule() {
        super("Zoom", true);
        zoomKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.featherlite.zoom",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_C,
                "category.featherlite"
        ));
    }

    @Override
    public void onTick(MinecraftClient client) {
        GameOptions options = FeatherLiteClient.mc().options;
        if (zoomKey.isPressed()) {
            if (!zooming) {
                originalFov = options.getFov().getValue();
                zooming = true;
            }
            // Smoothly approach target FOV
            double target = 20.0;
            double current = options.getFov().getValue();
            double next = current + (target - current) * 0.35;
            options.getFov().setValue(next);
        } else if (zooming) {
            // Smoothly restore
            double current = options.getFov().getValue();
            double next = current + (originalFov - current) * 0.35;
            options.getFov().setValue(next);
            if (Math.abs(next - originalFov) < 0.1) {
                options.getFov().setValue(originalFov);
                zooming = false;
                originalFov = -1;
            }
        }
    }
}