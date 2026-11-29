/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        26/10/2026
 */
package lab_4_exercise_2;
public class EquationReverser {
    public static String reverseEquation(String equation) {
        TokenStack stack = new TokenStack();
        int i = 0;
        // Go through the equation
        while (i < equation.length()) {
            char current = equation.charAt(i);
            // Check if the character is a digit
            if (Character.isDigit(current)) {
                int start = i;
                // Find the end of the number
                while (i < equation.length() &&
                        Character.isDigit(equation.charAt(i))) {
                    i++;
                }
                // Add the whole number to the stack
                stack.push(equation.substring(start, i));
            } else {
                // Add the operator to the stack
                stack.push(String.valueOf(current));
                i++;
            }
        }
        StringBuilder result = new StringBuilder();
        // Get the elements in reverse order
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }
        return result.toString();
    }
}
