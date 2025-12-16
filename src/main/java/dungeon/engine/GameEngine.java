package dungeon.engine;

import java.awt.CardLayout;
import java.awt.Dimension;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class GameEngine {
    private static volatile GameEngine instance;
    private CardLayout cardLayout;
    private StartPanel startPanel;
    private GamePanel gamePanel;
    private JPanel cards;

    public void init() {
        JFrame frame = new JFrame("LEGENDS OF JAVA");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setPreferredSize(new Dimension(1200, 800));

        this.cardLayout = new CardLayout();
        this.cards = new JPanel(this.cardLayout);

        this.startPanel = new StartPanel(this);

        cards.add("start", this.startPanel);
        frame.add(cards);

        frame.pack();
        frame.setVisible(true);
        this.showStartScreen();
    }

    private void showStartScreen() {
        cardLayout.show(cards, "start");
    }

    public void start(String playerName) {
        this.gamePanel = new GamePanel(playerName);
        cards.add("game", this.gamePanel);
        cardLayout.show(cards, "game");
        gamePanel.requestFocusInWindow();
    }

    public static GameEngine getInstance() {
        if (instance == null) {
            instance = new GameEngine();
        }
        return instance;
    }
}
