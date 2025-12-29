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
            List.of(
                    () -> new Armor(randomStat()),
                    () -> new Potion(randomStat()),
                    () -> new Sword(randomStat()));

    private int randomStat() {
        return player.getLevel() + (random.nextInt(3) - 1);
    }

    public HashMap<Item, Integer> chestGenerator() {
        HashMap<Item, Integer> chest = new HashMap<>();
        int itemsDraw = random.nextInt(player.getLevel());
        int index = random.nextInt(generator.size());
        int count = random.nextInt(random.nextInt(player.getLevel()));
        for (int i = 0; i < itemsDraw; i++) {
            Item item = generator.get(random.nextInt(generator.size())).get();
            int exists = chest.getOrDefault(item, 0);
            chest.put(item, exists + count);
        }
        return chest;
    }
}
