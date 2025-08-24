package com.featherlite.client.render;

import com.featherlite.client.FeatherLiteClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.Window;
import net.minecraft.text.Text;

public class KeystrokesRenderer {
    private boolean keyW, keyA, keyS, keyD, keySpace, mouseL, mouseR;

    private void poll() {
        var mc = FeatherLiteClient.mc();
        if (mc == null || mc.options == null) return;
        keyW = mc.options.forwardKey.isPressed();
        keyA = mc.options.leftKey.isPressed();
        keyS = mc.options.backKey.isPressed();
        keyD = mc.options.rightKey.isPressed();
        keySpace = mc.options.jumpKey.isPressed();
        mouseL = mc.options.attackKey.isPressed();
        mouseR = mc.options.useKey.isPressed();
    }

    public void render(DrawContext ctx, int x, int y) {
        poll();
        var mc = FeatherLiteClient.mc();
        int boxW = 22;
        int boxH = 18;
        int gap = 4;

        // Draw WASD
        drawKey(ctx, x + boxW + gap, y, "W", keyW);
        drawKey(ctx, x, y + boxH + gap, "A", keyA);
        drawKey(ctx, x + boxW + gap, y + boxH + gap, "S", keyS);
        drawKey(ctx, x + 2*(boxW + gap), y + boxH + gap, "D", keyD);

        // Space (wide)
        int spaceY = y + 2*(boxH + gap);
        drawKeyWide(ctx, x, spaceY, 3*boxW + 2*gap, "SPACE", keySpace);

        // Mouse buttons
        int mY = spaceY + boxH + gap;
        drawKey(ctx, x, mY, "LMB", mouseL);
        drawKey(ctx, x + boxW + gap, mY, "RMB", mouseR);
    }

    private void drawKey(DrawContext ctx, int x, int y, String label, boolean down) {
        int bg = down ? 0xAAFFFFFF : 0x55FFFFFF;
        int fg = 0xFF000000;
        ctx.fill(x, y, x + 22, y + 18, bg);
        ctx.drawBorder(x, y, 22, 18, 0xFF000000);
        int tx = x + 7;
        int ty = y + 5;
        ctx.drawText(FeatherLiteClient.mc().textRenderer, label, tx, ty, fg, false);
    }

    private void drawKeyWide(DrawContext ctx, int x, int y, int width, String label, boolean down) {
        int bg = down ? 0xAAFFFFFF : 0x55FFFFFF;
        int fg = 0xFF000000;
        ctx.fill(x, y, x + width, y + 18, bg);
        ctx.drawBorder(x, y, width, 18, 0xFF000000);
        int tx = x + (width/2 - 12);
        int ty = y + 5;
        ctx.drawText(FeatherLiteClient.mc().textRenderer, label, tx, ty, fg, false);
    }
}