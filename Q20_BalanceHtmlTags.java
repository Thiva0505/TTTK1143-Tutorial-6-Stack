// Tutorial 6, Question 20: Balance HTML Tags
import java.util.Scanner;
import java.util.Stack;

public class Q20_BalanceHtmlTags {

    static boolean isOpeningTag(String word) {
        return word.equals("<p>") || word.equals("<b>")
            || word.equals("<i>") || word.equals("<u>");
    }

    static boolean isClosingTag(String word) {
        return word.equals("</p>") || word.equals("</b>")
            || word.equals("</i>") || word.equals("</u>");
    }

    static boolean isBalanced(String html) {
        Stack<String> stack = new Stack<>();

        // Make sure every tag is separated from the text around it
        html = html.toLowerCase().replace("<", " <").replace(">", "> ");

        for (String word : html.trim().split("\\s+")) {
            if (isOpeningTag(word)) {
                stack.push(word);
            } else if (isClosingTag(word)) {
                // "</p>" must match "<p>": remove the slash to compare
                String expected = word.replace("/", "");
                if (stack.isEmpty() || !stack.pop().equals(expected)) {
                    return false;
                }
            }
            // normal words are ignored
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        if (isBalanced(input.nextLine())) {
            System.out.println("Balance");
        } else {
            System.out.println("Not balance");
        }
        input.close();
    }
}
