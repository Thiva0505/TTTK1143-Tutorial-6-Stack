// Tutorial 6, Question 21: My Undo Editor (UndoEditor class and main program)
import java.util.Scanner;
import java.util.Stack;

class UndoEditor {

    private Stack<String> textStack;   // current words in the editor
    private Stack<String> undoStack;   // words removed by undo

    public UndoEditor() {
        textStack = new Stack<>();
        undoStack = new Stack<>();
    }

    public void addText(String word) {
        textStack.push(word);
    }

    // Moves the last word from textStack to undoStack and returns it.
    // Returns null if there is no word to undo.
    public String undo() {
        if (textStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return null;
        }
        String removed = textStack.pop();
        undoStack.push(removed);
        return removed;
    }

    // Shows the undone words, from the first undo to the latest
    public void displayUndoHistory() {
        System.out.println("Undo history:");
        System.out.println(String.join(" ", undoStack));
    }

    // Shows the remaining words in the order they were typed
    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        System.out.println(String.join(" ", textStack));
    }
}

// Main program
public class Q21_MyUndoEditor {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();

        while (input.hasNext()) {
            String word = input.next();

            if (word.equals("EXIT")) {
                break;
            } else if (word.equalsIgnoreCase("UNDO")) {
                editor.undo();
            } else {
                editor.addText(word);
            }
        }

        editor.displayFinalSentence();
        editor.displayUndoHistory();
        input.close();
    }
}
