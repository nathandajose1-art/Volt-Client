package com.voltclient.performance;

import com.voltclient.settings.SettingsManager;
import net.minecraft.client.MinecraftClient;

public class PerformanceMonitor {
    private static long lastFrameTime = System.nanoTime();
    private static float fps = 60f;
    private static float frameTimeMs = 16.67f;
    private static float usedMemoryMb = 0f;

    public static void initialize() {
        lastFrameTime = System.nanoTime();
        update();
    }

    public static void update() {
        long now = System.nanoTime();
        float deltaMs = (now - lastFrameTime) / 1_000_000f;
        if (deltaMs > 0) {
            frameTimeMs = deltaMs;
            fps = 1000f / deltaMs;
        }
        lastFrameTime = now;
        Runtime runtime = Runtime.getRuntime();
        usedMemoryMb = (runtime.totalMemory() - runtime.freeMemory()) / (1024f * 1024f);
        if (SettingsManager.getPerformanceMode() == SettingsManager.PerformanceMode.POTATO) {
            fps = Math.min(fps, 120f);
        }
    }

    public static float getFps() {
        return fps;
    }

    public static float getFrameTimeMs() {
        return frameTimeMs;
    }

    public static float getUsedMemoryMb() {
        return usedMemoryMb;
    }

    public static String getStatusLine() {
        MinecraftClient client = MinecraftClient.getInstance();
        String worldText = client.world != null ? client.world.getRegistryKey().getValue().toString() : "No world";
        return String.format("FPS %.0f · %.1fms · %s", fps, frameTimeMs, worldText);
    }
}
