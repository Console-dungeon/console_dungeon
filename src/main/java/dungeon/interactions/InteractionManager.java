package dungeon.interactions;

import dungeon.creatures.Monster;
import dungeon.creatures.Player;
import dungeon.items.Chest;

public class InteractionManager {

    public void interact(Player player, Object target) {

        if (target instanceof Monster monster) {
            new MonsterInteraction(player, monster).execute();
        }

        else if (target instanceof Chest chest) {
            new ChestInteraction(player, chest).execute();
        }
    }
}
