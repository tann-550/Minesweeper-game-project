package dsa;

import java.util.HashMap;

public class Queue<T> {
    private HashMap<Integer, T> items;
    private int head;
    private int tail;

    public Queue() {
        this.items = new HashMap<>();
        this.head = 0;
        this.tail = 0;
    }

    public void enqueue(T element) {
        this.items.put(this.tail, element);
        this.tail++;
    }

    public T dequeue() {
        if (isEmpty()) {
            return null;
        }

        T item = this.items.remove(this.head);
        this.head++;
        return item;
    }

    public boolean isEmpty() {
        return this.tail - this.head == 0;
    }

    public int size() {
        return this.tail - this.head;
    }

    public void clear() {
        this.items = new HashMap<>();
        this.head = 0;
        this.tail = 0;
    }
}