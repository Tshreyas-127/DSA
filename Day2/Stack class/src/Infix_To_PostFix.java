import java.util.Stack;
import java.util.Scanner;

public class Infix_To_PostFix {

    // Function to define operator precedence
    static int precedence(char op) {
        switch(op) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
            case '^': return 3;   // highest
        }
        return -1;
    }

    // Main
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Infix Expression: ");
        String infix = sc.next();
        String postfix = "";

        Stack<Character> stack = new Stack<>();

        for (char c : infix.toCharArray()) {

            // 1️⃣ If operand → add to postfix
            if (Character.isLetterOrDigit(c)) {
                postfix += c;
            }

            // 2️⃣ If '(' → push to stack
            else if (c == '(') {
                stack.push(c);
            }

            // 3️⃣ If ')' → pop until '('
            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix += stack.pop();
                }
                stack.pop();   // remove '('
            }

            // 4️⃣ Operator
            else {
                while (!stack.isEmpty() && precedence(stack.peek()) >= precedence(c)) {
                    postfix += stack.pop();
                }
                stack.push(c);
            }
        }

        // 5️⃣ Pop remaining operators
        while (!stack.isEmpty()) {
            postfix += stack.pop();
        }

        System.out.println("Postfix Expression: " + postfix);
    }
}
