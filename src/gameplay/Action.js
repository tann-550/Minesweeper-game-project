import { Board } from '../model/Board.js';
import { Stack } from '../dsa/Stack.js';
import { Easy } from './Difficulty.js';
import { OpenCell, FlagCell } from '../model/Command.js';

export class Action {
	constructor(difficulty = new Easy()) {
		this.control = null;
		this.undoStack = new Stack();
		this.redoStack = new Stack();
		this.startNewGame(difficulty);
	}

	setControl(control) {
		this.control = control;
		this.refresh();
	}

	startNewGame(difficulty = this.difficulty) {
		this.difficulty = difficulty;
		this.board = new Board(difficulty.rows, difficulty.cols, difficulty.mines);
		this.undoStack.clear();
		this.redoStack.clear();
		this.status = 'PLAYING'; // playing, won, lost
		this.refresh();
	}

	openCell(row, col) {
		if (this.status !== 'PLAYING') {
			return;
		}

		const command = new OpenCell(this.board, row, col);
		const isValidMove = command.execute();

		if (isValidMove) {
			this.undoStack.push(command);
			this.redoStack.clear();
			this.updateGameStatus(command);
			this.refresh();
		}
	}

	toggleFlag(row, col) {
		if (this.status !== 'PLAYING') {
			return;
		}

		const command = new FlagCell(this.board, row, col);
		const isValidMove = command.execute();

		if (isValidMove) {
			this.undoStack.push(command);
			this.redoStack.clear();
			this.refresh();
		}
	}

	undo() {
		if (this.undoStack.isEmpty()) {
			return;
		}

		const lastCommand = this.undoStack.pop();
		lastCommand.undo();
		this.redoStack.push(lastCommand);

		this.status = 'PLAYING';
		this.refresh();
	}

	redo() {
		if (this.redoStack.isEmpty()) {
			return;
		}

		const nextCommand = this.redoStack.pop();
		nextCommand.execute();
		this.undoStack.push(nextCommand);
		this.updateGameStatus(nextCommand);
		this.refresh();
	}

	updateGameStatus(command) {
		if (command instanceof OpenCell) {
			for (let i = 0; i < command.revealedCells.length; i++) {
				if (command.revealedCells[i].isMine) {
					this.status = 'LOST';
					return;
				}
			}
		}
		if (this.board.checkWin()) {
			this.status = 'WON';
		}
	}

	getRemainingMines() {
		let flaggedCount = 0;

		for (let r = 0; r < this.board.rows; r++) {
			for (let c = 0; c < this.board.cols; c++) {
				if (this.board.grid[r][c].isFlagged) {
					flaggedCount++;
				}
			}
		}
		return this.board.totalMines - flaggedCount;
	}

	refresh() {
		if (this.control !== null) {
			this.control.render();
		}
	}
}