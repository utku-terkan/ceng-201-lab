/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        26/10/2026
 */
package lab_4_exercise_1;
public class BracketStack {
    private class Node {
        char data;
        Node next;
        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }
    private Node top;
    public BracketStack() {
        top = null;
    }
    // Add a new element to the stack
    public void push(char value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }
    // Remove and return the top element
    public char pop() {
        if (isEmpty()) {
            return '\0';
        }
        char value = top.data;
        top = top.next;

        return value;
    }
    // Return the top element without removing it
    public char peek() {
        if (isEmpty()) {
            return '\0';
        }
        return top.data;
    }
    // Check if the stack is empty
    public boolean isEmpty() {
        return top == null;
    }
}
