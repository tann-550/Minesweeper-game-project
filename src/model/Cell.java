package model;

public class Cell {
    public int row;
    public int col;

    public boolean isMine;
    public boolean isRevealed;
    public boolean isFlagged;
    public int nearMines;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.isMine = false;
        this.isRevealed = false;
        this.isFlagged = false;
        this.nearMines = 0;
    }
}