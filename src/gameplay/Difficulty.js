export class Easy {
	constructor() {
		this.name = 'EASY';
		this.rows = 9;
		this.cols = 9;
		this.mines = 10;
	}
}

export class Medium {
	constructor() {
		this.name = 'MEDIUM';
		this.rows = 16;
		this.cols = 16;
		this.mines = 40;
	}
}

export class Hard {
	constructor() {
		this.name = 'HARD';
		this.rows = 16;
		this.cols = 30;
		this.mines = 99;
	}
}