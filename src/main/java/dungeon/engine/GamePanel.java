package dungeon.engine;

import dungeon.creatures.Player;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class GamePanel extends JPanel implements KeyListener {
    private int playerPosX = 9;
    private int playerPosY = 9;

    private static final int HERO_SIZE = 50;
    private static final int MARGIN_X = 10;
    private static final int MARGIN_Y = 25;
    private static final int GRID_CELL_SIZE = 20;

    private static Image playerIcon = null;
    protected final Player player;

    public GamePanel(String playerName) {
        setFocusable(true);
        addKeyListener(this);
        this.player = new Player(playerName);
        try {
            playerIcon = ImageIO.read(getClass().getResource("/assets/warrior.png"));
        } catch (Exception e) {
            System.err.println("Failed to load player icon: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException(e);
        }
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
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.DARK_GRAY);
        g.fillRect(0, 0, getWidth(), getHeight());

        this.drawChest(g);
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

    private void drawChest(Graphics g) {
        try {
            Image chest = ImageIO.read(getClass().getResource("/assets/chest.png"));

            // Todo: Adjust chest position randomly within the panel
            g.drawImage(chest, 300, 300, 50, 50, this);
        } catch (Exception e) {
            System.err.println("Failed to load or draw chest image: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}
