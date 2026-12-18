import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class InfixPostfixConverter {

    static int precedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
            default:
                return 0;
        }
    }

    static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/' || c == '^';
    }

    static void append(StringBuilder out, String token) {
        if (out.length() > 0) {
            out.append(" ");
        }
        out.append(token);
    }

    static String toPostfix(String expr) {
        expr = expr.replace('\u2013', '-').replace('\u2212', '-')
                   .replace('\u00d7', '*').replace('\u00f7', '/');

        Deque<Character> stack = new ArrayDeque<>();
        StringBuilder out = new StringBuilder();      
        int i = 0;

        while (i < expr.length()) {
            char c = expr.charAt(i);

            if (Character.isWhitespace(c)) {
                i++;
            } else if (Character.isLetterOrDigit(c)) {
                
                int j = i;
                while (j < expr.length() && Character.isLetterOrDigit(expr.charAt(j))) {
                    j++;
                }
                append(out, expr.substring(i, j));
                i = j;
            } else if (c == '(') {
                stack.push(c);
                i++;
            } else if (c == ')') {
    
                while (!stack.isEmpty() && stack.peek() != '(') {
                    append(out, String.valueOf(stack.pop()));
                }
                if (!stack.isEmpty()) {
                    stack.pop(); 
                }
                i++;
            } else if (isOperator(c)) {
            
                while (!stack.isEmpty() && stack.peek() != '('
                        && (precedence(stack.peek()) > precedence(c)
                            || (precedence(stack.peek()) == precedence(c) && c != '^'))) {
                    append(out, String.valueOf(stack.pop()));
                }
                stack.push(c);
                i++;
            } else {
                i++; 
            }
        }

        while (!stack.isEmpty()) {
            char top = stack.pop();
            if (top != '(') {
                append(out, String.valueOf(top));
            }
        }
        return out.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in, "UTF-8");
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            System.out.println(toPostfix(line));
        }
    }
}