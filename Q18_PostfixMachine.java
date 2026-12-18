// Tutorial 6, Question 18: Postfix Machine
import java.util.Scanner;
import java.util.Stack;

public class Q18_PostfixMachine {

    static int evaluate(String expression) {
        Stack<Integer> stack = new Stack<>();

        for (String token : expression.trim().split("\\s+")) {
            switch (token) {
                case "+":
                case "-":
                case "*":
                case "/":
                    int operand2 = stack.pop();   // first pop = right operand
                    int operand1 = stack.pop();   // second pop = left operand
                    stack.push(calculate(operand1, token, operand2));
                    break;
                default:
                    stack.push(Integer.parseInt(token));
            }
        }
        return stack.pop();
    }

    static int calculate(int operand1, String operator, int operand2) {
        switch (operator) {
            case "+":
                return operand1 + operand2;
            case "-":
                return operand1 - operand2;
            case "*":
                return operand1 * operand2;
            default:
                return operand1 / operand2;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine();
        int end = line.indexOf(';');

        if (end == -1) {
            System.out.println("ERROR: no END OF STRING in the expression");
        } else {
            // Evaluate only the part before the semicolon
            System.out.println(evaluate(line.substring(0, end)));
        }
        input.close();
    }
}
