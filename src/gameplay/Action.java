package gameplay;

import dsa.Stack;
import model.Board;
import model.Command;

public class Action {
    public Difficulty difficulty;
    public Board board;
    public String status; // PLAYING, WON,LOST

    public Stack<Command> undoStack;
    public Stack<Command> redoStack;

    private Control control;

    public Action() {
        this.control = null;
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
        startNewGame(new Difficulty.Easy());
    }

    public Action(Difficulty difficulty) {
        this.control = null;
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
        startNewGame(difficulty);
    }

    public void setControl(Control control) {
        this.control = control;
        refresh();
    }

    public void startNewGame() {
        startNewGame(this.difficulty);
    }

    public void startNewGame(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.board = new Board(difficulty.rows, difficulty.cols, difficulty.mines);
        this.undoStack.clear();
        this.redoStack.clear();
        this.status = "PLAYING";
        refresh();
    }

    public void openCell(int row, int col) {
        if (!this.status.equals("PLAYING")) {
            return;
        }

        Command command = new Command.OpenCell(this.board, row, col);
        boolean isValidMove = command.execute();

        if (isValidMove) {
            this.undoStack.push(command);
            this.redoStack.clear();

            updateGameStatus(command);
            refresh();
        }
    }
    public void toggleFlag(int row, int col) {
        if (!this.status.equals("PLAYING")) {
            return;
        }

        Command command = new Command.FlagCell(this.board, row, col);
        boolean isValidMove = command.execute();

        if (isValidMove) {
            this.undoStack.push(command);
            this.redoStack.clear();
            refresh();
        }
    }

    public void undo() {
        if (this.undoStack.isEmpty()) {
            return;
        }

        Command lastCommand = this.undoStack.pop();
        lastCommand.undo();

        this.redoStack.push(lastCommand);
        this.status = "PLAYING";
        refresh();
    }

    public void redo() {
        if (this.redoStack.isEmpty()) {
            return;
        }
        Command nextCommand = this.redoStack.pop();
        nextCommand.execute();
        this.undoStack.push(nextCommand);

        updateGameStatus(nextCommand);
        refresh();
    }

    private void updateGameStatus(Command command) {
        if (command instanceof Command.OpenCell) {
            Command.OpenCell openCommand = (Command.OpenCell) command;

            for (int i = 0; i < openCommand.revealedCells.size(); i++) {
                if (openCommand.revealedCells.get(i).isMine) {
                    this.status = "LOST";
                    return;
                }
            }
        }

        if (this.board.checkWin()) {
            this.status = "WON";
        }
    }

    public int getRemainingMines() {
        int flaggedCount = 0;

        for (int r = 0; r < this.board.rows; r++) {
            for (int c = 0; c < this.board.cols; c++) {
                if (this.board.grid[r][c].isFlagged) {
                    flaggedCount++;
                }
            }
        }
        return this.board.totalMines - flaggedCount;
    }

    private void refresh() {
        if (this.control != null) {
            this.control.render();
        }
    }
}