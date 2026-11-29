/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        23/11/2026
 */
package lab_6_exercise_1;
public class Stack {
    private Node top;
    public Stack() {
        top = null;
    }
    // Add a new element to the stack
    public void push(String value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }
    // Remove and return the top element
    public String pop() {
        if (isEmpty()) {
            return null;
        }
        String value = top.data;
        top = top.next;
        return value;
    }
    // Return the top element without removing it
    public String peek() {
        if (isEmpty()) {
            return null;
        }
        return top.data;
    }
    // Check if the stack is empty
    public boolean isEmpty() {
        return top == null;
    }
    // Display all elements
    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }
        Node current = top;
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
