import {Stack} from './dsa/Stack.js';
import {Queue} from './dsa/Queue.js';

const undoStack = new Stack();
undoStack.push("Move 1: Open cell (0,0)");
undoStack.push("Move 2: Flagged at (1,2)");
console.log("Test Undo Stack (pop):", undoStack.pop()); // Must print "Move 2"

const bfsQueue = new Queue();
bfsQueue.enqueue("Cell (3,3)");
bfsQueue.enqueue("Cell (3,4)");
console.log("Test BFS Queue (dequeue):", bfsQueue.dequeue()); // Must print cell (3,3)