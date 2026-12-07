/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        30/11/2026
 */
package lab_7_exercise_2;
public class StudentQueue {
    class Node {
        Student data;
        Node next;
        Node(Student data) {
            this.data = data;
        }
    }
    Node front;
    Node rear;
    // Check if the queue is empty.
    public boolean isEmpty() {
        return front == null;
    }
    // Add a student to the end of the queue.
    public void enqueue(Student s) {
        Node newNode = new Node(s);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }
    // Remove the first student from the queue.
    public Student dequeue() {
        if (isEmpty()) {
            return null;
        }
        Student student = front.data;
        front = front.next;
        // Reset rear if the queue becomes empty.
        if (front == null) {
            rear = null;
        }
        return student;
    }
    public void display() {
        Node current = front;
        System.out.println("\nWaiting Queue:");
        if (isEmpty()) {
            System.out.println("No students are waiting.");
            return;
        }
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }
}