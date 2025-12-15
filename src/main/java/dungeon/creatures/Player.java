package dungeon.creatures;

import dungeon.items.Inventory;
import dungeon.world.Item;
import java.util.HashMap;

public class Player extends Creature {
    private int experience;
    private Inventory inventory;
    private final String name;

    public Player(String name) {
        this(5, 1, 2, name);
    }

    public Player(int strength, int level, int armor, String name) {
        super(strength, level, armor, name);

        this.name = name;
        this.experience = 0;
        this.inventory = new Inventory(10);
    }

    public boolean setExperience(int exp) {
        if (exp > 0) {
            experience += exp;
            levelUp();
            return true;
        }
        return false;
    }

    public int getExperience() {
        return experience;
    }

    public int getLevel() {
        return level;
    }

    public String getName() {
        return this.name;
    }

    private int getLevelUpTreshold() {
        return level * 5;
    }

    public boolean levelUp() {
        if (experience >= getLevelUpTreshold()) {
            level++;
            MAX_HEALTH += 10;
            health = MAX_HEALTH; // reset to full health
            if (level % 2 == 0) // add armor for every even level
            armor += 1;
            strength += 1;
            return true;
        }
        return false;
    }

    public HashMap<Item, Integer> getInventory() {
        return inventory.getInventory();
    }

    @Override
    public void attack(Creature defender, int roll) {
        float expBonus = 1 + (experience / 100f);
        float damage = (float) (strength * roll * 0.3) * expBonus;

        defender.takeDamage(Math.round(damage), this);
    }

    @Override
    public String toString() {
        return "Player " + name + " ";
    }

    @Override
    public void onDeath(Creature attacker) {
        // placeholder; game ends
    }
}
