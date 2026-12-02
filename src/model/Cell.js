export class Cell {
	constructor(row, col) {
		this.row = row;
		this.col = col;
		this.isMine = false;
		this.isRevealed = false;
		this.isFlagged = false;
		this.adjacentMines = 0;
	}
}