// Tutorial 6, Question 17: Reverse Polish Notation
import java.util.Scanner;
import java.util.Stack;

public class Q17_InfixPostfixConverter {

    // Higher number = higher precedence. "(" gets 0 so it is never popped
    // by an operator.
    static int precedence(String operator) {
        switch (operator) {
            case "*":
            case "/":
                return 2;
            case "+":
            case "-":
                return 1;
            default:
                return 0;
        }
    }

    static String toPostfix(String infix) {
        Stack<String> stack = new Stack<>();
        StringBuilder postfix = new StringBuilder();

        // Change a long dash copied from a document into a normal minus,
        // then put spaces around every symbol before splitting
        infix = infix.replace('\u2013', '-').replace('\u2212', '-');
        infix = infix.replaceAll("([-+*/()])", " $1 ").trim();

        for (String token : infix.split("\\s+")) {
            if (token.equals("(")) {
                stack.push(token);
            } else if (token.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    postfix.append(stack.pop()).append(" ");
                }
                if (!stack.isEmpty()) {
                    stack.pop();          // discard the "("
                }
            } else if (precedence(token) > 0) {
                // Operator: pop those with higher or equal precedence first
                while (!stack.isEmpty()
                        && precedence(stack.peek()) >= precedence(token)) {
                    postfix.append(stack.pop()).append(" ");
                }
                stack.push(token);
            } else {
                postfix.append(token).append(" ");   // operand
            }
        }

        while (!stack.isEmpty()) {
            postfix.append(stack.pop()).append(" ");
        }
        return postfix.toString().trim();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(toPostfix(input.nextLine()));
        input.close();
    }
}
