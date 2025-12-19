package dungeon.engine;

import dungeon.creatures.Monster;
import dungeon.creatures.Player;
import dungeon.items.Chest;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class GamePanel extends JPanel implements KeyListener {
    private int playerPosX = 9;
    private int playerPosY = 9;
    private Map<Point, Interactable> interactableMap = new HashMap<>();
    InteractionManager interactionManager = new InteractionManager();

    private static final int HERO_SIZE = 50;
    private static final int MARGIN_X = 10;
    private static final int MARGIN_Y = 25;
    private static final int GRID_CELL_SIZE = 20;

    private static Image playerIcon, chestIcon, monsterIcon;
    protected final Player player;

    public GamePanel(String playerName) {
        setFocusable(true);
        addKeyListener(this);
        this.player = new Player(playerName);
        try {
            playerIcon = ImageIO.read(getClass().getResource("/assets/warrior.png"));
            monsterIcon = ImageIO.read(getClass().getResource("/assets/green_monster.png"));
            chestIcon = ImageIO.read(getClass().getResource("/assets/chest.png"));
        } catch (Exception e) {
            System.err.println("Failed to load icon: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException(e);
        }
        interactableMap.put(new Point(15, 15), new Chest());
        interactableMap.put(new Point(30, 30), new Monster(2, 2, 2, 2, "Test"));
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int maxX = (getWidth() - MARGIN_X - HERO_SIZE) / GRID_CELL_SIZE;
        int maxY = (getHeight() - MARGIN_Y - HERO_SIZE) / GRID_CELL_SIZE;

        switch (e.getKeyCode()) {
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
        this.drawHealthBar(g);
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

    private void drawHealthBar(Graphics g) {
        int HEALTH_BAR_WIDTH = 120;
        int HEALTH_BAR_HEIGHT = 20;
        int HEALTH_OFFSET = 10;

        g.setColor(Color.GREEN);
        g.fillRect(HEALTH_OFFSET, HEALTH_OFFSET, HEALTH_BAR_WIDTH, HEALTH_BAR_HEIGHT);

        int HERO_NAME_OFFSET_Y = 25;
        int HERO_NAME_OFFSET_X = 15;

        g.setColor(Color.BLACK);
        g.setFont(new java.awt.Font("Monospaced", java.awt.Font.BOLD, 16));
        g.drawString("Health 100", HERO_NAME_OFFSET_X, HERO_NAME_OFFSET_Y);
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

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}
