package com.voltclient.settings;

import java.util.HashMap;
import java.util.Map;

public class SettingsManager {
    public enum ThemeMode { DARK, LIGHT }
    public enum PerformanceMode { ULTRA, BALANCED, PERFORMANCE, POTATO }

    private static final Map<String, Object> settings = new HashMap<>();

    public static void initialize() {
        settings.put("themeMode", ThemeMode.DARK);
        settings.put("accentColor", 0xFF4AB3FF);
        settings.put("blurQuality", 2);
        settings.put("performanceMode", PerformanceMode.BALANCED);
        settings.put("uiScale", 1.0f);
    }

    public static ThemeMode getThemeMode() {
        return (ThemeMode) settings.getOrDefault("themeMode", ThemeMode.DARK);
    }

    public static void setThemeMode(ThemeMode mode) {
        settings.put("themeMode", mode);
    }

    public static int getAccentColor() {
        return (int) settings.getOrDefault("accentColor", 0xFF4AB3FF);
    }

    public static void setAccentColor(int color) {
        settings.put("accentColor", color);
    }

    public static int getBlurQuality() {
        return (int) settings.getOrDefault("blurQuality", 1);
    }

    public static void setBlurQuality(int quality) {
        settings.put("blurQuality", quality);
    }

    public static PerformanceMode getPerformanceMode() {
        return (PerformanceMode) settings.getOrDefault("performanceMode", PerformanceMode.BALANCED);
    }

    public static void setPerformanceMode(PerformanceMode mode) {
        settings.put("performanceMode", mode);
    }

    public static float getUiScale() {
        return (float) settings.getOrDefault("uiScale", 1.0f);
    }

    public static void setUiScale(float scale) {
        settings.put("uiScale", Math.max(0.5f, Math.min(scale, 2.5f)));
    }
}
