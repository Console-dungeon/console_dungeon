package dungeon.world;

public class Item {
    private String name;

    public Item(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean use() {
        // placeholder
        return true;
    }

    @Override
    public String toString() {
        return name;
    }
}
