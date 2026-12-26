package gui;

import gameplay.Action;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import model.Board;
import model.Cell;

public class GameUI {
    public static final int BOARD_BOX_X = 35;
    public static final int BOARD_BOX_Y = 100;
    public static final int BOARD_BOX_W = 740;
    public static final int BOARD_BOX_H = 560;

    // 3 info boxes on the right
    private static final int SIDE_X = 805;
    private static final int SIDE_W = 240;
    private static final int INFO_BOX_Y = 100;
    private static final int INFO_BOX_H = 185;
    private static final int STACK_BOX_Y = 305;
    private static final int STACK_BOX_H = 145;
    private static final int GUIDE_BOX_Y = 470;
    private static final int GUIDE_BOX_H = 190;

    //clickable
    public static final Rectangle UNDO_RECT = new Rectangle(SIDE_X + 18, STACK_BOX_Y + 46, SIDE_W - 36, 36);
    public static final Rectangle REDO_RECT = new Rectangle(SIDE_X + 18, STACK_BOX_Y + 94, SIDE_W - 36, 36);
    public static final Rectangle NEW_GAME_RECT = new Rectangle(SIDE_X + 18, GUIDE_BOX_Y + 96, SIDE_W - 36, 36);
    public static final Rectangle MENU_RECT = new Rectangle(SIDE_X + 18, GUIDE_BOX_Y + 142, SIDE_W - 36, 36);

    //menu button
    private static final int MENU_BTN_W = 460;
    private static final int MENU_BTN_H = 54;
    private static final int MENU_BTN_X = (GamePanel.WIDTH - MENU_BTN_W) / 2;
    private static final int MENU_START_Y = 285;
    private static final int MENU_STEP_Y = 74;

    public static void draw(Graphics2D g2, GamePanel panel) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        //background 
        GradientPaint bg = new GradientPaint(
            0, 0, Theme.BACKGROUND_TOP, 0, GamePanel.HEIGHT, Theme.BACKGROUND_BOTTOM
        );
        g2.setPaint(bg);
        g2.fillRect(0, 0, GamePanel.WIDTH, GamePanel.HEIGHT);

        if (panel.getCurrentState() == GamePanel.GameState.MENU) {
            drawMenu(g2, panel);
            return;
        }

        Action game = panel.getGame();
        drawBoardArea(g2, game);
        drawSidePanels(g2, panel, game);

