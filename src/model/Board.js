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
				if (dr === 0 && dc === 0) continue;
				const nr = row + dr;
				const nc = col + dc;
				if (nr >= 0 && nr < this.rows && nc >= 0 && nc < this.cols) {
					neighbors.push(this.grid[nr][nc]);
				}
			}
		}
		return neighbors;
	}

	placeMines(safeRow, safeCol) {
		let placed = 0;
		while (placed < this.totalMines) {
			const r = Math.floor(Math.random() * this.rows);
			const c = Math.floor(Math.random() * this.cols);

			const inSafeZone = Math.abs(r - safeRow) <= 1 && Math.abs(c - safeCol) <= 1;
			if (!this.grid[r][c].isMine && !inSafeZone) {
				this.grid[r][c].isMine = true;
				placed++;
			}
		}
		this.countNearMines();
	}

	countNearMines() {
		for (let r = 0; r < this.rows; r++) {
			for (let c = 0; c < this.cols; c++) {
				if (this.grid[r][c].isMine) continue;
				const neighbors = this.getNeighbors(r, c);
				this.grid[r][c].nearMines = neighbors.filter(n => n.isMine).length;
			}
		}
	}

	revealCell(row, col) {
		const start = this.grid[row][col];
		if (start.isRevealed || start.isFlagged) return [];

		if (this.firstClick) {
			this.placeMines(row, col);
			this.firstClick = false;
		}

		const revealed = [];
		const queue = new Queue();

		start.isRevealed = true;
		revealed.push(start);

		if (!start.isMine && start.nearMines === 0) {
			queue.enqueue(start);
		}

		while (!queue.isEmpty()) {
			const current = queue.dequeue();
			for (const neighbor of this.getNeighbors(current.row, current.col)) {
				if (!neighbor.isRevealed && !neighbor.isFlagged && !neighbor.isMine) {
					neighbor.isRevealed = true;
					revealed.push(neighbor);
					if (neighbor.nearMines === 0) {
						queue.enqueue(neighbor);
					}
				}
			}
		}
		return revealed;
	}

	toggleFlag(row, col) {
		const cell = this.grid[row][col];
		if (cell.isRevealed) return false;
		cell.isFlagged = !cell.isFlagged;
		return true;
	}

	checkWin() {
		for (let r = 0; r < this.rows; r++) {
			for (let c = 0; c < this.cols; c++) {
				const cell = this.grid[r][c];
				if (!cell.isMine && !cell.isRevealed) return false;
			}
		}
		return true;
	}
}