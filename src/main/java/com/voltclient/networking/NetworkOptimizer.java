package com.voltclient.networking;

public class NetworkOptimizer {
    public static final boolean TCP_NODELAY_ENABLED = true;

    public static void initialize() {
        // TCP_NODELAY enabled for reduced packet latency
        System.setProperty("io.netty.tcpNoDelay", "true");
    }

    public static boolean isTcpNoDelayEnabled() {
        return TCP_NODELAY_ENABLED;
    }
}
