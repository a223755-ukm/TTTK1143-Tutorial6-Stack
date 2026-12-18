import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class PostfixMachine {

    static String evaluate(String line) {
        line = line.trim();

        if (!line.endsWith(";")) {
            return "ERROR: no END OF STRING in the expression";
        }

        String body = line.substring(0, line.length() - 1).trim();
        String[] tokens = body.split("\\s+");

        Deque<Integer> stack = new ArrayDeque<>();

        try {
            for (String token : tokens) {
                if (token.equals("+") || token.equals("-")
                        || token.equals("*") || token.equals("/")) {
                    int operand2 = stack.pop(); 
                    int operand1 = stack.pop(); 
                    switch (token) {
                        case "+": stack.push(operand1 + operand2); break;
                        case "-": stack.push(operand1 - operand2); break;
                        case "*": stack.push(operand1 * operand2); break;
                        default:  stack.push(operand1 / operand2); break;
                    }
                } else {
                    stack.push(Integer.parseInt(token)); 
                }
            }
            return String.valueOf(stack.pop());
        } catch (Exception e) {
            return "ERROR: invalid expression";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.trim().isEmpty()) {
                continue;
            }
            System.out.println(evaluate(line));
        }
    }
}