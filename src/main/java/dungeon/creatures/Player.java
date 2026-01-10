package dungeon.creatures;

import dungeon.items.Inventory;
import javax.swing.*;

public class Player extends Creature {
    private int experience;
    private Inventory inventory;
    private final int START_INVENTORY_SLOTS = 5;

    public Player(String name) {
        this(5, 1, 2, name);
    }

    public Player(int strength, int level, int armor, String name) {
        super(strength, level, armor, name);

        this.experience = 0;
        this.inventory = new Inventory(START_INVENTORY_SLOTS, this);
    }

    public boolean setExperience(int exp) {
        if (exp > 0) {
            experience += exp;
            levelUp();
            return true;
        }
        return false;
    }

    public void setArmor(int armor) {
        this.armor = armor;
    }

    public void setStrength(int str) {
        this.strength = str;
    }

    public void setHealth(int hlth) {
        this.health = hlth;
    }

    public int getExperience() {
        return experience;
    }

    public int getLevel() {
        return level;
    }

    public int getLevelUpThreshold() {
        return level * 9;
    }

    public int getHealth() {
        return health;
    }

    public int getStrength() {
        return strength;
    }

    public int getArmor() {
        return armor;
    }

    public int getMAX_HEALTH() {
        return MAX_HEALTH;
    }

    public boolean levelUp() {
        if (experience >= getLevelUpThreshold()) {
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

    public Inventory getInventory() {
        return inventory;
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
        // placeholder
    }

    @Override
    public void onInteract(Player player) {}
}
