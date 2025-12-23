package dungeon.engine;

import java.awt.CardLayout;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class GameEngine {
    private static volatile GameEngine instance;
    private CardLayout cardLayout;
    private StartPanel startPanel;
    private GamePanel gamePanel;
    private JPanel cards;

    public void init() {
        WindowManager windowManager = new WindowManager("LEGENDS OF JAVA", 800, 600);
        JFrame frame = windowManager.getFrame();

        this.cardLayout = new CardLayout();
        this.cards = new JPanel(this.cardLayout);

        this.startPanel = new StartPanel(this);

        cards.add("start", new GamePanel("test"));
        frame.add(cards);

        windowManager.show();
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
