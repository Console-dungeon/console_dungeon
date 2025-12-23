package dungeon.engine;

import java.awt.Color;
import java.awt.Graphics;

import javax.swing.BoxLayout;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class StartPanel extends JPanel {

    private JTextField nameInput;
    private final GameEngine gameEngine;

    public StartPanel(GameEngine gameEngine) {

        this.gameEngine = gameEngine;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        DrawUI drawer = new DrawUI();

        var label = drawer.label("Podaj imię bohatera:")
                .color(Color.ORANGE)
                .fontSize(24.0f)
                .alignment(CENTER_ALIGNMENT)
                .margin(250, 0, 20, 0)
                .build();

        nameInput = drawer.textField(15)
                .alignment(CENTER_ALIGNMENT)
                .build();

        var startButton = drawer.button("Start")
                .alignment(CENTER_ALIGNMENT)
                .build();

        var gap = drawer.buildGap(0, 20);

        add(label);
        add(nameInput);
        add(gap);
        add(startButton);

        startButton.addActionListener(e -> submitName());
        nameInput.addActionListener(e -> submitName());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());
    }

    private void submitName() {
        String playerName = nameInput.getText();
        if (!playerName.trim().isEmpty()) {
            gameEngine.start(playerName);
        }
    }
}
