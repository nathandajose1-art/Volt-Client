package com.voltclient.hotbar;

import net.minecraft.item.Item;
import java.util.HashSet;
import java.util.Set;

public class ItemList {
    private final Set<Item> items = new HashSet<>();
    private final boolean invert;

    public ItemList(boolean invert) {
        this.invert = invert;
    }

    public void add(Item item) {
        items.add(item);
    }

    public boolean isIn(Item item) {
        if (item == null) {
            return invert;
        }
        boolean contains = items.contains(item);
        return invert ? !contains : contains;
    }

    public Set<Item> getItems() {
        return items;
    }
}