        if (!"PLAYING".equals(game.status)) {
            drawEndOverlay(g2, panel, game);
        }
    }

    public static int getCellSize(Board board) {
        int fitW = BOARD_BOX_W / board.cols;
        int fitH = BOARD_BOX_H / board.rows;
        return Math.min(Math.min(fitW, fitH), 46);
    }

    public static int getBoardX(Board board) {
        int size = getCellSize(board);
        return BOARD_BOX_X + (BOARD_BOX_W - board.cols * size) / 2;
    }

    public static int getBoardY(Board board) {
        int size = getCellSize(board);
        return BOARD_BOX_Y + (BOARD_BOX_H - board.rows * size) / 2;
    }

    private static Rectangle getMenuButtonRect(int index) {
        return new Rectangle(MENU_BTN_X, MENU_START_Y + index * MENU_STEP_Y, MENU_BTN_W, MENU_BTN_H);
    }

    public static int getMenuOptionAt(int mouseX, int mouseY) {
        for (int i = 0; i < 4; i++) {
            if (getMenuButtonRect(i).contains(mouseX, mouseY)) {
                return i;
            }
        }
        return -1;
    }

    //menu
    private static void drawMenu(Graphics2D g2, GamePanel panel) {
        g2.setColor(Theme.TEXT);
        g2.setFont(new Font("Arial", Font.BOLD, 58));
        drawCenteredString(g2, "MINESWEEPER", 170);

        String[] labels = {
            "START GAME",
            "DIFFICULTY:  " + panel.getDifficultyName(),
            "MODE:  " + panel.getModeName(),
            "QUIT"
        };

        for (int i = 0; i < labels.length; i++) {
            Rectangle rect = getMenuButtonRect(i);
            boolean isStart = (i == 0);

            g2.setColor(isStart ? Theme.ACCENT : Theme.AREA_TOP);
            g2.fillRoundRect(rect.x, rect.y, rect.width, rect.height, 14, 14);

            g2.setColor(Theme.BORDER_GLOW);
            g2.setStroke(new BasicStroke(2.5f));
            g2.drawRoundRect(rect.x, rect.y, rect.width, rect.height, 14, 14);

            g2.setColor(isStart ? Theme.BACKGROUND_TOP : Theme.TEXT);
            g2.setFont(new Font("Arial", Font.BOLD, 26));
            drawCenteredInRect(g2, labels[i], rect);
        }

        g2.setColor(Theme.ACCENT);
        g2.setFont(new Font("Arial", Font.PLAIN, 18));
        String hint;
        if (panel.getGameModeNumber() == 1) {
            hint = "PRACTICE: Enables two-stack Undo & Redo moves.";
        } else if (panel.getGameModeNumber() == 2) {
            hint = "TIMED: Beat the countdown (90s / 240s / 480s).";
        } else if (panel.getGameModeNumber() == 3) {
            hint = "SHIELD: Survive 2 mine hits (3 lives total).";
        } else {
            hint = "CLASSIC: Standard rules. No Undo/Redo or timer.";
        }
        drawCenteredString(g2, hint, 615);

        g2.setColor(Theme.TEXT);
        g2.setFont(new Font("Arial", Font.PLAIN, 20));
        drawCenteredString(g2, "Click an option to select", 665);
    }

    private static void drawBoardArea(Graphics2D g2, Action game) {
        GradientPaint area = new GradientPaint(
            BOARD_BOX_X, BOARD_BOX_Y, Theme.AREA_TOP,
            BOARD_BOX_X, BOARD_BOX_Y + BOARD_BOX_H, Theme.AREA_BOTTOM
        );
        g2.setPaint(area);
        g2.fillRoundRect(BOARD_BOX_X, BOARD_BOX_Y, BOARD_BOX_W, BOARD_BOX_H, 15, 15);

        g2.setColor(Theme.BORDER_GLOW);
        g2.setStroke(new BasicStroke(4f));
        g2.drawRoundRect(BOARD_BOX_X - 4, BOARD_BOX_Y - 4, BOARD_BOX_W + 8, BOARD_BOX_H + 8, 15, 15);

        Board board = game.board;
        int size = getCellSize(board);
        int startX = getBoardX(board);
        int startY = getBoardY(board);
        int arc = Math.max(4, size / 5);
        int fontSize = Math.max(12, size / 2 + 2);
        Font cellFont = new Font("Arial", Font.BOLD, fontSize);
        boolean lost = "LOST".equals(game.status);

        g2.setFont(cellFont);
        g2.setStroke(new BasicStroke(1.5f));

        for (int r = 0; r < board.rows; r++) {
            for (int c = 0; c < board.cols; c++) {
                Cell cell = board.grid[r][c];
                int x = startX + c * size;
                int y = startY + r * size;
                drawCell(g2, cell, x, y, size, arc, lost);
            }
        }
    }

    private static void drawCell(Graphics2D g2, Cell cell, int x, int y, int size, int arc, boolean lost) {
        int drawSize = size - 2;

        if (!cell.isRevealed) {
            g2.setColor(Theme.TILE_HIDDEN);
            g2.fillRoundRect(x + 1, y + 1, drawSize, drawSize, arc, arc);
            g2.setColor(Theme.TILE_HIDDEN_HIGHLIGHT);
            g2.drawRoundRect(x + 1, y + 1, drawSize, drawSize, arc, arc);

            if (cell.isFlagged) {
                drawFlag(g2, x, y, size);
            } else if (lost && cell.isMine) {
                drawMine(g2, x, y, size);
            }
            return;
        }

        if (cell.isMine) {
            g2.setColor(cell.isFlagged ? Theme.MINE_SHIELDED : Theme.MINE_BACKGROUND);
            g2.fillRoundRect(x + 1, y + 1, drawSize, drawSize, arc, arc);
            drawMine(g2, x, y, size);
            return;
        }

        g2.setColor(Theme.TILE_REVEALED);
        g2.fillRoundRect(x + 1, y + 1, drawSize, drawSize, arc, arc);
        g2.setColor(Theme.GRID_LINE);
        g2.drawRoundRect(x + 1, y + 1, drawSize, drawSize, arc, arc);

        if (cell.nearMines > 0) {
            g2.setColor(Theme.numberColor(cell.nearMines));
            drawCenteredInRect(g2, String.valueOf(cell.nearMines), new Rectangle(x, y, size, size));
        }
    }

    //flag
    private static void drawFlag(Graphics2D g2, int x, int y, int size) {
        int poleX = x + size * 2 / 5;
        int topY = y + size / 4;
        int botY = y + size * 3 / 4;

        g2.setColor(Theme.TEXT);
        g2.setStroke(new BasicStroke(2f));
        g2.drawLine(poleX, topY, poleX, botY);
        g2.fillRect(x + size / 4, botY - 1, size / 2, 2);

        int[] xs = { poleX, x + size * 4 / 5, poleX };
        int[] ys = { topY, y + size * 2 / 5, y + size * 11 / 20 };
        g2.setColor(Theme.FLAG_COLOR);
        g2.fillPolygon(xs, ys, 3);
    }

    //mine
    private static void drawMine(Graphics2D g2, int x, int y, int size) {
        int d = Math.max(10, size / 2);
        int cx = x + size / 2;
        int cy = y + size / 2;
        int r = d / 2 + 2;

        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(2f));
        g2.drawLine(cx, cy - r -2, cx, cy );
        g2.fillOval(cx - d / 2, cy - d / 2, d, d);
    }

    private static void drawSidePanels(Graphics2D g2, GamePanel panel, Action game) {
        g2.setColor(Theme.BORDER_GLOW);
        g2.setStroke(new BasicStroke(3.5f));
        g2.drawRoundRect(SIDE_X, INFO_BOX_Y, SIDE_W, INFO_BOX_H, 20, 20);
        g2.drawRoundRect(SIDE_X, STACK_BOX_Y, SIDE_W, STACK_BOX_H, 20, 20);
        g2.drawRoundRect(SIDE_X, GUIDE_BOX_Y, SIDE_W, GUIDE_BOX_H, 20, 20);

        int textX = SIDE_X + 18;

        //info
        g2.setColor(Theme.ACCENT);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString("GAME INFO", textX, INFO_BOX_Y + 28);

        g2.setColor(Theme.TEXT);
        g2.setFont(new Font("Arial", Font.BOLD, 18));
        g2.drawString("MINES:  " + game.getRemainingMines(), textX, INFO_BOX_Y + 60);
        g2.drawString("DIFF:  " + panel.getDifficultyName(), textX, INFO_BOX_Y + 88);
        g2.drawString("MODE:  " + panel.getModeName(), textX, INFO_BOX_Y + 116);

        if (panel.getGameModeNumber() == 2) {
            g2.setColor(panel.getTimeLeft() <= 10 ? Theme.LOST : Color.YELLOW);
            g2.drawString("TIME:  " + panel.getTimeLeft() + "s", textX, INFO_BOX_Y + 144);
        } else if (panel.getGameModeNumber() == 3) {
            g2.setColor(Theme.TEXT);
            g2.drawString("LIVES:  " + panel.getLives() + "/" + GamePanel.MAX_LIVES, textX, INFO_BOX_Y + 144);
        } else {
            g2.setColor(Theme.DISABLED_TEXT);
            g2.drawString("TIME:  --", textX, INFO_BOX_Y + 144);
        }

        g2.setColor(Theme.TEXT);
        g2.setFont(new Font("Arial", Font.PLAIN, 15));
        g2.drawString("GRID: " + game.board.rows + "x" + game.board.cols, textX, INFO_BOX_Y + 170);

        //stack history
        g2.setColor(Theme.ACCENT);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString("DSA STACKS", textX, STACK_BOX_Y + 28);

        if (panel.getGameModeNumber() == 1) {
            drawSideButton(g2, UNDO_RECT, "UNDO (" + game.undoStack.size() + ")", !game.undoStack.isEmpty());
            drawSideButton(g2, REDO_RECT, "REDO (" + game.redoStack.size() + ")", !game.redoStack.isEmpty());
        } else if (panel.getGameModeNumber() == 3) {
            g2.setColor(Theme.DISABLED_TEXT);
            g2.setFont(new Font("Arial", Font.PLAIN, 15));
            g2.drawString("Shield active (3 lives).", textX, STACK_BOX_Y + 68);
            g2.drawString("Hit mines turn orange.", textX, STACK_BOX_Y + 94);
            g2.drawString("Undo needs PRACTICE.", textX, STACK_BOX_Y + 118);
        } else {
            g2.setColor(Theme.DISABLED_TEXT);
            g2.setFont(new Font("Arial", Font.PLAIN, 15));
            g2.drawString("Undo/Redo disabled.", textX, STACK_BOX_Y + 68);
            g2.drawString("Choose PRACTICE mode", textX, STACK_BOX_Y + 94);
            g2.drawString("in Menu to enable.", textX, STACK_BOX_Y + 118);
        }

        //mouse control vs new gane and menu
        g2.setColor(Theme.ACCENT);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString("CONTROLS", textX, GUIDE_BOX_Y + 28);

        g2.setColor(Theme.TEXT);
        g2.setFont(new Font("Arial", Font.PLAIN, 15));
        g2.drawString("L-Click : Open cell", textX, GUIDE_BOX_Y + 54);
        g2.drawString("R-Click : Flag cell", textX, GUIDE_BOX_Y + 78);

        drawSideButton(g2, NEW_GAME_RECT, "NEW GAME", true);
        drawSideButton(g2, MENU_RECT, "MENU", true);
    }

    private static void drawSideButton(Graphics2D g2, Rectangle rect, String label, boolean enabled) {
        g2.setColor(enabled ? Theme.ACCENT : Theme.DISABLED_BG);
        g2.fillRoundRect(rect.x, rect.y, rect.width, rect.height, 10, 10);

        g2.setColor(enabled ? Theme.BACKGROUND_TOP : Theme.DISABLED_TEXT);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        drawCenteredInRect(g2, label, rect);
    }

    private static void drawEndOverlay(Graphics2D g2, GamePanel panel, Action game) {
        g2.setColor(Color.YELLOW);
        g2.setFont(new Font("Arial", Font.BOLD, 24));
        drawCenteredString(g2, "Click NEW GAME to retry or MENU to return", 62);

        int bannerH = 84;
        int bannerY = BOARD_BOX_Y + (BOARD_BOX_H - bannerH) / 2;
        g2.setColor(new Color(0, 0, 0, 175));
        g2.fillRect(BOARD_BOX_X, bannerY, BOARD_BOX_W, bannerH);

        String message;
        if ("WON".equals(game.status)) {
            message = "YOU WON!";
        } else if (panel.getGameModeNumber() == 3) {
            message = "OUT OF LIVES!";
        } else {
            message = panel.isTimedOut() ? "TIME'S UP!" : "GAME OVER";
        }

        g2.setColor(Theme.statusColor(game.status));
        g2.setFont(new Font("Arial", Font.BOLD, 46));
        drawCenteredInRect(g2, message, new Rectangle(BOARD_BOX_X, bannerY, BOARD_BOX_W, bannerH));
    }

    private static void drawCenteredString(Graphics2D g2, String text, int baselineY) {
        FontMetrics fm = g2.getFontMetrics();
        int x = (GamePanel.WIDTH - fm.stringWidth(text)) / 2;
        g2.drawString(text, x, baselineY);
    }
    private static void drawCenteredInRect(Graphics2D g2, String text, Rectangle rect) {
        FontMetrics fm = g2.getFontMetrics();
        int tx = rect.x + (rect.width - fm.stringWidth(text)) / 2;
        int ty = rect.y + (rect.height - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(text, tx, ty);
    }
}