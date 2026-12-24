import dsa.Queue;
import dsa.Stack;

public class main {
    public static void main(String[] args) {
        Stack<String> undoStack = new Stack<>();
        undoStack.push("Move 1: Open cell (0,0)");
        undoStack.push("Move 2: Flagged at (1,2)");

        System.out.println("Test undo Stack(pop): " + undoStack.pop());

        Queue<String> bfsQueue = new Queue<>();
        bfsQueue.enqueue("Cell (3,3)");
        bfsQueue.enqueue("Cell (3,4)");

        System.out.println("Test BFS Queue(dequeue): " + bfsQueue.dequeue());
    }
}