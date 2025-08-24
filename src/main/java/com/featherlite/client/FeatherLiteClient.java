package com.featherlite.client;

import com.featherlite.client.gui.FeatherLiteScreen;
import com.featherlite.client.modules.HudModule;
import com.featherlite.client.modules.ModuleManager;
import com.featherlite.client.modules.ZoomModule;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class FeatherLiteClient implements ClientModInitializer {
    public static final String MOD_ID = "featherlite";
    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        // Register modules
        ModuleManager.register(new HudModule());
        ModuleManager.register(new ZoomModule());

        // Key to open GUI (Right Shift)
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.featherlite.open_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.featherlite"
        ));

        // Tick handler
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openGuiKey.wasPressed()) {
                client.setScreen(new FeatherLiteScreen());
            }
            ModuleManager.onClientTick(client);
        });

        // HUD render
        HudRenderCallback.EVENT.register((drawContext, tickDelta) -> {
            ModuleManager.onHudRender(drawContext, tickDelta);
        });
    }

    public static MinecraftClient mc() {
        return MinecraftClient.getInstance();
    }
}