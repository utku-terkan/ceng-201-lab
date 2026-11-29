/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        16/11/2026
 */
package lab_5_exercise_1;
public class QueueUsingArrayDemo {
    public static void main(String[] args) {
        String[] students = {
                "Ali", "Ayse", "Mehmet", "Zeynep", "Ahmet",
                "Elif", "Mustafa", "Fatma", "Can", "Ece",
                "Burak", "Deniz", "Emre", "Selin", "Mert",
                "Ceren", "Kerem", "Dilan", "Onur", "Seda"
        };
        // Create a queue with capacity 10
        Queue<String> queue = new Queue<>(10);
        // Add the first 10 students
        for (int i = 0; i < 10; i++) {
            queue.enqueue(students[i]);
        }
        System.out.println("Original Queue: " + queue);
        System.out.println("Queue Size: " + queue.size());
        System.out.println("First Student: " + queue.peek());
        System.out.println("\nRemoving three students:");
        // Remove the first three students
        for (int i = 0; i < 3; i++) {
            System.out.println("Removed: " + queue.dequeue());
        }
        // Display the remaining students
        System.out.println("\nQueue After Removal: " + queue);
        System.out.println("Final Queue Size: " + queue.size());
        // A circular queue can reuse empty positions
        // queue.enqueue(students[11]);
        // System.out.println("Queue Size: " + queue.size());
    }
}
