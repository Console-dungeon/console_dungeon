package src.creatures;

import java.util.Random;

public class MonsterFactory {
    private final Random random = new Random();

    private int randomLevel(Player player){
        int monsterLevel = player.getLevel() + (random.nextInt(3)-1);
        if(monsterLevel < 1)
            return 1;
        else
            return monsterLevel;
    }

    private String randomName(){
        String[] names = {"Hydra",
        "Dragon",
        "Vampire",
        "Cat",
        "Lion",
        };
        return names[random.nextInt(names.length)];
    }

    private String randomBossName(){
        String[] names = {"Janitor",
                "Captain Obvious",
                "King of Unpaid Interns"
        };
        return names[random.nextInt(names.length)];
    }

//można ewentualnie zmienić na wskazanie po prostu poziomu
    //gracza do generacji potwora, zależy co łatwiej będzie do implementacji
    public Monster generateMonster(Player player){
        int level = randomLevel(player);

        int strength = 2 + level;
        int armor = 1 +  level/2;
        int health = 80 + level*5;

        return new Monster(
                health,
                strength,
                level,
                armor,
                randomName()
        );
    }

    public Monster generateBoss(Player player){
        int level = randomLevel(player);

        int strength = 5 + level;
        int armor = 10 +  level/2;
        int health = 150 + level*5;

        return new Monster(
                health,
                strength,
                level,
                armor,
                randomName()
        );
    }

}
