package dungeon.items;

import dungeon.creatures.Player;
import dungeon.engine.Interactable;
import dungeon.world.Item;
import java.util.HashMap;

public class Chest implements Interactable {

    protected HashMap<Item, Integer> loot;

    public Chest(HashMap<Item, Integer> loot) {
        this.loot = loot;
    }

    public Chest() {}

    @Override
    public void onInteract(Player player) {
        // na razie całościowe przepisanie skrzynki
        // do inventory gracza
        if (loot != null) {
            for (var entry : loot.entrySet()) {
                Item item = entry.getKey();
                int count = entry.getValue();
                player.getInventory().putInventory(item, count);
            }
            loot.clear();
        }
    }
}
