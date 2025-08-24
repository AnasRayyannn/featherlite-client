package com.featherlite.client.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public abstract class Module {
    protected final String name;
    protected boolean enabled;

    public Module(String name, boolean enabledByDefault) {
        this.name = name;
        this.enabled = enabledByDefault;
    }

    public String getName() { return name; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean e) { this.enabled = e; }

    public void toggle() { this.enabled = !this.enabled; }

    public void onTick(MinecraftClient client) {}
    public void onHudRender(DrawContext ctx, float tickDelta) {}
}