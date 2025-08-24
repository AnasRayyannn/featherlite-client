package com.featherlite.client.gui;

import com.featherlite.client.modules.Module;
import com.featherlite.client.modules.ModuleManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

import java.util.List;

public class FeatherLiteScreen extends Screen {
    private final List<Module> modules = ModuleManager.getModules();

    public FeatherLiteScreen() {
        super(Text.literal("FeatherLite"));
    }

    @Override
    protected void init() {
        // Simple clickable list; click on a module name to toggle
        super.init();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int x = 20;
        int y = 40;
        int lineH = 16;
        for (Module m : modules) {
            int w = textRenderer.getWidth(m.getName());
            if (mouseX >= x && mouseX <= x + w + 8 && mouseY >= y - 2 && mouseY <= y + lineH) {
                m.toggle();
                return true;
            }
            y += lineH + 6;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        this.renderBackground(ctx);
        ctx.drawCenteredTextWithShadow(textRenderer, "FeatherLite Client", this.width/2, 16, 0xFFFFFF);

        int x = 20;
        int y = 40;
        int lineH = 16;
        for (Module m : modules) {
            int col = m.isEnabled() ? 0x00FF00 : 0xFF5555;
            String line = String.format("[%s] %s", m.isEnabled() ? "ON" : "OFF", m.getName());
            ctx.drawTextWithShadow(textRenderer, line, x, y, col);
            y += lineH + 6;
        }

        super.render(ctx, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}