package LinkedList;

import java.util.Scanner;

import LinkedList.LinearLinkedList.LinkedListLinear.Node; 

public class EmployeeManagementSystem {

	public class Enode{
		
		
		int empid;
		String name;
		double sal;
		Enode next;
		
		Enode(int id, String name, double salary) {
	        this.empid = id;
	        this.name = name;
	        this.sal = sal;
	        this.next = null;
		}
	}
		
		
		Enode root;
		//Insert right Employee
		void addEmployee(int empid, String name, double sal) {
			Enode n = new Enode(empid,name,sal);
			if(root == null)
				root=n;
			else {
				Enode t = root;
				while(t.next != null) {
					t=t.next;
				}
				t.next=n;
			}
		}
		
		void displayAllEmployees()
		{
			if(root==null) {
				System.out.println("\nList Empty");
			}
			else {
				Enode t = root;
				while(t != null) {
					System.out.print("\nEmployee ID:"+t.empid+"\tName:"+t.name+"\tSalary:"+t.sal);
					t=t.next;
				}
			}
		}
		
		boolean searchEmployee(int id) {
			
			if(root==null) {
				System.out.println("\nList Empty");
			}
			else {
				Enode t = root;
				while(t != null) {
					if(t.empid == id)
						return true;
					t=t.next;
				}
			}
			return false;
		}
		
		void updateEmployee(int id, String newName, double newSalary) {
			if(root==null) {
				System.out.println("\nList Empty");
			}
			else {
				Enode t = root;
				while(t != null) {
					if(t.empid == id) {
						t.name=newName;
						t.sal=newSalary;
						System.out.println("Updated Employee: ID-"+ t.empid + "Name-"+t.name+"Salary-"+t.sal);
					}	
					t=t.next;
				}
			}
		}
		
		void deleteEmployee(int id) {
			Enode t = root, t2 = null;

			if (root == null) {
		        System.out.println("List Empty");
		    }

		    while (t != null) {

		        if (t.empid == id) {

		            // Case 1: deleting first node
		            if (t == root) {
		                root = root.next;
		            }
		            // Case 2: deleting middle or last node
		            else {
		                t2.next = t.next;
		            }

		            System.out.println("\nEmployee with ID " + id + " deleted");
		        }
		        t2 = t;
		        t = t.next;
		    }

		    System.out.println("Employee with ID " + id + " not found");
		}

		
		
		
	
	
	public static void main(String[] args) {
		
		EmployeeManagementSystem emp = new EmployeeManagementSystem();
		Scanner sc = new Scanner(System.in);
		
		int choice;
		
		do {
			
			System.out.println("   EMPLOYEE MANAGEMENT SYSTEM");
			System.out.println("===================================");
        	System.out.println("1.Insert Right");
        	System.out.println("2.Display All Employees");
        	System.out.println("3.Search Employee");
        	System.out.println("4.Update Employee");
        	System.out.println("5.Delete Employee");
        	System.out.println("0.Exit");
        	choice=sc.nextInt();
        	
        	System.out.println();
        	
        	switch(choice) {
        		
        		case 1:
        			System.out.println("Add Employee details");
        			emp.addEmployee(sc.nextInt(), sc.next(), sc.nextDouble());
        			break;
        		case 2:
        			emp.displayAllEmployees();
        			break;
        		case 3:
        			System.out.println("Enter ID of Employee to Search: ");
        			emp.searchEmployee(sc.nextInt());
        			break;
        		case 4:
        			
        			System.out.println("Enter ID of Employee to Update: ");
        			System.out.println("Enter New Name: ");
        			System.out.println("Enter Salary of New Employee: ");
        			String newname=sc.next();
        			double newsalary=sc.nextDouble();
        			emp.updateEmployee(sc.nextInt(),newname ,newsalary);
        			break;
        		case 5:
        			System.out.print("Emp ID: ");
        			emp.deleteEmployee(sc.nextInt());
        			break;
        		case 0:
            		System.out.print("\n Thanks for using the code..amar.career");
    				break;
            	default:
    				System.out.print("\nWrong Choice given.");
    				break;
        	}
        	
		}while(choice != 0);
		
	}

 
}
