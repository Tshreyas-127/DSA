import java.util.Scanner;
import java.util.Stack;

public class String_Reversal {

	public static void main(String[] args) {
		
		Stack<Character> obj = new Stack<>();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Word");
		 String word = sc.next();
	        String rword = "";
	        //use loop to at one character at a time in stack
	      
	        for(int i=0;i<word.length();i++) {
	        	obj.push(word.charAt(i));
	        }
	        
	        
	        //till stack not empty pop and copy poped to rword  '+'
	        while(!obj.isEmpty()) {
	        	rword = rword+obj.pop();
	        }
	        
	        System.out.println("Reverse String is "+ rword);
	}

}
