package com.voltclient.hotbar;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

/**
 * Low-latency hotbar optimizer with single sync pipeline
 * 
 * Architecture:
 * INPUT (keybind/scroll) → setTargetSlot()
 *         ↓
 * TICK LOOP (onClientTick) → decision pipeline
 *         ↓
 * performSync() → actual packet send
 */
public class VoltHotbarOptimizer {
    private static int lastSyncedSlot = -1;
    private static int targetSlot = -1;
    private static boolean sentThisTick = false;
    public static VoltConfig CONFIG = VoltConfig.getInstance();

    /**
     * Called once per client tick START from ClientTickMixin.
     * This is the ONLY entry point for sync decisions.
     */
    public static void onClientTick(MinecraftClient client) {
        if (!CONFIG.enabled) {
            return;
        }

        // Reset per-tick flag at start of tick
        sentThisTick = false;

        if (client.player == null || client.interactionManager == null) {
            return;
        }

        if (client.player.isCreative()) {
            return;
        }

        int currentSlot = client.player.getInventory().getSelectedSlot();

        // Determine which slot to evaluate
        // If targetSlot was set by input, use it; otherwise use current slot
        int slotToSync = (targetSlot >= 0) ? targetSlot : currentSlot;

        // Validate slot range strictly
        if (slotToSync < 0 || slotToSync > 8) {
            targetSlot = -1;
            return;
        }

        // Check if this slot is different from last successfully synced slot
        if (slotToSync == lastSyncedSlot) {
            targetSlot = -1;
            return;
        }

        // Check item filter - ONLY in tick sync pipeline
        if (!CONFIG.itemsToSync.isIn(client.player.getInventory().getStack(slotToSync).getItem())) {
            targetSlot = -1;
            return;
        }

        // All checks passed - perform the sync
        performSync(client, slotToSync);

        // Clear targetSlot after processing
        targetSlot = -1;
    }

    /**
     * Input handlers (keybind, scroll) ONLY call this to set desired slot.
     * They must NEVER call performSync() directly.
     */
    public static void setTargetSlot(int slot) {
        // Validate slot range
        if (slot >= 0 && slot <= 8) {
            targetSlot = slot;
        }
    }

    /**
     * Perform the actual sync operation.
     * Updates client slot, sends packet, marks state.
     * Called ONLY from onClientTick after all decision checks pass.
     * Max 1 per tick due to sentThisTick flag.
     */
    private static void performSync(MinecraftClient client, int slot) {
        if (sentThisTick) {
            return;
        }

        ClientPlayerEntity player = client.player;
        if (player == null) {
            return;
        }

        // Update client-side inventory slot
        player.getInventory().selectedSlot = slot;
        lastSyncedSlot = slot;

        // Send UpdateSelectedSlotC2SPacket via interaction manager
        if (client.interactionManager != null) {
            ((AccessorClientPlayerInteractionManager) client.interactionManager).voltclient$syncSelectedSlot();
        }

        sentThisTick = true;
    }

    public static void reset() {
        lastSyncedSlot = -1;
        targetSlot = -1;
        sentThisTick = false;
    }
}
