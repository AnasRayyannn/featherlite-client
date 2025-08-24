package com.featherlite.client.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private static final List<Module> MODULES = new ArrayList<>();

    public static void register(Module module) {
        MODULES.add(module);
    }

    public static List<Module> getModules() {
        return MODULES;
    }

    public static Module getByName(String name) {
        return MODULES.stream().filter(m -> m.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }

    public static void onClientTick(MinecraftClient client) {
        for (Module m : MODULES) if (m.isEnabled()) m.onTick(client);
    }

    public static void onHudRender(DrawContext ctx, float tickDelta) {
        for (Module m : MODULES) if (m.isEnabled()) m.onHudRender(ctx, tickDelta);
    }
}