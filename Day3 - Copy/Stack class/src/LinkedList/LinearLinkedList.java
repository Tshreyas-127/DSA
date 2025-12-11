package LinkedList;

import java.util.Scanner;

public class LinearLinkedList {

    // STATIC Linked List class (so main can access it directly)
    public static class LinkedListLinear {

        // Node class
        public static class Node {
            int data;
            Node next;

            Node(int data) {
                this.data = data;
                this.next = null;
            }
        }

        Node root;

        // Insert at left
        void insert_left(int data) {
            Node n = new Node(data);
            n.next = root;
            root = n;
        }

        // Delete from left
        void delete_left() {
            if (root == null)
                System.out.println("List Empty");
            else {
                Node t = root;
                root = root.next;
                System.out.println(t.data + " Deleted");
            }
        }

        // Insert at right
        void insert_right(int data) {
            Node n = new Node(data);

            if (root == null) {
                root = n;
                return;
            }

            Node t = root;
            while (t.next != null) {
                t = t.next;
            }
            t.next = n;      // Correct placement
        }

        // Delete from right
        void delete_right() {
            if (root == null) {
                System.out.println("List Empty");
                return;
            }

            Node t = root, t2 = null;

            while (t.next != null) {
                t2 = t;
                t = t.next;
            }

            if (t == root) {
                root = null;   // Only one element
            } else {
                t2.next = null;
            }

            System.out.println(t.data + " Deleted");
        }

        // Print list
        void print_list() {
            if (root == null) {
                System.out.println("List Empty");
                return;
            }

            Node t = root;
            while (t != null) {
                System.out.print("|" + t.data + "| -> ");
                t = t.next;
            }
            System.out.println("NULL");
        }

        // Search
        boolean search_list(int key) {
            Node t = root;
            while (t != null) {
                if (t.data == key)
                    return true;
                t = t.next;
            }
            return false;
        }

        // Insert after a reference value
        void insert_after(int ref, int new_element) {
            if (root == null) {
                System.out.println("List Empty");
                return;
            }

            Node t = root;
            while (t != null) {
                if (t.data == ref) {
                    Node n = new Node(new_element);
                    n.next = t.next;
                    t.next = n;
                    System.out.println("Inserted " + new_element + " after " + ref);
                    return;
                }
                t = t.next;
            }

            System.out.println("Reference " + ref + " not found");
        }

        // Delete a specific element
        void delete_element(int element) {
            if (root == null) {
                System.out.println("List Empty");
                return;
            }

            Node t = root, t2 = null;

            while (t != null) {
                if (t.data == element) {
                    if (t == root)
                        root = root.next;
                    else
                        t2.next = t.next;

                    System.out.println(element + " Deleted");
                    return;
                }

                t2 = t;
                t = t.next;
            }

            System.out.println("Element " + element + " not found");
        }
    }


    // MAIN FUNCTION
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedListLinear obj = new LinkedListLinear();

        int choice=0;
        
        do {
        	System.out.println("Linear Linked List Menu");
        	System.out.println("=================================================");
        	System.out.println("1.Insert Left");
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
