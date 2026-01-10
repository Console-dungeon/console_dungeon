package dungeon.engine;

import dungeon.creatures.Monster;
import dungeon.creatures.MonsterFactory;
import dungeon.creatures.Player;
import dungeon.items.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.*;

public class GamePanel extends JPanel implements KeyListener {
    private int playerPosX = 9;
    private int playerPosY = 9;
    private Map<Point, Interactable> interactableMap = new HashMap<>();
    private InteractionManager interactionManager = new InteractionManager();
    private Map<Integer, Item> inventorySlots = new HashMap<>();
    private Inventory inv;
    private HashMap<Item, Integer> invMap;

    // gameplay generator
    private final MonsterFactory monsterFactory = new MonsterFactory();
    private final ItemFactory itemFactory;

    private static final int HERO_SIZE = 50;
    private static final int MARGIN_X = 10;
    private static final int MARGIN_Y = 25;
    private static final int GRID_CELL_SIZE = 20;

    private static Image playerIcon, chestIcon, monsterIcon, swordIcon, armorIcon, potionIcon;
    protected final Player player;

    private final Timer spawnTimer;

    public GamePanel(String playerName) {
        setFocusable(true);
        addKeyListener(this);
        this.player = new Player(playerName);
        inv = player.getInventory();
        invMap = inv.getMap();
        itemFactory = new ItemFactory(player);

        spawnTimer =
                new Timer(
                        5000,
                        e -> {
                            updateSpawnDelay();
                            spawnRandomObject();
                        });
        spawnTimer.start();

        /*
                // test inventory
                player.getInventory().putInventory(new Potion(10), 5);
                player.getInventory().putInventory(new Sword(20), 1);
                player.getInventory().putInventory(new Armor(20), 1);

                // test monster and chest
                interactableMap.put(new Point(15, 15), new Chest());
                interactableMap.put(new Point(20, 20), new Monster(20, 5, 2, 5, "Test"));
        */
        // test inventory + monster + chest
        try {
            playerIcon = ImageIO.read(getClass().getResource("/assets/warrior.png"));
            monsterIcon = ImageIO.read(getClass().getResource("/assets/green_monster.png"));
            chestIcon = ImageIO.read(getClass().getResource("/assets/chest.png"));
            swordIcon = ImageIO.read(getClass().getResource("/assets/sword.png"));
            armorIcon = ImageIO.read(getClass().getResource("/assets/armor.png"));
            potionIcon = ImageIO.read(getClass().getResource("/assets/potion.png"));
        } catch (Exception e) {
            System.err.println("Failed to load icon: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void updateSpawnDelay() {
        int maxDelay = 5000;
        int minDelay = 1000;

        double progress = player.getLevel() / 10.0;
        if (progress > 1.0) progress = 1.0;

        int delay = (int) (maxDelay - (maxDelay - minDelay) * progress);
        spawnTimer.setDelay(delay);
    }

    private void onPlayerDeath() {
        JOptionPane.showMessageDialog(
                this,
                "You have died!\nYour journey ends here.",
                "Game Over",
                JOptionPane.WARNING_MESSAGE);

        repaint();
    }

    private void spawnRandomObject() {
        int maxX = (getWidth() - MARGIN_X - HERO_SIZE) / GRID_CELL_SIZE;
        int maxY = (getHeight() - MARGIN_Y - HERO_SIZE) / GRID_CELL_SIZE;

        Random r = new Random();
        int x, y;

        do {
            x = r.nextInt(maxX);
            y = r.nextInt(maxY);
        } while ((x == playerPosX && y == playerPosY)
                || interactableMap.containsKey(new Point(x, y)));

        Point p = new Point(x, y);

        // 50/50 chest/monster
        if (r.nextBoolean()) {
            Chest chest = itemFactory.chestGenerator();

            interactableMap.put(p, chest);
        } else {
            if (r.nextBoolean()) {
                Monster m = monsterFactory.generateBoss(player);
                interactableMap.put(p, m);
            }
            Monster m = monsterFactory.generateMonster(player);
            interactableMap.put(p, m);
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int maxX = (getWidth() - MARGIN_X - HERO_SIZE) / GRID_CELL_SIZE;
        int maxY = (getHeight() - MARGIN_Y - HERO_SIZE) / GRID_CELL_SIZE;

        switch (e.getKeyCode()) {
            // RUCH
            case KeyEvent.VK_LEFT:
                playerPosX = Math.max(0, playerPosX - 1);
                break;
            case KeyEvent.VK_RIGHT:
                playerPosX = Math.min(maxX, playerPosX + 1);
                break;
            case KeyEvent.VK_UP:
                playerPosY = Math.max(0, playerPosY - 1);
                break;
            case KeyEvent.VK_DOWN:
                playerPosY = Math.min(maxY, playerPosY + 1);
                break;
            // Inventory - sloty 1-5
            case KeyEvent.VK_1:
                useInventorySlot(0);
                break;
            case KeyEvent.VK_2:
                useInventorySlot(1);
                break;
            case KeyEvent.VK_3:
                useInventorySlot(2);
                break;
            case KeyEvent.VK_4:
                useInventorySlot(3);
                break;
            case KeyEvent.VK_5:
                useInventorySlot(4);
                break;
        }
        Rectangle playerRect =
                new Rectangle(
                        MARGIN_X + playerPosX * GRID_CELL_SIZE,
                        MARGIN_Y + playerPosY * GRID_CELL_SIZE,
                        HERO_SIZE,
                        HERO_SIZE);

        Interactable hit = null;
        Point hitPoint = null;

        for (var entry : interactableMap.entrySet()) {
            Point p = entry.getKey();
            Interactable obj = entry.getValue();

            Rectangle objRect =
                    new Rectangle(
                            MARGIN_X + p.x * GRID_CELL_SIZE,
                            MARGIN_Y + p.y * GRID_CELL_SIZE,
                            50,
                            50);

            if (playerRect.intersects(objRect)) {
                hit = obj;
                hitPoint = p;
                break;
            }
        }

        if (hit != null) {
            interactionManager.interact(player, hit);
            if (hit instanceof Chest) interactableMap.remove(hitPoint);
            if (hit instanceof Monster monster && !monster.isAlive())
                interactableMap.remove(hitPoint);
        }

        if (!player.isAlive()) {
            onPlayerDeath();
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.DARK_GRAY);
        g.fillRect(0, 0, getWidth(), getHeight());

        for (var entry : interactableMap.entrySet()) {
            Point p = entry.getKey();
            Interactable obj = entry.getValue();
            if (obj instanceof Chest) this.drawChest(g, p);
            if (obj instanceof Monster) this.drawMonster(g, p);
        }

        this.drawHero(g);
        this.drawStatsBar(g);
        this.drawInventory(g);
    }

    private void drawHero(Graphics g) {

        int x = MARGIN_X + playerPosX * GRID_CELL_SIZE;
        int y = MARGIN_Y + playerPosY * GRID_CELL_SIZE;

        int NAME_OFFSET_X = 5;
        int NAME_OFFSET_Y = 10;

        g.drawImage(playerIcon, x, y, HERO_SIZE, HERO_SIZE, this);
        g.setColor(Color.WHITE);
        g.setFont(new java.awt.Font("Monospaced", java.awt.Font.BOLD, 14));
        g.drawString(player.getName(), x + NAME_OFFSET_X, y + HERO_SIZE + NAME_OFFSET_Y);
    }

    private void drawStatsBar(Graphics g) {
        int BAR_HEIGHT = 20;
        int OFFSET = 10;

        int BAR_OFFSET_X = 15;
        int BAR_OFFSET_Y = 25;

        g.setFont(new Font("Monospaced", Font.BOLD, 16));
        FontMetrics fm = g.getFontMetrics();

        String[] stats = {
            "Health: " + player.getHealth(),
            "EXP: " + player.getExperience() + "/" + player.getLevelUpThreshold(),
            "Level: " + player.getLevel(),
            "Strength: " + player.getStrength(),
            "Armor: " + player.getArmor()
        };

        // policz szerokość całego paska
        int totalWidth = 0;
        for (String s : stats) {
            totalWidth += fm.stringWidth(s) + OFFSET;
        }

        // tło
        Graphics2D g2 = (Graphics2D) g;
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.7f));
        g2.setPaint(
                new GradientPaint(
                        BAR_OFFSET_X,
                        BAR_OFFSET_Y - BAR_HEIGHT + 5,
                        new Color(0, 120, 0),
                        BAR_OFFSET_X,
                        BAR_OFFSET_Y + 5,
                        new Color(0, 180, 0)));
        g2.fillRect(BAR_OFFSET_X, BAR_OFFSET_Y - BAR_HEIGHT + 5, totalWidth, BAR_HEIGHT);

        // ramka
        g.setColor(Color.BLACK);
        g.drawRect(BAR_OFFSET_X, BAR_OFFSET_Y - BAR_HEIGHT + 5, totalWidth, BAR_HEIGHT);

        // tekst + pionowe kreski
        int x = BAR_OFFSET_X + 5;
        for (String s : stats) {
            g.drawString(s, x, BAR_OFFSET_Y);
            x += fm.stringWidth(s) + OFFSET;

            // pionowa kreska separatora
            g.drawLine(
                    x - OFFSET / 2,
                    BAR_OFFSET_Y - BAR_HEIGHT + 5,
                    x - OFFSET / 2,
                    BAR_OFFSET_Y + 5);
        }
    }

    private void drawInventory(Graphics g) {

        int slots = inv.getSlots();

        int SLOT_WIDTH = 45;
        int SLOT_HEIGHT = 45;
        int OFFSET = 10;

        int totalWidth = slots * SLOT_WIDTH + (slots + 1) * OFFSET;

        int panelX = (getWidth() - totalWidth) / 2;
        int panelY = getHeight() - SLOT_HEIGHT - OFFSET * 3;

        Graphics2D g2 = (Graphics2D) g;

        // tło
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.75f));
        g2.setColor(new Color(30, 30, 30)); // ciemna szarość
        g2.fillRoundRect(panelX, panelY, totalWidth, SLOT_HEIGHT + OFFSET * 2, 12, 12);

