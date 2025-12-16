package dungeon.interactions;

import dungeon.creatures.Monster;
import dungeon.creatures.Player;

import static dungeon.utils.Dice.roll;

public class MonsterInteraction extends Interaction{

    protected final Monster monster;

    public MonsterInteraction(Player player, Monster monster) {
        super(player);
        this.monster = monster;
    }

    @Override
    public void execute() {
        while(player.isAlive() && monster.isAlive()){
            player.attack(monster, roll());
            monster.attack(player, roll());
        }
    }
}
