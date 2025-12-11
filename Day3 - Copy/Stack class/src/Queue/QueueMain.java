package Queue;

import java.util.Scanner;

public class QueueMain {

    public static void main(String[] args) {

        Queue_Class queue = new Queue_Class();
        Scanner sc = new Scanner(System.in);

        int choice;

        System.out.println("Enter size of Queue:");
        int size = sc.nextInt();
        queue.create_Queue(size);

        do {
            System.out.println("\n--- QUEUE MENU ---");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Print Queue");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    if (!queue.is_full()) {
                        System.out.print("Enter data: ");
                        int data = sc.nextInt();
                        queue.enqueue(data);
                        System.out.println(data + " is enqueued.");
                    } else {
                        System.out.println("Queue Full!");
                    }
                    break;

                case 2:
                    if (!queue.is_empty()) {
                        int removed = queue.dequeue();
                        System.out.println(removed + " is dequeued.");
                    } else {
                        System.out.println("Queue Empty!");
                    }
                    break;

                case 3:
                    if (!queue.is_empty()) {
                        System.out.println("Queue elements:");
                        queue.print_queue();
                    } else {
                        System.out.println("Queue Empty!");
                    }
                    break;

                case 0:
                    System.out.println("Thank you for using the Queue program.");
                    break;

                default:
                    System.out.println("Invalid choice.");
                    break;
            }

        } while (choice != 0);
    }
}
