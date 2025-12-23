package dungeon.engine;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import dungeon.items.Inventory;

public class DrawUI extends JPanel {

  private final Graphics g;
  private final JPanel panel;

  public DrawUI() {
    this.g = null;
    this.panel = null;
  }

  public DrawUI(Graphics g, JPanel panel) {
    this.g = g;
    this.panel = panel;
  }

  public LabelBuilder label(String text) {
    return new LabelBuilder(text);
  }

  public class LabelBuilder {
    private String text;
    private Color color = Color.WHITE;
    private float fontSize = 16.0f;
    private float alignment = LEFT_ALIGNMENT;
    private int top = 0, left = 0, bottom = 0, right = 0;

    public LabelBuilder(String text) {
      this.text = text;
    }

    public LabelBuilder color(Color color) {
      this.color = color;
      return this;
    }

    public LabelBuilder fontSize(float size) {
      this.fontSize = size;
      return this;
    }

    public LabelBuilder alignment(float alignment) {
      this.alignment = alignment;
      return this;
    }

    public LabelBuilder margin(int top, int left, int bottom, int right) {
      this.top = top;
      this.left = left;
      this.bottom = bottom;
      this.right = right;
      return this;
    }

    public JLabel build() {
      JLabel label = new JLabel(text);
      label.setForeground(color);
      label.setFont(label.getFont().deriveFont(fontSize));
      label.setAlignmentX(alignment);
      label.setBorder(BorderFactory.createEmptyBorder(top, left, bottom, right));
      return label;
    }
  }

  public TextFieldBuilder textField(int width) {
    return new TextFieldBuilder(width);
  }

  public class TextFieldBuilder {
    private int width;
    private float alignment = LEFT_ALIGNMENT;
    private int top = 0, left = 0, bottom = 0, right = 0;

    public TextFieldBuilder(int width) {
      this.width = width;
    }

    public TextFieldBuilder alignment(float alignment) {
      this.alignment = alignment;
      return this;
    }

    public TextFieldBuilder margin(int top, int left, int bottom, int right) {
      this.top = top;
      this.left = left;
      this.bottom = bottom;
      this.right = right;
      return this;
    }

    public TextFieldBuilder marginTop(int top) {
      this.top = top;
      return this;
    }

    public JTextField build() {
      JTextField field = new JTextField(width);
      field.setMaximumSize(field.getPreferredSize());
      field.setAlignmentX(alignment);
      field.setBorder(BorderFactory.createCompoundBorder(
          BorderFactory.createEmptyBorder(top, left, bottom, right),
          field.getBorder()));
      return field;
    }
  }

  public ButtonBuilder button(String text) {
    return new ButtonBuilder(text);
  }

  public class ButtonBuilder {
    private String text;
    private float alignment = LEFT_ALIGNMENT;
    private int top = 5, left = 20, bottom = 5, right = 20;

    public ButtonBuilder(String text) {
      this.text = text;
    }

    public ButtonBuilder alignment(float alignment) {
      this.alignment = alignment;
      return this;
    }

    public ButtonBuilder margin(int top, int left, int bottom, int right) {
      this.top = top;
      this.left = left;
      this.bottom = bottom;
      this.right = right;
      return this;
    }

    public JButton build() {
      JButton button = new JButton(text);
      button.setAlignmentX(alignment);
      button.setBorder(BorderFactory.createEmptyBorder(top, left, bottom, right));
      return button;
    }
  }

  public Component buildGap(int x, int y) {
    return Box.createRigidArea(new Dimension(x, y));
  }

  public HorizontalPaneBuilder horizontalPaneBuilder(int width, int height, int offsetX, int offsetY) {
    return new HorizontalPaneBuilder(width, height, offsetX, offsetY);
  }

  public class HorizontalPaneBuilder {
    private List<String> items;
    private final int height, width, offsetX, offsetY;
    private int spacing = 0, padding = 5;
    private Color boxColor = Color.GRAY, textColor = Color.BLACK, borderColor = Color.BLACK;

    public HorizontalPaneBuilder(int width, int height, int offsetX, int offsetY) {
      if (g == null || panel == null) {
        throw new IllegalStateException("Graphics context and JPanel are required for HorizontalPaneBuilder");
      }
      this.height = height;
      this.width = width;
      this.offsetX = offsetX;
      this.offsetY = offsetY;
      this.items = new ArrayList<String>();
    }

    public HorizontalPaneBuilder createBox(String item) {
      items.add(item);
      return this;
    }

    public HorizontalPaneBuilder HorizontalPaneBulder(Inventory inventory) {
      for (var entry : inventory.getMap().entrySet()) {
        String itemStr = entry.getKey() + " x" + entry.getValue();
        items.add(itemStr);
      }
      return this;
    }

    public HorizontalPaneBuilder createEmptyBox() {
      items.add(null);
      return this;
    }

    public HorizontalPaneBuilder setSpacing(int spacing) {
      this.spacing = spacing;
      return this;
    }

    public HorizontalPaneBuilder setPadding(int padding) {
      this.padding = padding;
      return this;
    }

    public HorizontalPaneBuilder setBoxColor(Color color) {
      this.boxColor = color;
      return this;
    }

    public HorizontalPaneBuilder setTextColor(Color color) {
      this.textColor = color;
      return this;
    }

    public HorizontalPaneBuilder setBorderColor(Color color) {
      this.borderColor = color;
      return this;
    }

    public void build() {

      g.setFont(new Font("Monospaced", java.awt.Font.BOLD, 14));
      FontMetrics fm = g.getFontMetrics();

      int currentOffsetX = offsetX;

      for (String item : items) {
        int textWidth = item == null ? 0 : fm.stringWidth(item);
        int boxWidth = item == null ? width : textWidth + padding * 2;

        g.setColor(boxColor);
        g.fillRect(currentOffsetX, offsetY, boxWidth, height);

        g.setColor(borderColor);
        g.drawRect(currentOffsetX, offsetY, boxWidth, height);

        if (item != null) {
          g.setColor(textColor);
          g.drawString(item, currentOffsetX + padding, offsetY + height - 5);
        }

        currentOffsetX += boxWidth + spacing;
      }
    }

  }
}
