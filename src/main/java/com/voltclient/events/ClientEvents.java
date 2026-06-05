package com.voltclient.events;

import com.voltclient.performance.PerformanceMonitor;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

public class ClientEvents {
    public static void initialize() {
        ClientTickEvents.START_CLIENT_TICK.register(ClientEvents::onClientTickStart);
    }

    private static void onClientTickStart(MinecraftClient client) {
        if (client == null) {
            return;
        }

        PerformanceMonitor.update();
    }
}
