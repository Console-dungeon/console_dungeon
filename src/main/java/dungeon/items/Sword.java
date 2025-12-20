package dungeon.items;

import dungeon.creatures.Player;

public class Sword extends Item{

    private final int STRENGTH;

    public Sword(String name, int str) {
        super(name);
        this.STRENGTH = str;
    }

    @Override
    public boolean use(Player player) {
        //na razie każdy sword jako "consumable" -> podnosi po porstu stregth, bez ściągania poprzedniej broni
        int str = player.getStrength();
        str += STRENGTH;
        player.setStrength(str);
        return true;
    }
}
