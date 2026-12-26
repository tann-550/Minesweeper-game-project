package gameplay;

import gui.GamePanel;
import gui.GameUI;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.SwingUtilities;
import model.Board;
import model.Cell;

public class Control extends MouseAdapter {
    private final Action action;
    private final GamePanel gamePanel;

    public Control(Action action, GamePanel gamePanel) {
        this.action = action;
        this.gamePanel = gamePanel;
    }

    public void render() {
        this.gamePanel.onGameUpdated();
    }

    @Override
    public void mousePressed(MouseEvent e) {
        int mouseX = e.getX();
        int mouseY = e.getY();
        GamePanel.GameState state = this.gamePanel.getCurrentState();

        if (state == GamePanel.GameState.MENU) {
            if (SwingUtilities.isLeftMouseButton(e)) {
                int option = GameUI.getMenuOptionAt(mouseX, mouseY);
                if (option != -1) {
                    selectMenuOption(option);
                    this.gamePanel.repaint();
                }
            }
            return;
        }

        if (SwingUtilities.isLeftMouseButton(e)) {
            if (GameUI.MENU_RECT.contains(mouseX, mouseY)) {
                this.gamePanel.returnToMenu();
                return;
            }
            if (GameUI.NEW_GAME_RECT.contains(mouseX, mouseY)) {
                this.gamePanel.resetGame();
                return;
            }
            if (this.gamePanel.getGameModeNumber() == 1) {
                if (GameUI.UNDO_RECT.contains(mouseX, mouseY)) {
                    this.action.undo();
                    return;
                }
                if (GameUI.REDO_RECT.contains(mouseX, mouseY)) {
                    this.action.redo();
                    return;
                }
            }
        }

        if (!"PLAYING".equals(this.action.status)) {
            return;
        }

        Board board = this.action.board;
        int size = GameUI.getCellSize(board);
        int left = GameUI.getBoardX(board);
        int top = GameUI.getBoardY(board);
        int right = left + board.cols * size;
        int bottom = top + board.rows * size;

        if (mouseX < left || mouseX >= right || mouseY < top || mouseY >= bottom) {
            return;
        }

        int col = (mouseX - left) / size;
        int row = (mouseY - top) / size;

        if (SwingUtilities.isLeftMouseButton(e)) {
            if (this.gamePanel.getGameModeNumber() == 3) {
                Cell cell = board.grid[row][col];
                if (!board.firstClick && !cell.isRevealed && !cell.isFlagged && cell.isMine) {
                    int remainingLives = this.gamePanel.loseLife();
                    if (remainingLives > 0) {
                        this.action.toggleFlag(row, col);
                        cell.isRevealed = true;
                        this.gamePanel.repaint();
                        return;
                    }
                }
            }
            this.action.openCell(row, col);
        } else if (SwingUtilities.isRightMouseButton(e)) {
            this.action.toggleFlag(row, col);
        }
    }

    private void selectMenuOption(int option) {
        if (option == 0) {
            this.gamePanel.resetGame();
        } else if (option == 1) {
            this.gamePanel.cycleDifficulty();
        } else if (option == 2) {
            this.gamePanel.cycleMode();
        } else if (option == 3) {
            System.exit(0);
        }
    }
}