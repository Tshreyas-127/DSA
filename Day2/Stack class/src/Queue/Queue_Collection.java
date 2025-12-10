package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Queue_Collection {

	public static void main(String[] args) {
		Queue<Integer> obj=new LinkedList<>();
        //Is an interface which gets implemented via linked list class.
        Scanner in=new Scanner(System.in);
        String binary = in.next();
        int size = binary.length();
//        int sum
        
        int choice=0;
        do
        {
            System.out.print("\nQueue Menu");
            System.out.print("\n----------");
            System.out.print("\n1.Enqueue");
            System.out.print("\n2.Dequeue");
            System.out.print("\n3.Print");
            System.out.print("\n0.Exit");
            System.out.print("\n:");
            choice=in.nextInt();
            switch (choice) {
                case 1:
                    for(char c: binary.toCharArray()) {
                    	int a = c -'0';
                    	obj.add(a);
                    }	
                	System.out.print("\nData enqueued");
                        break;
                case 2:
                    if (!obj.isEmpty())
                    {
                    	int bit, sum=0;
                    	while(!obj.isEmpty()) {
	                    	bit = obj.remove();
	                    	sum+=bit*Math.pow(2, size-1);
                    	}
                    }
                    else
                        System.out.print("\nQueue Empty");
                    break;
                case 3:
                    if (!obj.isEmpty())//not empty
                    {
                        System.out.print("\nQueue has:\n");
                        
                    }
                    else
                        System.out.print("\nQueue Empty");
                    break;
                case 0:
                    System.out.print("\n Thanks for using the code..amar.career");
                    break;
                default:
                    System.out.print("\nWrong Choice given.");
                    break;

            }
        }while(choice!=0);
    }

}
