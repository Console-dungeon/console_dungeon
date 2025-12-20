package dungeon.engine;

import java.awt.*;
import javax.swing.*;

public class WindowManager extends JFrame {

    private final JFrame frame;
    private boolean fullScreen = false;

    public WindowManager(String title, int width, int height) {
        this.frame = new JFrame(title);
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.frame.setPreferredSize(new Dimension(width, height));
        this.frame.setLocationRelativeTo(null);
    }

    public void setContent(Container content) {
        frame.setContentPane(content);
        frame.pack();
    }

    public void show() {
        frame.setVisible(true);
    }

    public JFrame getFrame() {
        return frame;
    }

    public void setFullScreen(boolean enable) {
        if (this.fullScreen == enable) {
            return;
        }

        this.fullScreen = enable;

        frame.dispose();
        frame.setUndecorated(enable);

        if (enable) {
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        } else {
            frame.setExtendedState(JFrame.NORMAL);
        }

        frame.setVisible(true);
    }

    public boolean isFullScreen() {
        return fullScreen;
    }
}
