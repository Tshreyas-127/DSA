package Queue;

import java.util.Scanner;

public class CircularQueueMain {

	public static void main(String[] args) {
		
		
		Circular_Queue obj = new Circular_Queue();
		
		Scanner sc = new Scanner(System.in);
		int choice = 0;
		System.out.println("Enter size of Circular Queue");
		int size = sc.nextInt();
		obj.create_CircQueue(size); 
 		
		
 		do {
 			
 			
 			System.out.println("Circular Queue MENU");
 			System.out.println("----------------");
 			System.out.println("1.Enqueue");
 			System.out.println("2.Dequeue");
 			System.out.println("3.Print");
 			System.out.println("0.Exit");
 			System.out.println();
 			choice=sc.nextInt();
 			
 			switch (choice) {
			case 1:
				if (!obj.is_full())// not full
				{
					System.out.print("\nEnter Data:");
					int data = sc.nextInt();
					obj.enqueue(data);
					System.out.print("\n" + data + " added");
				} else
					System.out.print("\nqueue Full");
				break;
			case 2:
				if (!obj.is_empty())// not empty
				{
					System.out.print("\n" + obj.dequeue() + " is poped..");
				} else
					System.out.print("\nqueue Empty");
				break;

			case 3:
				if (!obj.is_empty())// not empty
				{
					System.out.print("\nqueue has:\n");
					obj.print_circular_queue();
				} else
					System.out.print("\nqueue Empty");
				break;
			case 0:
				System.out.print("\n Thanks for using the code..amar.career");
				break;
			default:
				System.out.print("\nWrong Choice given.");
				break;

			}
		} while (choice == 0);
	}
}