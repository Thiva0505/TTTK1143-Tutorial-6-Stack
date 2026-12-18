// Tutorial 6, Question 19: Balance Symbol Checker
import java.util.Scanner;
import java.util.Stack;

public class Q19_BalanceSymbolChecker {

    static boolean isBalanced(String expression) {
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);

            if (ch == '(' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']') {
                if (stack.isEmpty()) {
                    return false;             // nothing to match with
                }
                char open = stack.pop();
                if ((ch == ')' && open != '(') || (ch == ']' && open != '[')) {
                    return false;             // wrong type of symbol
                }
            }
            // any other character is ignored
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String line = input.nextLine().trim();

        if (!line.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
        } else if (isBalanced(line)) {
            System.out.println("Balance");
        } else {
            System.out.println("Unbalance");
        }
        input.close();
    }
}
