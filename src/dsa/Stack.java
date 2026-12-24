package dsa;

import java.util.ArrayList;

public class Stack<T> {
    private ArrayList<T> items;

    public Stack() {
        this.items = new ArrayList<>();
    }

    public void push(T element) {
        this.items.add(element);
    }

    public T pop() {
        if (isEmpty()) {
            return null;
        }

        int lastIndex = this.items.size() - 1;
        return this.items.remove(lastIndex);
    }

    public T peek() {
        if (isEmpty()) {
            return null;
        }

        int lastIndex = this.items.size() - 1;
        return this.items.get(lastIndex);
    }

    public boolean isEmpty() {
        return this.items.size() == 0;
    }

    public int size() {
        return this.items.size();
    }

    public void clear() {
        this.items = new ArrayList<>();
    }
}