package model;

import dsa.Queue;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Board {
    public int rows;
    public int cols;
    public int totalMines;
    public boolean firstClick;
    public Cell[][] grid;
    private Random random;

    public Board(int rows, int cols, int totalMines) {
        this.rows = rows;
        this.cols = cols;
        this.totalMines = totalMines;
        this.firstClick = true;
        this.random = new Random();
        this.grid = createGrid();
    }

    private Cell[][] createGrid() {
        Cell[][] newGrid = new Cell[this.rows][this.cols];

        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                newGrid[r][c] = new Cell(r, c);
            }
        }

        return newGrid;
    }

    public List<Cell> getNeighbors(int row, int col) {
        List<Cell> neighbors = new ArrayList<>();

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) {
                    continue;
                }

                int neighborRow = row + dr;
                int neighborCol = col + dc;

                boolean isInsideRows = neighborRow >= 0 && neighborRow < this.rows;
                boolean isInsideCols = neighborCol >= 0 && neighborCol < this.cols;

                if (isInsideRows && isInsideCols) {
                    neighbors.add(this.grid[neighborRow][neighborCol]);
                }
            }
        }

        return neighbors;
    }

    private void placeMines(int safeRow, int safeCol) {
        int placedMines = 0;

        while (placedMines < this.totalMines) {
            int randomRow = this.random.nextInt(this.rows);
            int randomCol = this.random.nextInt(this.cols);

            boolean isNearFirstClick =
                Math.abs(randomRow - safeRow) <= 1 &&
                Math.abs(randomCol - safeCol) <= 1;

            Cell targetCell = this.grid[randomRow][randomCol];

            if (!targetCell.isMine && !isNearFirstClick) {
                targetCell.isMine = true;
                placedMines++;
            }
        }

        countNearMines();
    }

    private void countNearMines() {
        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                Cell currentCell = this.grid[r][c];

                if (currentCell.isMine) {
                    continue;
                }

                List<Cell> neighbors = getNeighbors(r, c);
                int mineCount = 0;

                for (int i = 0; i < neighbors.size(); i++) {
                    if (neighbors.get(i).isMine) {
                        mineCount++;
                    }
                }
                currentCell.nearMines = mineCount;
            }
        }
    }

    public List<Cell> revealCell(int row, int col) {
        Cell startCell = this.grid[row][col];

        if (startCell.isRevealed || startCell.isFlagged) {
            return new ArrayList<>();
        }

        if (this.firstClick) {
            placeMines(row, col);
            this.firstClick = false;
        }

        List<Cell> revealedList = new ArrayList<>();
        Queue<Cell> bfsQueue = new Queue<>();

        startCell.isRevealed = true;
        revealedList.add(startCell);

        if (!startCell.isMine && startCell.nearMines == 0) {
            bfsQueue.enqueue(startCell);
        }

        while (!bfsQueue.isEmpty()) {
            Cell currentCell = bfsQueue.dequeue();
            List<Cell> neighbors = getNeighbors(currentCell.row, currentCell.col);

            for (int i = 0; i < neighbors.size(); i++) {
                Cell neighbor = neighbors.get(i);

                if (!neighbor.isRevealed && !neighbor.isFlagged && !neighbor.isMine) {
                    neighbor.isRevealed = true;
                    revealedList.add(neighbor);

                    if (neighbor.nearMines == 0) {
                        bfsQueue.enqueue(neighbor);
                    }
                }
            }
        }
        return revealedList;
    }

    public boolean toggleFlag(int row, int col) {
        Cell cell = this.grid[row][col];

        if (cell.isRevealed) {
            return false;
        }
        cell.isFlagged = !cell.isFlagged;
        return true;
    }

    public boolean checkWin() {
        for (int r = 0; r < this.rows; r++) {
            for (int c = 0; c < this.cols; c++) {
                Cell cell = this.grid[r][c];

                if (!cell.isMine && !cell.isRevealed) {
                    return false;
                }
            }
        }
        return true;
    }
}