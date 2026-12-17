package com.sleepclient;

import net.fabricmc.loader.api.FabricLoader;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class Config {
    public static int menuKey = 340;

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("sleepclient.properties");
    }

    public static void load() {
        Path f = file();
        if (!Files.exists(f)) {
            save();
            return;
        }
        try (InputStream in = Files.newInputStream(f)) {
            Properties p = new Properties();
            p.load(in);
            menuKey = Integer.parseInt(p.getProperty("menu_key", "340"));
            for (Module m : Modules.ALL) {
                m.enabled = Boolean.parseBoolean(p.getProperty("module." + m.name, String.valueOf(m.enabled)));
            }
        } catch (Exception e) {
            System.err.println("[SleepClient] Could not load config: " + e);
        }
    }

    public static void save() {
        try (OutputStream out = Files.newOutputStream(file())) {
            Properties p = new Properties();
            p.setProperty("menu_key", String.valueOf(menuKey));
            for (Module m : Modules.ALL) {
                p.setProperty("module." + m.name, String.valueOf(m.enabled));
            }
            p.store(out, "Sleep Client config (menu_key: 340 = Left Shift, 344 = Right Shift)");
        } catch (Exception e) {
            System.err.println("[SleepClient] Could not save config: " + e);
        }
    }
}
