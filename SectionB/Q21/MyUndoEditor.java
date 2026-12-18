import java.util.Scanner;

public class MyUndoEditor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();

        while (sc.hasNextLine()) {
            String word = sc.nextLine().trim();
            if (word.isEmpty()) {
                continue;
            }
            if (word.equals("EXIT")) {
                break;
            }
            if (word.equalsIgnoreCase("undo")) {
                if (editor.undo() == null) {
                    System.out.println("Nothing to undo.");
                }
            } else {
                editor.addText(word);
            }
        }

        editor.displayFinalSentence();
        editor.displayUndoHistory();
    }
}