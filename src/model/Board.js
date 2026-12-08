import { Cell } from './Cell.js';
import { Queue } from '../dsa/Queue.js';

export class Board {
	constructor(rows, cols, totalMines) {
		this.rows = rows;
		this.cols = cols;
		this.totalMines = totalMines;
		this.firstClick = true;
		this.grid = this.createGrid();
	}

	createGrid() {
		const grid = [];

		for (let r = 0; r < this.rows; r++) {
			const row = [];
			for (let c = 0; c < this.cols; c++) {
				row.push(new Cell(r, c));
			}
			grid.push(row);
		}

		return grid;
	}

	getNeighbors(row, col) {
		const neighbors = [];

		for (let dr = -1; dr <= 1; dr++) {
			for (let dc = -1; dc <= 1; dc++) {
				if (dr === 0 && dc === 0) {
					continue;
				}

				const neighborRow = row + dr;
				const neighborCol = col + dc;
				const isInsideRows = neighborRow >= 0 && neighborRow < this.rows;
				const isInsideCols = neighborCol >= 0 && neighborCol < this.cols;

				if (isInsideRows && isInsideCols) {
					neighbors.push(this.grid[neighborRow][neighborCol]);
				}
			}
		}
		return neighbors;
	}

	placeMines(safeRow, safeCol) {
		let placedMines = 0;

		while (placedMines < this.totalMines) {
			const randomRow = Math.floor(Math.random() * this.rows);
			const randomCol = Math.floor(Math.random() * this.cols);

			const isNearFirstClick = Math.abs(randomRow - safeRow) <= 1 && Math.abs(randomCol - safeCol) <= 1;
			const targetCell = this.grid[randomRow][randomCol];

			if (!targetCell.isMine && !isNearFirstClick) {
				targetCell.isMine = true;
				placedMines++;
			}
		}
		this.countNearMines();
	}

	countNearMines() {
		for (let r = 0; r < this.rows; r++) {
			for (let c = 0; c < this.cols; c++) {
				const currentCell = this.grid[r][c];

				if (currentCell.isMine) {
					continue;
				}

				const neighbors = this.getNeighbors(r, c);
				let mineCount = 0;

				for (let i = 0; i < neighbors.length; i++) {
					if (neighbors[i].isMine) {
						mineCount++;
					}
				}
				currentCell.nearMines = mineCount;
			}
		}
	}

	revealCell(row, col) {
		const startCell = this.grid[row][col];

		if (startCell.isRevealed || startCell.isFlagged) {
			return [];
		}
		if (this.firstClick) {
			this.placeMines(row, col);
			this.firstClick = false;
		}

		const revealedList = [];
		const bfsQueue = new Queue();

		startCell.isRevealed = true;
		revealedList.push(startCell);

		if (!startCell.isMine && startCell.nearMines === 0) {
			bfsQueue.enqueue(startCell);
		}

		while (!bfsQueue.isEmpty()) {
			const currentCell = bfsQueue.dequeue();
			const neighbors = this.getNeighbors(currentCell.row, currentCell.col);

			for (let i = 0; i < neighbors.length; i++) {
				const neighbor = neighbors[i];

				if (!neighbor.isRevealed && !neighbor.isFlagged && !neighbor.isMine) {
					neighbor.isRevealed = true;
					revealedList.push(neighbor);

					if (neighbor.nearMines === 0) {
						bfsQueue.enqueue(neighbor);
					}
				}
			}
		}
		return revealedList;
	}

	toggleFlag(row, col) {
		const cell = this.grid[row][col];

		if (cell.isRevealed) {
			return false;
		}

		cell.isFlagged = !cell.isFlagged;
		return true;
	}

	checkWin() {
		for (let r = 0; r < this.rows; r++) {
			for (let c = 0; c < this.cols; c++) {
				const cell = this.grid[r][c];
				if (!cell.isMine && !cell.isRevealed) {
					return false;
				}
			}
		}
		return true;
	}
}