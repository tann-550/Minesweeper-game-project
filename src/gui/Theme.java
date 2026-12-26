package gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.ButtonModel;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.border.BevelBorder;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicButtonUI;
import model.Cell;

/** Colors, fonts and button for GUI. */
public final class Theme {
    // Colors
    public static final Color BACKGROUND = new Color(0x0F1C26);
    public static final Color GRID_LINE = new Color(0x081017);
    public static final Color TILE_HIDDEN = new Color(0x34495A);
    public static final Color TILE_REVEALED = new Color(0x172833);
    public static final Color MINE_BACKGROUND = new Color(0xC62F27);
    public static final Color TEXT = new Color(0xE6EEF3);
    public static final Color ACCENT = new Color(0x4FC3F7);
    public static final Color FLAG_COLOR = new Color(0xFF6B5E);
    public static final Color WON = new Color(0x6FD08C);
    public static final Color LOST = new Color(0xFF7B72);
    public static final Color DISABLED_BACKGROUND = new Color(0x223441);
    public static final Color DISABLED_TEXT = new Color(0x71858F);

    // Index 0 is for 1 nearby mine, index 7 is for 8 nearby mines
    private static final Color[] NUMBER_COLORS = {
        new Color(0x5AB4FF), new Color(0x6FD08C), new Color(0xFF7B72), new Color(0xC39BFF),
        new Color(0xFFB45A), new Color(0x4DD8D0), new Color(0xF2F5F7), new Color(0xA9B8C4)
    };

    // fonts
    public static final Font STATUS_FONT = new Font(Font.SANS_SERIF, Font.BOLD, 16);
    public static final Font BUTTON_FONT = new Font(Font.SANS_SERIF, Font.BOLD, 13);
    public static final Font TILE_FONT = new Font(Font.SANS_SERIF, Font.BOLD, 18);

    // sizes
    public static final int TILE_SIZE = 36;
    public static final int TILE_GAP = 2;

    // tile symbols, with plain text 
    public static final String FLAG = TILE_FONT.canDisplay('\u2691') ? "\u2691" : "F";
    public static final String MINE = TILE_FONT.canDisplay('\u2739') ? "\u2739" : "*";

    private static final Border HIDDEN_BORDER = BorderFactory.createBevelBorder(
        BevelBorder.RAISED, new Color(0x5C7A90), new Color(0x1C2A35));
    private static final Border REVEALED_BORDER = BorderFactory.createEmptyBorder(2, 2, 2, 2);

    private Theme() {
    }

    /** one-time setup for a board tile. */
    public static void styleTile(JButton tile) {
        tile.setUI(new FlatButtonUI(false));
        tile.setFont(TILE_FONT);
        tile.setPreferredSize(new Dimension(TILE_SIZE, TILE_SIZE));
        tile.setMargin(new Insets(0, 0, 0, 0));
        tile.setFocusPainted(false);
        tile.setRolloverEnabled(true);
    }

    /** updates the look of a tile. Call this after every change to the cell. */
    public static void paintTile(JButton tile, Cell cell) {
        if (!cell.isRevealed) {
            tile.setBackground(TILE_HIDDEN);
            tile.setForeground(FLAG_COLOR);
            tile.setBorder(HIDDEN_BORDER);
            return;
        }

        tile.setBorder(REVEALED_BORDER);
        if (cell.isMine) {
            tile.setBackground(MINE_BACKGROUND);
            tile.setForeground(Color.WHITE);
        } else {
            tile.setBackground(TILE_REVEALED);
            tile.setForeground(numberColor(cell.nearMines));
        }
    }

    /** Style for normal buttons such as "New game". They turn gray when disabled. */
    public static void styleButton(JButton button) {
        button.setUI(new FlatButtonUI(true));
        button.setFont(BUTTON_FONT);
        button.setBackground(ACCENT);
        button.setForeground(BACKGROUND);
        button.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        button.setFocusPainted(false);
        button.setRolloverEnabled(true);
    }

    public static Color numberColor(int nearMines) {
        if (nearMines < 1 || nearMines > NUMBER_COLORS.length) {
            return TEXT;
        }
        return NUMBER_COLORS[nearMines - 1];
    }

    public static Color statusColor(String status) {
        if ("WON".equals(status)) {
            return WON;
        }
        if ("LOST".equals(status)) {
            return LOST;
        }
        return TEXT;
    }

    /**
     * Flat button painting that looks the same on every OS. Board tiles keep their
     * colors when disabled (Swing would normally gray the text), so revealed
     * numbers stay readable. Normal buttons are dimmed instead.
     */
    private static class FlatButtonUI extends BasicButtonUI {
        private final boolean dimWhenDisabled;

        FlatButtonUI(boolean dimWhenDisabled) {
            this.dimWhenDisabled = dimWhenDisabled;
        }

        private boolean isDimmed(AbstractButton button) {
            return dimWhenDisabled && !button.isEnabled();
        }

        @Override
        public void update(Graphics g, JComponent component) {
            AbstractButton button = (AbstractButton) component;
            ButtonModel model = button.getModel();
            Color color = isDimmed(button) ? DISABLED_BACKGROUND : button.getBackground();

            if (model.isEnabled() && model.isArmed() && model.isPressed()) {
                color = color.darker();
            } else if (model.isEnabled() && model.isRollover()) {
                color = color.brighter();
            }

            g.setColor(color);
            g.fillRect(0, 0, button.getWidth(), button.getHeight());
            paint(g, component);
        }

        @Override
        protected void paintText(Graphics g, AbstractButton button, Rectangle textRect, String text) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setColor(isDimmed(button) ? DISABLED_TEXT : button.getForeground());
            g2.drawString(text, textRect.x, textRect.y + g2.getFontMetrics().getAscent());
            g2.dispose();
        }
    }
}
