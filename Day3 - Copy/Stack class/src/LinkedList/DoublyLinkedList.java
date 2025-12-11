package LinkedList;

import java.util.Scanner;

import LinkedList.LinearLinkedList.LinkedListLinear;

public class DoublyLinkedList {

    Dnode root;

    // Insert at left
    void insert_left(int data) {
        Dnode n = new Dnode(data);
        if (root == null) {
            root = n;
        } else {
            n.right = root;
            root.left = n;
            root = n;
        }
    }


    // Delete from left
    void delete_left() {
        if (root == null)
            System.out.println("List Empty");
        else {
            Dnode t = root;
            if (root.right == null) {
                root = null;
            } else {
                root = root.right;
                root.left = null;
            }

         
            System.out.println(t.data + " Deleted");
        }
    }

    // Insert at right
    void insert_right(int data) {
        Dnode n = new Dnode(data);

        if (root == null) {
            root = n;
            return;
        }

        Dnode t = root;
        while (t.right != null) {
            t = t.right;
        }
        t.right = n;
        n.left = t;
    }

    // Delete from right
    void delete_right() {
        if (root == null) {
            System.out.println("List Empty");
            return;
        }

        Dnode t = root, t2 = null;

        while (t.right != null) {
            t2 = t;
            t = t.right;
            		
        }

        if (t == root) {
            root = null;   // Only one element
        } else {
            t2.right = null;
        }

        System.out.println(t.data + " Deleted");
    }

    // Print list
    void print_list() {
        if (root == null) {
            System.out.println("List Empty");
        }
        else {
	        Dnode t = root;
	        while (t != null) {
	            System.out.print("|" + t.data + "| -> ");
	            t = t.right;
	        }
        }
    }
    void print_reverse_list() {
    	if (root == null) {
    		System.out.println("List Empty");
    	}
    	else {
    		Dnode t = root;
    		while(t.right != null) {
    			t=t.right;
    		}
    		while (t != null) {
    			System.out.print("|" + t.data + "| -> ");
    			t = t.left;
    		}
    	}
    }

  



// MAIN FUNCTION
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    DoublyLinkedList obj = new DoublyLinkedList();

    
    int choice;
    
    do {
    	System.out.println("Doubly Linked List Menu");
    	System.out.println("=================================================");
    	System.out.println("1.Insert Left");
    	System.out.println("2.Delete Left");
    	System.out.println("3.Insert Right");
    	System.out.println("4.Delete Right");
    	System.out.println("5.Print  List");
    	System.out.println("6.Print Reverse List");
    	System.out.println("0.Exit");
    	
    	System.out.print("Enter Choice: ");
        choice = sc.nextInt();   // <-- THIS FIXES THE LOOP !!
    	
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
    		obj.print_reverse_list();
    		break;
    	case 0:
    		System.out.print("\n Thanks for using the code..amar.career");
			break;
    	default:
			System.out.print("\nWrong Choice given.");
			break;
    	}
    	
    }while(choice!=0);
    
    sc.close();
    
    
}
}



