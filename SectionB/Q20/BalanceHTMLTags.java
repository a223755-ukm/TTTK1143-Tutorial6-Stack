import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class BalanceHTMLTags {

    static String check(String line) {
        Deque<String> stack = new ArrayDeque<>();
        int i = 0;

        while (i < line.length()) {
            if (line.charAt(i) == '<') {
                int end = line.indexOf('>', i);
                if (end == -1) {
                    return "Not balance";            
                }
                String tag = line.substring(i + 1, end).trim().toLowerCase();

                if (tag.startsWith("/")) {
                    // closing tag: must match the tag on top of the stack
                    String name = tag.substring(1).trim();
                    if (stack.isEmpty() || !stack.pop().equals(name)) {
                        return "Not balance";
                    }
                } else if (tag.equals("p") || tag.equals("b")
                        || tag.equals("i") || tag.equals("u")) {
                    stack.push(tag);                  
                }
                i = end + 1;
            } else {
                i++;                                 
            }
        }

        return stack.isEmpty() ? "Balance" : "Not balance";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }
            System.out.println(check(line));
        }
    }
}