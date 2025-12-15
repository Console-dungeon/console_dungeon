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

    private static final int heroSize = 50;
    private static final int marginX = 10;
    private static final int marginY = 25;

    private static Image playerIcon = null;
    protected final Player player;

    public GamePanel(String playerName) {
        setFocusable(true);
        addKeyListener(this);
        this.player = new Player(playerName);
        try {
            playerIcon = ImageIO.read(getClass().getResource("/assets/warrior.png"));
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int maxX = (getWidth() - marginX - heroSize) / 20;
        int maxY = (getHeight() - marginY - heroSize) / 20;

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

        int x = marginX + playerPosX * 20;
        int y = marginY + playerPosY * 20;

        g.drawImage(playerIcon, x, y, heroSize, heroSize, this);
        g.setColor(Color.WHITE);
        g.setFont(new java.awt.Font("Monospaced", java.awt.Font.BOLD, 14));
        g.drawString(player.getName(), x + 5, y + heroSize + 10);
    }

    private void drawHealthBar(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(10, 10, 120, 20);

        g.setColor(Color.BLACK);
        g.setFont(new java.awt.Font("Monospaced", java.awt.Font.BOLD, 16));
        g.drawString("Health 100", 15, 25);
    }

    private void drawChest(Graphics g) {
        try {
            Image chest = ImageIO.read(getClass().getResource("/assets/chest.png"));
            g.drawImage(chest, 300, 300, 50, 50, this);
        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    public void keyReleased(KeyEvent e) {}

    public void keyTyped(KeyEvent e) {}
}
