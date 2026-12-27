/**
 * EquationReverser.java
 *
 * Your Name:        Emir Böke
 * Your Student ID:  240446601
 * Your Date:        26.10.2026
 */

public class EquationReverser {

    // Why is the method static?
    // Because it does not use any instance (object) data; it only works on its
    // parameter. So it can be called directly with the class name:
    // EquationReverser.reverseEquation(...) without creating an object.
    public static String reverseEquation(String equation) {

        TokenStack stack = new TokenStack();

        int i = 0;

        // TODO 1: Traverse the equation from left to right.
        while (i < equation.length()) {
            char current = equation.charAt(i);

            // TODO 2: If the current character is a digit, read the whole number.
            if (Character.isDigit(current)) {
                int start = i;
                while (i < equation.length() && Character.isDigit(equation.charAt(i))) {
                    i++;
                }
                stack.push(equation.substring(start, i));
            }
            // TODO 3: Otherwise, push the operator.
            else {
                stack.push(String.valueOf(current));
                i++;
            }
        }

        // TODO 4: Pop all items to construct the reversed equation.
        StringBuilder result = new StringBuilder();
        while (!stack.isEmpty()) {
            result.append(stack.pop());
        }

        return result.toString();
    }
}
