package dungeon.creatures;

import java.util.Random;

public class Monster extends Creature {

    private double lootDropChance;

    public Monster(int health, int strength, int level, int armor, String name) {
        super(health, strength, level, armor, name);
        this.lootDropChance = new Random().nextDouble(0.0, 1.0);
    }

    @Override
    public String toString() {
        return "";
    }

    @Override
    public void onDeath(Creature attacker) {
        if (attacker instanceof Player player) {
            player.setExperience(level); // monster level

            // player.getInventory().put();
            // do stworzenia loot droping
            // oczekiwanie na klasy loot'u, generatora?

        }
    }
}
