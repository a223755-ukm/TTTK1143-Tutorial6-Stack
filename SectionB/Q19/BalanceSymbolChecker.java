import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class BalanceSymbolChecker {

    static String check(String line) {
        line = line.trim();

      
        if (!line.endsWith(";")) {
            return "ERROR: no END OF STRING in the expression";
        }

        Deque<Character> stack = new ArrayDeque<>();

        for (char ch : line.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);                      
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    return "Unbalance";               
                char open = stack.pop();
                boolean matches = (open == '(' && ch == ')')
                               || (open == '[' && ch == ']')
                               || (open == '{' && ch == '}');
                if (!matches) {
                    return "Unbalance";
                }
            }
            
        }

        return stack.isEmpty() ? "Balance" : "Unbalance";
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