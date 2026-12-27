/**
 * ReverseEquationDemo.java
 *
 * Your Name:        Emir Böke
 * Your Student ID:  240446601
 * Your Date:        26.10.2026
 */

public class ReverseEquationDemo {

    public static void main(String[] args) {

        String[] equations = {
            "20-3+5*2",
            "5+2*56-2/4",
            "123+45*6",
            "100/25-7"
        };

        for (int i = 0; i < equations.length; i++) {
            System.out.println("Input:  " + equations[i]);
            System.out.println("Output: " + EquationReverser.reverseEquation(equations[i]));
            if (i < equations.length - 1) {
                System.out.println();
            }
        }
    }
}
