export class CheckCell {
	constructor(board, row, col) {
		this.board = board;
		this.row = row;
		this.col = col;
		this.revealedCells = [];
	}

	execute() {
		this.revealedCells = this.board.revealCell(this.row, this.col);
		return this.revealedCells.length > 0;
	}

	undo() {
		for (const cell of this.revealedCells) {
			cell.isRevealed = false;
		}
	}
}

export class FlagCell {
	constructor(board, row, col) {
		this.board = board;
		this.row = row;
		this.col = col;
	}

	execute() {
		return this.board.toggleFlag(this.row, this.col);
	}

	undo() {
		this.board.toggleFlag(this.row, this.col);
	}
}