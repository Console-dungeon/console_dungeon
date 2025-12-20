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

    @Override
    public void onInteract(Player player) {
        // prosta walka aż do śmierci
        Random rand = new Random();
        System.out.println("HP gracza przed: " + player.getHealth());
        System.out.println("HP potwora przed: " + this.health);
        while (player.isAlive() && this.isAlive()) {
            player.attack(this, rand.nextInt(21));
            if (!this.isAlive()) break;
            this.attack(player, rand.nextInt(21));
        }
        System.out.println("HP gracza po: " + player.getHealth());
        System.out.println("HP potwora po: " + this.health);
    }
}
