package model;
import java.util.ArrayList;
import java.util.List;

public interface Command {
    boolean execute();
    void undo();
    
    class OpenCell implements Command {
        private Board board;
        private int row;
        private int col;

        public List<Cell> revealedCells;

        public OpenCell(Board board, int row, int col) {
            this.board = board;
            this.row = row;
            this.col = col;
            this.revealedCells = new ArrayList<>();
        }

        @Override
        public boolean execute() {
            this.revealedCells = this.board.revealCell(this.row, this.col);
            return this.revealedCells.size() > 0;
        }
        @Override
        public void undo() {
            for (int i = 0; i < this.revealedCells.size(); i++) {
                this.revealedCells.get(i).isRevealed = false;
            }
        }
    }

    class FlagCell implements Command {
        private Board board;
        private int row;
        private int col;

        public FlagCell(Board board, int row, int col) {
            this.board = board;
            this.row = row;
            this.col = col;
        }
        @Override
        public boolean execute() {
            return this.board.toggleFlag(this.row, this.col);
        }
        @Override
        public void undo() {
            this.board.toggleFlag(this.row, this.col);
        }
    }
}