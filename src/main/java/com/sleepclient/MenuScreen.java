package com.sleepclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MenuScreen extends Screen {
    private static final int BTN_W = 140;
    private static final int BTN_H = 20;

    public MenuScreen() {
        super(Text.literal("Sleep Client"));
    }

    private static Text label(Module m) {
        return Text.literal(m.name + ": " + (m.enabled ? "\u00a7aON" : "\u00a7cOFF"));
    }

    @Override
    protected void init() {
        int left = width / 2 - BTN_W - 3;
        int right = width / 2 + 3;
        int top = 38;

        for (int i = 0; i < Modules.ALL.size(); i++) {
            Module m = Modules.ALL.get(i);
            int x = (i % 2 == 0) ? left : right;
            int y = top + (i / 2) * 24;
            addDrawableChild(ButtonWidget.builder(label(m), b -> {
                m.toggle();
                b.setMessage(label(m));
                Config.save();
            }).dimensions(x, y, BTN_W, BTN_H).build());
        }

        int rows = (Modules.ALL.size() + 1) / 2;
        int wy = top + rows * 24 + 10;
        addDrawableChild(ButtonWidget.builder(Text.literal("Save waypoint here"),
                b -> Waypoints.addHere(MinecraftClient.getInstance()))
                .dimensions(left, wy, BTN_W, BTN_H).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Clear waypoints"),
                b -> Waypoints.clear())
                .dimensions(right, wy, BTN_W, BTN_H).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Close"), b -> close())
                .dimensions(width / 2 - 50, wy + 30, 100, BTN_H).build());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        Text title = Text.literal("\u00a7bSleep Client");
        ctx.drawTextWithShadow(textRenderer, title, width / 2 - textRenderer.getWidth(title) / 2, 16, 0xFFFFFFFF);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}.
