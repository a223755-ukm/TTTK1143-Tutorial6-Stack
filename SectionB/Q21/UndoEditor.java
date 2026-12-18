import java.util.Stack;

public class UndoEditor {
    private Stack<String> textStack;   // words currently in the editor
    private Stack<String> undoStack;   // words removed by undo

    public UndoEditor() {
        textStack = new Stack<>();
        undoStack = new Stack<>();
    }

    // simulate typing a word
    public void addText(String word) {
        textStack.push(word);
    }

    // remove the last typed word; returns it, or null if there is nothing to undo
    public String undo() {
        if (textStack.isEmpty()) {
            return null;
        }
        String removed = textStack.pop();
        undoStack.push(removed);
        return removed;
    }

    public void displayUndoHistory() {
        System.out.println("Undo history:");
        System.out.println(String.join(" ", undoStack)); // oldest undo first
    }

    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        System.out.println(String.join(" ", textStack)); // first word first
    }
}