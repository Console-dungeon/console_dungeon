package dungeon.engine;

import java.awt.Color;
import java.awt.Graphics;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class StartPanel extends JPanel {

    private JTextField nameField;
    private JButton startButton;
    private final GameEngine gameEngine;

    public StartPanel(GameEngine gameEngine) {
        int TEXT_FIELD_WIDTH = 15;
        int BASE_SPACING = 10;
        int LARGE_SPACING = 250;
        float TITLE_FONT_SIZE = 24.0f;

        this.gameEngine = gameEngine;

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel nameLabel = new JLabel("Podaj imię bohatera:");
        nameLabel.setForeground(Color.ORANGE);
        nameLabel.setFont(nameLabel.getFont().deriveFont(TITLE_FONT_SIZE));
        nameLabel.setAlignmentX(CENTER_ALIGNMENT);

        nameField = new JTextField(TEXT_FIELD_WIDTH);
        nameField.setMaximumSize(nameField.getPreferredSize());
        nameField.setAlignmentX(CENTER_ALIGNMENT);

        startButton = new JButton("Start");
        startButton.setAlignmentX(CENTER_ALIGNMENT);

        add(Box.createVerticalStrut(LARGE_SPACING));
        add(nameLabel);
        add(Box.createVerticalStrut(BASE_SPACING));
        add(nameField);
        add(Box.createVerticalStrut(BASE_SPACING));
        add(startButton);

        startButton.addActionListener(e -> submitName());
        nameField.addActionListener(e -> submitName());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());
    }

    private void submitName() {
        String playerName = nameField.getText();
        if (!playerName.trim().isEmpty()) {
            gameEngine.start(playerName);
        }
    }
}
