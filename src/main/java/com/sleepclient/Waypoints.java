package com.sleepclient;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Waypoints {
    public record Waypoint(String name, double x, double y, double z) {}

    public static final List<Waypoint> LIST = new ArrayList<>();

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("sleepclient-waypoints.txt");
    }

    public static void addHere(MinecraftClient mc) {
        if (mc.player == null) return;
        LIST.add(new Waypoint("WP" + (LIST.size() + 1), mc.player.getX(), mc.player.getY(), mc.player.getZ()));
        save();
    }

    public static void clear() {
        LIST.clear();
        save();
    }

    public static void load() {
        LIST.clear();
        Path f = file();
        if (!Files.exists(f)) return;
        try {
            for (String line : Files.readAllLines(f)) {
                String[] s = line.trim().split(" ");
                if (s.length == 4) {
                    LIST.add(new Waypoint(s[0], Double.parseDouble(s[1]), Double.parseDouble(s[2]), Double.parseDouble(s[3])));
                }
            }
        } catch (Exception e) {
            System.err.println("[SleepClient] Could not load waypoints: " + e);
        }
    }

    public static void save() {
        try {
            List<String> lines = new ArrayList<>();
            for (Waypoint w : LIST) {
                lines.add(w.name() + " " + w.x() + " " + w.y() + " " + w.z());
            }
            Files.write(file(), lines);
        } catch (Exception e) {
            System.err.println("[SleepClient] Could not save waypoints: " + e);
        }
    }
}
