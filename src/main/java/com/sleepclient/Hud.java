package com.sleepclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

public class Hud {
    private static final int WHITE = 0xFFFFFFFF;

    public static void render(DrawContext ctx, RenderTickCounter tick) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;
        TextRenderer tr = mc.textRenderer;
        int y = 4;

        if (Modules.FPS.enabled) {
            ctx.drawTextWithShadow(tr, mc.getCurrentFps() + " FPS", 4, y, WHITE);
            y += 10;
        }
        if (Modules.COORDS.enabled) {
            String c = String.format("XYZ: %.1f / %.1f / %.1f", mc.player.getX(), mc.player.getY(), mc.player.getZ());
            ctx.drawTextWithShadow(tr, c, 4, y, WHITE);
            y += 10;
        }
        if (Modules.WAYPOINTS.enabled) {
            for (Waypoints.Waypoint w : Waypoints.LIST) {
                double dx = w.x() - mc.player.getX();
                double dy = w.y() - mc.player.getY();
                double dz = w.z() - mc.player.getZ();
                int dist = (int) Math.sqrt(dx * dx + dy * dy + dz * dz);
                String s = String.format("%s  %d, %d, %d  (%dm)", w.name(), (int) w.x(), (int) w.y(), (int) w.z(), dist);
                ctx.drawTextWithShadow(tr, s, 4, y, 0xFF9FE8FF);
                y += 10;
            }
        }
        if (Modules.KEYSTROKES.enabled) {
            int x = ctx.getScaledWindowWidth() - 70;
            int by = ctx.getScaledWindowHeight() - 90;
            key(ctx, tr, "W", mc.options.forwardKey.isPressed(), x + 22, by, 20);
            key(ctx, tr, "A", mc.options.leftKey.isPressed(), x, by + 22, 20);
            key(ctx, tr, "S", mc.options.backKey.isPressed(), x + 22, by + 22, 20);
            key(ctx, tr, "D", mc.options.rightKey.isPressed(), x + 44, by + 22, 20);
            boolean jump = mc.options.jumpKey.isPressed();
            ctx.fill(x, by + 44, x + 64, by + 54, jump ? 0xAAFFFFFF : 0x66000000);
        }
    }

    private static void key(DrawContext ctx, TextRenderer tr, String label, boolean down, int x, int y, int size) {
        ctx.fill(x, y, x + size, y + size, down ? 0xAAFFFFFF : 0x66000000);
        int tx = x + (size - tr.getWidth(label)) / 2;
        int ty = y + (size - 8) / 2;
        ctx.drawTextWithShadow(tr, label, tx, ty, down ? 0xFF000000 : WHITE);
    }
}
