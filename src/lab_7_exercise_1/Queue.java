/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        30/11/2026
 */
package lab_7_exercise_1;
public class Queue {
    private Node front;
    private Node rear;
    public Queue() {
        front = null;
        rear = null;
    }
    // Add a new node at the rear of the queue.
    public void enqueue(int value) {
        Node newNode = new Node(value);
        // Check if the queue is empty.
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }
    // Remove and return the front element.
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }
        int value = front.data;
        front = front.next;
        // Update rear if the queue becomes empty.
        if (front == null) {
            rear = null;
        }
        return value;
    }
    // Check if the queue is empty.
    public boolean isEmpty() {
        return front == null;
    }
    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }
        Node current = front;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }
}
