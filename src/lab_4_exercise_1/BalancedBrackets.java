/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        26/10/2026
 */
package lab_4_exercise_1;
public class BalancedBrackets {
    public static boolean isBalanced(String s) {
        // Create a new stack
        BracketStack stack = new BracketStack();
        // Go through each character
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            // Add opening brackets to the stack
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            }
            // Check closing brackets
            else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char opening = stack.pop();
                // Return false if brackets do not match
                if (!isMatchingPair(opening, ch)) {
                    return false;
                }
            }
        }
        // Check if any brackets are left
        return stack.isEmpty();
    }
    // Check if the brackets match
    private static boolean isMatchingPair(char opening, char closing) {
        if (opening == '(' && closing == ')') {
            return true;
        }
        if (opening == '[' && closing == ']') {
            return true;
        }
        if (opening == '{' && closing == '}') {
            return true;
        }
        return false;
    }
}