        // ramka
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
        g2.setColor(new Color(80, 80, 80)); // jaśniejsza ramka
        g2.drawRoundRect(panelX, panelY, totalWidth, SLOT_HEIGHT + OFFSET * 2, 12, 12);

        // sloty
        int x = panelX + OFFSET;
        int y = panelY + OFFSET;

        for (int i = 0; i < slots; i++) {

            g2.setColor(new Color(60, 60, 60));
            g2.fillRect(x, y, SLOT_WIDTH, SLOT_HEIGHT);

            g2.setColor(new Color(120, 120, 120));
            g2.drawRect(x, y, SLOT_WIDTH, SLOT_HEIGHT);

            x += SLOT_WIDTH + OFFSET;
        }
        // wypełnienie slotów itemami
        inventorySlots.clear();
        x = panelX + OFFSET;
        y = panelY + OFFSET;

        int index = 0;
        for (Map.Entry<Item, Integer> entry : invMap.entrySet()) {

            Item i = entry.getKey();
            int count = entry.getValue();
            Image icon = null;
            inventorySlots.put(index, i);

            if (i instanceof Armor) icon = armorIcon;
            if (i instanceof Potion) icon = potionIcon;
            if (i instanceof Sword) icon = swordIcon;

            if (icon != null) g.drawImage(icon, x, y, 45, 45, this);
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 14));
            g.drawString(String.valueOf(count), x + 30, y + 40);

            index++;
            x += SLOT_WIDTH + OFFSET;
        }
    }

    private void drawChest(Graphics g, Point p) {
        // Todo: Adjust chest position randomly within the panel
        int x = MARGIN_X + p.x * GRID_CELL_SIZE;
        int y = MARGIN_Y + p.y * GRID_CELL_SIZE;
        g.drawImage(chestIcon, x, y, 50, 50, this);
    }

    private void drawMonster(Graphics g, Point p) {
        int x = MARGIN_X + p.x * GRID_CELL_SIZE;
        int y = MARGIN_Y + p.y * GRID_CELL_SIZE;
        g.drawImage(monsterIcon, x, y, 50, 50, this);
    }

    private void useInventorySlot(int slotNumber) {
        Item item = inventorySlots.get(slotNumber);
        inv.useInventory(item);
        repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}
