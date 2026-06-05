package com.voltclient;

import net.fabricmc.api.ClientModInitializer;

public class VoltClientEntrypoint implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        VoltClient.initializeClient();
    }
}
