/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        26/10/2026
 */
package lab_4_exercise_2;
public class TokenStack {
    private class Node {
        String data;
        Node next;
        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }
    private Node top;
    public TokenStack() {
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
    // Check if the stack is empty
    public boolean isEmpty() {
        return top == null;
    }
}
