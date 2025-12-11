package LinkedList;

import java.util.Scanner;

import LinkedList.LinearLinkedList.LinkedListLinear;
import LinkedList.LinearLinkedList.LinkedListLinear.Node;

public class CircularLinkedList {
	
	  // Node class
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node root,last;

    // Insert at left
    void insert_left(int data) {
        Node n = new Node(data);
        if(root==null) {
        	root=last=n;
        	last.next=root;
        }
        else {
        n.next = root;
        root = n;
        last.next = root;
        }
    }

    // Delete from left
    void delete_left() {
        if (root == null)
            System.out.println("List Empty");
        else {
        		Node t = root;
        		if(root==last) {
        			root=last=null;
        		}
        		else {
	        		root = root.next;
	            	last.next=root;
	            	System.out.println(t.data + " Deleted");
        		}
        }
    }

    // Insert at right
    void insert_right(int data) {
        Node n = new Node(data);

        if (root == null) {
            root =last= n;
            last.next = root;
            
        }
        else {
        	last.next =n;
        	last =n;
        	last.next = root;
        }
    }

    // Delete from right
    void delete_right() {
        if (root == null) {
            System.out.println("List Empty");
            return;
        }
        else {
	        Node t,t2;
	        	t=t2=root;
	
	        while (t.next != root) {
	            t2 = t;
	            t = t.next;
	        }
	
	        if (root==last) {
	            root =last= null;   // Only one element//manual deletion
	        } else {
	        	last = t2;
	            last.next = root ;
	       
	        }
	        
	        System.out.println(t.data + " Deleted");
        }
    }

    // Print list
    void print_list() {
        if (root == null) {
            System.out.println("List Empty");
            return;
        }
        else {
        Node t = root;
        do {
        	System.out.print("|" + t.data + "| -> ");
        	t = t.next;
        	System.out.println("NULL");
        }while (t != root);
        }
    }

 


// MAIN FUNCTION
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
    CircularLinkedList list = new CircularLinkedList();
    int ch;
    do {
        System.out.println("\n\n===== LINKED LIST OPS =====");
        System.out.println("1. Insert Left");
        System.out.println("2. Delete Left");
        System.out.println("3. Insert Right");
        System.out.println("4. Delete Right");
        System.out.println("5. Print List");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
        ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.print("Enter element: ");
                list.insert_left(sc.nextInt());
                break;

            case 2:
                list.delete_left();
                break;

            case 3:
                System.out.print("Enter element: ");
                list.insert_right(sc.nextInt());
                break;

            case 4:
                list.delete_right();
                break;

            case 5:
                list.print_list();
                break;
            case 0:
                System.out.println("Mission terminated. Exiting… ✨");
                break;

            default:
                System.out.println("Invalid choice, boss.");
        }
    } while (ch != 0);
}

}
