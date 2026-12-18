import java.util.Scanner;
import java.util.Stack;
 
public class ReverseString {
 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string to reverse: ");
        String input = scanner.nextLine();
 
        // create a stack to hold the characters
        Stack<Character> stack = new Stack<>();
 
        // push each character of the string onto the stack
        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }
 
        // pop the characters off to get the reversed string
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }
 
        System.out.println("Reversed string: " + reversed.toString());
    }
}
