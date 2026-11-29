/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        16/11/2026
 */
package lab_5_exercise_1;
public class Queue<T> {
    private T[] items;
    private int front;
    private int rear;
    private int count;
    @SuppressWarnings("unchecked")
    public Queue(int capacity) {
        items = (T[]) new Object[capacity];
        front = 0;
        rear = -1;
        count = 0;
    }
    // Add an element to the queue
    public void enqueue(T value) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }
        rear++;
        items[rear] = value;
        count++;
    }
    // Remove and return the first element
    public T dequeue() {
        if (isEmpty()) {
            return null;
        }
        T removedValue = items[front];
        items[front] = null;
        front++;
        count--;
        return removedValue;
    }
    // Return the first element without removing it
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return items[front];
    }
    // Check if the queue is empty
    public boolean isEmpty() {
        return count == 0;
    }
    // Check if the queue is full
    public boolean isFull() {
        return count == items.length;
    }
    // Return the number of elements
    public int size() {
        return count;
    }
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i < count; i++) {
            int index = front + i;
            result.append(items[index]);
            if (i < count - 1) {
                result.append(", ");
            }
        }
        result.append("]");
        return result.toString();
    }
}
