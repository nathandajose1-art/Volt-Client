package com.voltclient.versioning;

public class VersionInfo {
    private final String clientVersion;
    private final String minecraftVersion;

    public VersionInfo(String clientVersion, String minecraftVersion) {
        this.clientVersion = clientVersion;
        this.minecraftVersion = minecraftVersion;
    }

    public String getClientVersion() {
        return clientVersion;
    }

    public String getMinecraftVersion() {
        return minecraftVersion;
    }
}
