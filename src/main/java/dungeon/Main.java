package dungeon;

import dungeon.engine.GameEngine;

public class Main {
    public static void main(String[] args) {
        GameEngine engine = GameEngine.getInstance();
        engine.init();
    }
}
