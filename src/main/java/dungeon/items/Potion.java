package dungeon.items;

import dungeon.creatures.Player;

public class Potion extends Item{
    private final int HEALTH;

    public Potion(String name, int hlth) {
        super(name);
        this.HEALTH = hlth;
    }

    @Override
    public boolean use(Player player) {
        int hlth = player.getHealth() + HEALTH;
        player.setHealth(Math.min(player.getMAX_HEALTH(), hlth));
        return true;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Potion;
    }

    @Override
    public int hashCode() {
        return 1;
    }

}
