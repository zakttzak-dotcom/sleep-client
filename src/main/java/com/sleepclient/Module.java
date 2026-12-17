package com.sleepclient;

public class Module {
    public final String name;
    public boolean enabled;

    public Module(String name, boolean enabledByDefault) {
        this.name = name;
        this.enabled = enabledByDefault;
    }

    public void toggle() {
        enabled = !enabled;
    }
}
