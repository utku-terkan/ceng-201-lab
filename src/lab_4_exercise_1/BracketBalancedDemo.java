/**
 * Name Surname:UTKU TERKAN
 * Student ID:  240446030
 * Date:        26/10/2026
 */
package lab_4_exercise_1;
public class BracketBalancedDemo {
    public static void main(String[] args) {
        String[] expressions = {
                "[{()}]",
                "[()()]{}",
                "([]",
                "([{]})",
                "abc{defg(ijk)l[mn]op}qr",
                "a(bc)def]"
        };
        System.out.println("========== BALANCED BRACKET TEST ==========");
        // Test each expression
        for (String expression : expressions) {
            boolean result = BalancedBrackets.isBalanced(expression);
            System.out.println("Input: " + expression
                    + " -> Output: " + result);
        }
    }
}
