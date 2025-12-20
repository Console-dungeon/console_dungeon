package dungeon.items;

import dungeon.creatures.Player;

abstract public class Item {

    private String name;

    public Item(String name) {
        this.name = name;
    }

   abstract public boolean use(Player player);
    @Override
    public String toString() {
        return name;
    }
}
