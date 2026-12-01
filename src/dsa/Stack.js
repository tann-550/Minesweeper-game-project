export class Stack {
	constructor() {this.items = [];}

	// All algorithmns have complexity O(1)
	// Push and Pop
	push(element) {this.items.push(element);}

	pop() {
		if (this.isEmpty()) {return null;}
		return this.items.pop();
	}


	// Peek without deleting
	peek() {
		if (this.isEmpty()) {return null;}
		return this.items[this.items.length - 1];
	}

	isEmpty() {return this.items.length == 0;}

	size() {return this.items.length;}

	clear() {this.items = [];}
}