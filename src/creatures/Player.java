package src.creatures;

import src.utils.Inventory;

import java.util.HashMap;

public class Player extends Creature{
    private int experience;
    private Inventory inventory;


    public Player(int strength, int level, int armor, String name) {
        super(strength, level, armor, name);
        experience = 0;
        inventory = new Inventory(10);
    }


    @Override
    public String toString() {
        return "Player "+name+" ";
    }
}
