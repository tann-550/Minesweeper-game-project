package gui;

import java.awt.Color;

public final class Theme {
    //outline color
    public static final Color BACKGROUND_TOP = new Color(20, 5, 45);
    public static final Color BACKGROUND_BOTTOM = new Color(10, 30, 60);
    public static final Color AREA_TOP = new Color(40, 10, 80, 200);
    public static final Color AREA_BOTTOM = new Color(10, 60, 80, 200);
    public static final Color BORDER_GLOW = new Color(197, 240, 238);
    public static final Color GRID_LINE = new Color(255, 255, 255, 35);

    //mine wth flag with man chieu
    public static final Color TILE_HIDDEN = new Color(52, 73, 94);
    public static final Color TILE_HIDDEN_HIGHLIGHT = new Color(92, 122, 144);
    public static final Color TILE_REVEALED = new Color(23, 40, 51, 220);
    public static final Color MINE_BACKGROUND = new Color(198, 47, 39);
    public static final Color MINE_SHIELDED = new Color(230, 126, 34);
    public static final Color FLAG_COLOR = new Color(255, 107, 94);

    // text and stuff
    public static final Color TEXT = Color.WHITE;
    public static final Color ACCENT = new Color(79, 195, 247);
    public static final Color WON = new Color(111, 208, 140);
    public static final Color LOST = new Color(255, 123, 114);
    public static final Color DISABLED_BG = new Color(34, 52, 65, 190);
    public static final Color DISABLED_TEXT = new Color(130, 148, 158);
    public static final Color OVERLAY_DARK = new Color(0, 0, 0, 155);

    private static final Color[] NUMBER_COLORS = {
        new Color(90, 180, 255), 
        new Color(111, 208, 140), 
        new Color(255, 123, 114),
        new Color(195, 155, 255),
        new Color(255, 180, 90), 
        new Color(77, 216, 208),
        new Color(242, 245, 247),
        new Color(169, 184, 196)
    };

    private Theme() {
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
}