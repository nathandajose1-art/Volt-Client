package com.voltclient.hotbar;

import net.minecraft.item.ItemStack;

public class HotbarStateCache {
    private int selectedSlot = -1;
    private ItemStack heldItem = ItemStack.EMPTY;
    private boolean dirty = false;

    public void updateSelectedSlot(int selectedSlot, ItemStack heldItem) {
        if (this.selectedSlot != selectedSlot || !ItemStack.areEqual(this.heldItem, heldItem)) {
            this.selectedSlot = selectedSlot;
            this.heldItem = heldItem.copy();
            this.dirty = true;
        }
    }

    public void updateHeldItem(ItemStack heldItem) {
        if (!ItemStack.areEqual(this.heldItem, heldItem)) {
            this.heldItem = heldItem.copy();
            this.dirty = true;
        }
    }

    public boolean isDirty() {
        return dirty;
    }

    public void clearDirty() {
        dirty = false;
    }
}
