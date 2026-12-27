/**
 * BalancedBrackets.java
 *
 * Your Name:        Emir Böke
 * Your Student ID:  240446601
 * Your Date:        26.10.2026
 */

public class BalancedBrackets {

    public static boolean isBalanced(String s) {

        // Create a stack
        BracketStack stack = new BracketStack();

        // 1. Traverse the string character by character.
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // 2. Opening bracket -> push it onto the stack.
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            }
            // 3. Closing bracket
            else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    return false;
                }
                char opening = stack.pop();
                if (!isMatchingPair(opening, ch)) {
                    return false;
                }
            }
            // other characters are ignored
        }

        // 4. At the end, the stack must be empty.
        return stack.isEmpty();
    }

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
