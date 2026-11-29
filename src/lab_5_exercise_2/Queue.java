/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        16/11/2026
 */
package lab_5_exercise_2;
public class Queue {
    private Node front;
    private Node rear;
    private int size;
    public Queue() {
        front = null;
        rear = null;
        size = 0;
    }
    // Add a customer to the queue
    public void enqueue(String customerName) {
        Node newNode = new Node(customerName);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }
    // Remove the first customer
    public String dequeue() {
        if (isEmpty()) {
            return null;
        }
        String customerName = front.customerName;
        front = front.next;
        // Reset rear if the queue becomes empty
        if (front == null) {
            rear = null;
        }

        size--;
        return customerName;
    }
    // Check if the queue is empty
    public boolean isEmpty() {
        return front == null;
    }
    // Return the number of customers
    public int size() {
        return size;
    }
    // Display the waiting customers
    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }
        Node current = front;
        while (current != null) {
            System.out.print(current.customerName);
            if (current.next != null) {
                System.out.print(" -> ");
            }
            current = current.next;
        }
        System.out.println();
    }
}
