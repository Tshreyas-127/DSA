import java.util.Scanner;

public class Stack_main {

	public static void main(String[] args) {
		
		Stack_Class st = new Stack_Class();
		
//		st.create_stack(6);
//		st.push(10);
//		st.push(20);
//		st.push(30);
//		st.push(40);
//		st.push(50);
//		st.push(60);
//		
//		System.out.println(st.is_full());
//		
//		System.out.println(st.pop());
//		
//		System.out.println(st.is_empty());
//		
//		System.out.println(st.peek());
//		
//	
//		st.print_stack();
		
		Scanner sc = new Scanner(System.in);
		int choice = 0;
		System.out.println("Enter size of stack");
		int size = sc.nextInt();
		st.create_stack(size);
 		
		
 		do {
 			
 			
 			System.out.println("Stack MENU");
 			System.out.println("----------------");
 			System.out.println("1.Push");
 			System.out.println("2.Pop");
 			System.out.println("3.Peek");
 			System.out.println("4.Print");
 			System.out.println("0.Exit");
 			System.out.println();
 			choice=sc.nextInt();
 			
 			switch(choice) {
 			
	 			case 1: 
	 				if(!st.is_full()) {
	 					System.out.println("Enter Data");
	 					int data = sc.nextInt();
	 					st.push(data);
	 					System.out.println("\n"+ data + " is pusshed");
	 				}
	 				else {
	 					System.out.println("\nStack Full");
	 				}
	 				break;
	 				
	 			 case 2:
	                    if (!st.is_empty())//not empty
	                    {
	                        System.out.print("\n"+st.pop()+" is poped..");
	                    }
	                    else
	                        System.out.print("\nStack Empty");
	                    break;
	 			case 3:
                    if (!st.is_empty())//not empty
                    {
                        System.out.print("\n"+st.peek()+" is at peek");
                    }
                    else
                        System.out.print("\nStack Empty");
                    break;
                case 4:
                    if (!st.is_empty())//not empty
                    {
                        System.out.print("\nStack has:\n");
                        st.print_stack();
                    }
                    else
                        System.out.print("\nStack Empty");
                    break;
                case 0:
                    System.out.print("\n Thanks for using the code..amar.career");
                    break;
                default:
                    System.out.print("\nWrong Choice given.");
                    break;


 			}
 		}while(choice==-1);
		
		

	}

}
