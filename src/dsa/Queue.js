export class Queue {
	constructor() {
		this.items = {};
		this.head = 0;
		this.tail = 0;
	}

	// Time Complexity: O(1)
	enqueue(element) {
		this.items[this.tail] = element;
		this.tail++;
	}

	// Time Complexity: O(1)
	dequeue() {
		if (this.isEmpty()) { return null; }

		const item = this.items[this.head];
		delete this.items[this.head];
		this.head++;
		return item;
	}

	// Time Complexity: O(1)
	isEmpty() { return this.tail - this.head === 0; }

	// Time Complexity: O(1)
	size() { return this.tail - this.head;}

	// Time Complexity: O(1)
	clear() {
		this.items = {};
		this.head = 0;
		this.tail = 0;
	}
}