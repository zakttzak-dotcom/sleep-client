package com.sleepclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class SleepClient implements ClientModInitializer {
    private boolean menuKeyWasDown = false;

    @Override
    public void onInitializeClient() {
        Config.load();
        Waypoints.load();
        ClientTickEvents.END_CLIENT_TICK.register(this::onTick);
        HudElementRegistry.attachElementAfter(
                VanillaHudElements.CHAT,
                Identifier.of("sleepclient", "hud"),
                Hud::render);
    }

    private void onTick(MinecraftClient mc) {
        if (mc.getWindow() == null) return;
        long window = mc.getWindow().getHandle();

        boolean down = GLFW.glfwGetKey(window, Config.menuKey) == GLFW.GLFW_PRESS;
        if (down && !menuKeyWasDown) {
            if (mc.currentScreen == null && mc.player != null) {
                mc.setScreen(new MenuScreen());
            } else if (mc.currentScreen instanceof MenuScreen) {
                mc.currentScreen.close();
            }
        }
        menuKeyWasDown = down;

        Modules.tick(mc);
    }
}
