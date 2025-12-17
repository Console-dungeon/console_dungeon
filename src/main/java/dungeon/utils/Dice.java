package dungeon.utils;

import java.util.Random;

public class Dice {
    private static final int sides = 20;
    private static final Random rand = new Random();

    public static int roll() {
        return rand.nextInt(sides) + 1;
    }
}
