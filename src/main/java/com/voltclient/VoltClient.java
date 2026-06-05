package com.voltclient;

import com.voltclient.accounts.AccountManager;
import com.voltclient.events.ClientEvents;
import com.voltclient.hotbar.VoltHotbarOptimizer;
import com.voltclient.networking.NetworkOptimizer;
import com.voltclient.performance.PerformanceMonitor;
import com.voltclient.settings.SettingsManager;
import com.voltclient.versioning.VersionInfo;

public class VoltClient {
    public static final String MOD_ID = "voltclient";
    public static final String MOD_NAME = "Volt Client";
    public static final VersionInfo VERSION = new VersionInfo("1.0.0", "1.21");

    public static void initializeClient() {
        SettingsManager.initialize();
        AccountManager.initialize();
        PerformanceMonitor.initialize();
        ClientEvents.initialize();
        NetworkOptimizer.initialize();
        VoltHotbarOptimizer.CONFIG = com.voltclient.hotbar.VoltConfig.getInstance();
    }
}
