package dungeon.items;

import dungeon.creatures.Player;

import java.util.HashMap;

public class Inventory {

    private Player player;
    private HashMap<Item, Integer> inventory;
    private int inventoryCapacity;

    public Inventory(int inventoryCapacity, Player player) {
        inventory = new HashMap<>();
        this.inventoryCapacity = inventoryCapacity;
        this.player = player;
    }

    public boolean putInventory(Item item, int count) {
        // if item exists
        Integer itemCount = inventory.get(item);
        if (itemCount != null) {
            itemCount += count;
            inventory.put(item, itemCount);
            return true;
        }
        // if inventory full
        if (inventory.size() >= inventoryCapacity) {
            return false;
        }

        inventory.put(item, count);
        return true;
    }

    public boolean useInventory(Item item) {
        // if item exists
        Integer itemCount = inventory.get(item);
        if (itemCount != null) {
            item.use(player);
            itemCount--;
            if (itemCount == 0) inventory.remove(item);
            else inventory.put(item, itemCount);
            return true;
        }
        return false;
    }

    public HashMap<Item, Integer> getMap() {
        return inventory;
    }
    public int getSlots() {return inventoryCapacity;}
}
