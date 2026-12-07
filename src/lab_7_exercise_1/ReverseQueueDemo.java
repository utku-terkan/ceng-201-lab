/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        30/11/2026
 */
package lab_7_exercise_1;
public class ReverseQueueDemo {
    public static void reverseQueue(Queue queue1, Queue queue2) {
        // Base case: stop when queue1 is empty.
        if (queue1.isEmpty()) {
            return;
        }
        // Remove the first element.
        int value = queue1.dequeue();
        // Process the remaining elements.
        reverseQueue(queue1, queue2);
        // Add the removed element to queue2.
        queue2.enqueue(value);
    }
    public static void main(String[] args) {
        Queue queue1 = new Queue();
        Queue queue2 = new Queue();
        // Add values to the original queue.
        queue1.enqueue(10);
        queue1.enqueue(20);
        queue1.enqueue(30);
        queue1.enqueue(40);
        queue1.enqueue(50);
        System.out.println("Original Queue:");
        queue1.display();
        // Reverse the queue using recursion.
        reverseQueue(queue1, queue2);
        System.out.println("\nReversed Queue:");
        queue2.display();
    }
}