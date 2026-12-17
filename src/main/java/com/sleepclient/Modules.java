package com.sleepclient;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import org.lwjgl.glfw.GLFW;

import java.util.List;

public class Modules {
    public static final Module SPRINT = new Module("Toggle Sprint", false);
    public static final Module FULLBRIGHT = new Module("Fullbright", false);
    public static final Module ZOOM = new Module("Zoom (hold C)", true);
    public static final Module FPS = new Module("FPS HUD", true);
    public static final Module COORDS = new Module("Coords HUD", true);
    public static final Module KEYSTROKES = new Module("Keystrokes", true);
    public static final Module WAYPOINTS = new Module("Waypoints HUD", true);

    public static final List<Module> ALL = List.of(SPRINT, FULLBRIGHT, ZOOM, FPS, COORDS, KEYSTROKES, WAYPOINTS);

    private static boolean fullbrightApplied = false;
    private static boolean zooming = false;
    private static int savedFov = 70;

    public static void tick(MinecraftClient mc) {
        ClientPlayerEntity p = mc.player;
        if (p == null) return;
        long window = mc.getWindow().getHandle();

        if (SPRINT.enabled && mc.options.forwardKey.isPressed() && !p.isSneaking()
                && !p.horizontalCollision && p.getHungerManager().getFoodLevel() > 6) {
            p.setSprinting(true);
        }

        if (FULLBRIGHT.enabled) {
            p.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 400, 0, false, false, false));
            fullbrightApplied = true;
        } else if (fullbrightApplied) {
            p.removeStatusEffect(StatusEffects.NIGHT_VISION);
            fullbrightApplied = false;
        }

        boolean zoomDown = ZOOM.enabled && mc.currentScreen == null
                && GLFW.glfwGetKey(window, GLFW.GLFW_KEY_C) == GLFW.GLFW_PRESS;
        SimpleOption<Integer> fov = mc.options.getFov();
        if (zoomDown && !zooming) {
            savedFov = fov.getValue();
            zooming = true;
        }
        if (zoomDown) {
            fov.setValue(30);
        } else if (zooming) {
            fov.setValue(savedFov);
            zooming = false;
        }
    }
}
