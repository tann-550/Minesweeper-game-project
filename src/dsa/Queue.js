export class Queue {
	constructor() {
		this.items = {};
		this.head = 0;
		this.tail = 0;
	}

	// Similar with Stack, all algorithms in Queue also have complexity O(1)
	// Enqueue and Dequeue
	enqueue(element) {
		this.items[this.tail] = element;
		this.tail++;
	}

	dequeue() {
		if (this.isEmpty()) {return null;}

		const item = this.items[this.head]; //const = constant
		delete this.items[this.head];
		this.head++;
		return item;
	}

	isEmpty() {return this.tail - this.head == 0;}

	size() {return this.tail - this.head;}

	clear() {
		this.items = {};
		this.head = 0;
		this.tail = 0;
	}
}