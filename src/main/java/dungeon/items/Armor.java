package dungeon.items;

import dungeon.creatures.Player;

public class Armor extends Item{

    private final int ARMOR;

    public Armor(String name, int armor) {
        super(name);
        this.ARMOR = armor;
    }

    @Override
    public boolean use(Player player) {
        //na razie każdy armor jako "consumable" -> podnosi po porstu armor, bez ściągania poprzedniej zbroi
         int arm = player.getArmor();
         arm += ARMOR;
         player.setArmor(arm);
         return true;
    }
}
