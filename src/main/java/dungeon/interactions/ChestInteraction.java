package dungeon.interactions;

import dungeon.creatures.Player;
import dungeon.items.Chest;

public class ChestInteraction extends Interaction{
    protected final Chest chest;

    public ChestInteraction(Player player, Chest chest) {
        super(player);
        this.chest = chest;
    }

    @Override
    public void execute() {

    }
}
