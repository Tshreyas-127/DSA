package LinkedList;

import java.util.Scanner;

import LinkedList.LinearLinkedList.LinkedListLinear;
import LinkedList.LinearLinkedList.LinkedListLinear.Node;

public class Stack_using_LinkedList {
	
	public class DynamicStack {


		// Node class
        public static class Node {
            int data;
            Node next;

            Node(int data) {
                this.data = data;
                this.next = null;
            }
        }

        Node tos;

        // Insert at left
        void push(int data) {
        	 Node n=new Node(data);//created node
             if(tos==null)//not assigned till now
                 tos=n;
             else
             {
                 n.next=tos;//1:   2100
                 tos=n;//2 root=3400
             }

        }

        // Delete from left
        void pop() {
        	 if(tos==null)//not assigned till now
                 System.out.print("\nStack Empty");
             else
             {
                 Node t=tos;//1
                 tos=tos.next;//2
                 System.out.println(t.data+" Poped");
             }

        }
        void peek()
        {
            if(tos==null)//not assigned till now
                System.out.print("\nStack Empty");
            else
            {
                System.out.println(tos.data+" @ Peek");
            }
        }
        boolean is_empty()
        {
            return(tos==null);
        }

        // Print list
        void print_list() {

            if(tos==null)//not assigned till now
                System.out.print("\nStack Empty");
            else {
                Node t;
                t = tos;//1
                while (t != null)//2
                {
                    System.out.print("\n|" + t.data + "|");
                    System.out.print("\n____");
                    t = t.next;
                }
            }


        }

       
		
	}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
        LinkedListLinear obj = new LinkedListLinear();

        int choice=0;
        
        do {
        	System.out.println("Linear Linked List Menu");
        	System.out.println("=================================================");
        	System.out.println("1.push");
        	System.out.println("2.Delete Left");
        	System.out.println("3.Insert Right");
        	System.out.println("4.Delete Right");
        	System.out.println("5.Print  List");
        	System.out.println("6.Search List");
        	System.out.println("7.Insert After");
        	System.out.println("8.Delete Element");
        	System.out.println("0.Exit");
        	
        	switch(choice) {
        	
        	case 1:
        		obj.insert_left(sc.nextInt());
        		break;
        	case 2:
        		obj.delete_left();
        		break;
        	case 3:
        		obj.insert_right(sc.nextInt());
        		break;
        	case 4:
        		obj.delete_right();
        		break;
        	case 5:
        		obj.print_list();
        		break;
        	case 6:
        		obj.search_list(sc.nextInt());
        		break;
        	case 7:
        		obj.insert_after(sc.nextInt(), sc.nextInt());
        		break;
        	case 8:
        		obj.delete_element(sc.nextInt());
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
