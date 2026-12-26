package gui;

import gameplay.Control;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import model.Board;
import model.Cell;

public class GameUI extends JPanel {
    private final Control control;
    private JButton[][] tiles;

    public GameUI(Control control) {
        this.control = control;
        setBackground(Theme.GRID_LINE);
    }

    public void render(Board board, boolean playing) {
        if (tiles == null || tiles.length != board.rows || tiles[0].length != board.cols) {
            buildGrid(board.rows, board.cols);
        }

        for (int row = 0; row < board.rows; row++) {
            for (int col = 0; col < board.cols; col++) {
                Cell cell = board.grid[row][col];
                JButton tile = tiles[row][col];
                tile.setText(labelFor(cell));
                tile.setEnabled(playing && !cell.isRevealed);
                Theme.paintTile(tile, cell);
            }
        }
    }

    private void buildGrid(int rows, int cols) {
        removeAll();
        setLayout(new GridLayout(rows, cols, Theme.TILE_GAP, Theme.TILE_GAP));
        tiles = new JButton[rows][cols];
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                tiles[row][col] = createTile(row, col);
                add(tiles[row][col]);
            }
        }
        revalidate();
        repaint();
    }

    private JButton createTile(int row, int col) {
        JButton tile = new JButton();
        Theme.styleTile(tile);
        tile.getAccessibleContext().setAccessibleName("Row " + (row + 1) + ", column " + (col + 1));
        tile.addActionListener(e -> control.onCellClicked(row, col, tile));
        return tile;
    }

    private String labelFor(Cell cell) {
        if (cell.isFlagged) {
            return Theme.FLAG;
        }
        if (!cell.isRevealed) {
            return "";
        }
        if (cell.isMine) {
            return Theme.MINE;
        }
        return cell.nearMines == 0 ? "" : Integer.toString(cell.nearMines);
    }
}
