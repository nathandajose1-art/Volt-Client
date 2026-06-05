package com.voltclient.hotbar;

public class VoltConfig {
    public boolean enabled = true;
    public ItemList itemsToSync = new ItemList(true);
    public boolean allowTickSwitches = false;

    public static VoltConfig getInstance() {
        if (instance == null) {
            instance = new VoltConfig();
        }
        return instance;
    }

    private static VoltConfig instance;
}