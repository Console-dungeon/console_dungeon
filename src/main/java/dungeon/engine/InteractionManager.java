package dungeon.engine;

import dungeon.creatures.Monster;
import dungeon.creatures.Player;
import dungeon.items.Chest;

public class InteractionManager {

    public void interact(Player player, Object target) {

        if (target instanceof Monster monster) {
            monster.onInteract(player);
        } else if (target instanceof Chest chest) {
            chest.onInteract(player);
        }
    }
}
