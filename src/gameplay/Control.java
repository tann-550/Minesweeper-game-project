package gameplay;

import gui.GamePanel;
import model.Cell;

import javax.swing.*;

public class Control {
    private final Action game;
    private final GamePanel view;

    public Control(Action game, GamePanel view) {
        this.game = game;
        this.view = view;
    }

    public void onCellClicked(int row, int col, JButton tile) {
        Cell cell = game.board.grid[row][col];
        if (!"PLAYING".equals(game.status) || cell.isRevealed) {
            return;
        }

        if (cell.isFlagged) {
            game.toggleFlag(row, col);
            return;
        }
        showCellChoices(row, col, tile);
    }
    private void showCellChoices(int row, int col, JButton tile) {
        JPopupMenu menu = new JPopupMenu();
        menu.add("Flag").addActionListener(e -> game.toggleFlag(row, col));
        menu.add("Reveal").addActionListener(e -> game.openCell(row, col));
        menu.show(tile, 0, tile.getHeight());
    }

    public void render() {
        view.render(game);
    }
}
