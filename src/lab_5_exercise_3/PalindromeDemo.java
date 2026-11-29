/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        16/11/2026
 */
package lab_5_exercise_3;
import java.util.Scanner;
public class PalindromeDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = input.nextLine();
        // Create a stack and a queue
        Stack stack = new Stack(text.length());
        Queue queue = new Queue(text.length());
        // Add each character to both structures
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            stack.push(ch);
            queue.enqueue(ch);
        }
        boolean isPalindrome = true;
        // Compare characters from the stack and queue
        while (!queue.isEmpty()) {
            char stackChar = stack.pop();
            char queueChar = queue.dequeue();
            if (stackChar != queueChar) {
                isPalindrome = false;
                break;
            }
        }
        // Display the result
        if (isPalindrome) {
            System.out.println("\"" + text
                    + "\" is a palindrome.");
        } else {
            System.out.println("\"" + text
                    + "\" is not a palindrome.");
        }
        input.close();
    }
}
