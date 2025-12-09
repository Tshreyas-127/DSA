import java.util.Stack;
import java.util.Scanner;

public class Evaluation_of_Prefix {

    // Function to define operator precedence
    static int applyOp(char op,int a,int b) {
        switch(op) {
            case '+': return a+b;
            case '-': return a-b;
            case '*': return a*b;
            case '/': return a/b;
        }
        return 0;
    }

    // Main
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter prefix Expression: ");
        String prefix = sc.next();

        Stack<Integer> stack = new Stack<>();

        for (int i = prefix.length()-1;i>=0;i--) {

        	char c = prefix.charAt(i);
        	
        	
            // 1️⃣ If operand → push to stack
            if (Character.isLetterOrDigit(c)) {
                stack.push(c-'0');
            }
            
            // 2 Operator: pop from stack and perform operation
            else {
            	 	int opr1=stack.pop();
            	 	int opr2=stack.pop();
            	 	int result= applyOp(c,opr1,opr2);
            	 	stack.push(result);
            }
            
        }

        System.out.println("Result is: "+ stack.pop());
    }
}
