export class Stack {
	constructor() {
		this.items = [];
	}

	// Time Complexity: O(1)
	push(element) {
		this.items.push(element);
	}

	// Time Complexity: O(1)
	pop() {
		if (this.isEmpty()) {return null;}
		return this.items.pop();
	}

	// Time Complexity: O(1)
	peek() {
		if (this.isEmpty()) { return null; }
		return this.items[this.items.length - 1];
	}

	// Time Complexity: O(1)
	isEmpty() {	return this.items.length === 0;}

	// Time Complexity: O(1)
	size() { return this.items.length;}

	// Time Complexity: O(1)
	clear() {this.items = [];}
}