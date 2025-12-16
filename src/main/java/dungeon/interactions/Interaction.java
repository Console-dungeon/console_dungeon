package dungeon.interactions;

import dungeon.creatures.Player;

public abstract class Interaction {
    protected Player player;

    public Interaction(Player player){
        this.player = player;
    }

    public abstract void execute();
}
