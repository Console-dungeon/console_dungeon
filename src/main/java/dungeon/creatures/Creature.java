package dungeon.creatures;

import dungeon.engine.Interactable;

public abstract class Creature implements Interactable {
    private static final float DAMAGE_MULTIPLIER = 0.3f;
    protected final String name;
    protected int health, strength, armor, level, MAX_HEALTH;

    public Creature(int strength, int level, int armor, String name) {
        this.health = 100;
        this.MAX_HEALTH = 100;

        this.strength = Math.min(strength, 10);
        this.level = Math.min(level, 10);
        this.armor = Math.min(armor, 10);

        this.name = name;
    }

    public Creature(int health, int strength, int level, int armor, String name) {
        this.health = health;
        this.MAX_HEALTH = 100;

        this.strength = Math.min(strength, 10);
        this.level = Math.min(level, 10);
        this.armor = Math.min(armor, 10);

        this.name = name;
    }

    public void attack(Creature defender, int roll) {
        float damage = strength * roll * DAMAGE_MULTIPLIER;
        defender.takeDamage(Math.round(damage), this);
    }

    public void takeDamage(int damage, Creature attacker) {
        int damageTaken = Math.max(damage - armor, 0);
        if (health <= damageTaken) {
            health = 0;
            onDeath(attacker);
        } else health -= damageTaken;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public String getName() {
        return this.name;
    }

    @Override
    public abstract String toString();

    public abstract void onDeath(Creature attacker);
}
