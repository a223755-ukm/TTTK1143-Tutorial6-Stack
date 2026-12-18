import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;
 
public class BalancedSymbols {
 
    static boolean isBalanced(String s) {
        Deque<Character> stack = new ArrayDeque<>();
 
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
 
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);                        // opening symbol: push
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    return false;                      // no opening symbol to match
                }
                char open = stack.pop();
                if ((ch == ')' && open != '(')
                        || (ch == ']' && open != '[')
                        || (ch == '}' && open != '{')) {
                    return false;                      // wrong type of opening symbol
                }
            }
        }
        return stack.isEmpty();                        // leftovers mean not balanced
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter a string (type quit to stop): ");
            String input = sc.nextLine().trim();
            if (input.equalsIgnoreCase("quit")) {
                break;
            }
            if (isBalanced(input)) {
                System.out.println("Balanced");
            } else {
                System.out.println("Not balanced");
            }
        }
    }
}
