package dungeon.items;

import dungeon.creatures.Player;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.function.Supplier;

public class ItemFactory {
    private final Random random = new Random();
    private final Player player;

    public ItemFactory(Player player) {
        this.player = player;
    }

    private final List<Supplier<Item>> generator =
            List.of(() -> new Armor(1), () -> new Potion(randomStat() * 15), () -> new Sword(1));

    private int randomStat() {
        return player.getLevel() + (random.nextInt(3));
    }

    public Chest chestGenerator() {
        HashMap<Item, Integer> loot = new HashMap<>();
        int itemsDraw = random.nextInt(3) + 1;
        int index = random.nextInt(generator.size());
        // int count = random.nextInt(player.getLevel() +1);
        int count = 1;
        for (int i = 0; i < itemsDraw; i++) {
            Item item = generator.get(random.nextInt(generator.size())).get();
            int exists = loot.getOrDefault(item, 0);
            loot.put(item, exists + count);
        }
        return new Chest(loot);
    }
}
