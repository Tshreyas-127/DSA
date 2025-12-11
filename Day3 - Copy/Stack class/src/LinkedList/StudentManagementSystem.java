package LinkedList;

import java.util.LinkedList;
import java.util.Scanner;

class Snode{
	
	int roll,age;
	String name,gender;
	Snode next;
	Snode(int roll,String name,String Gender, int age){
		this.roll=roll;
		this.name=name;
		this.age= age;
		this.gender=gender;
		this.next=next;
		
	}
	void print_Snode()
	{
		 System.out.print("\nRoll no:"+roll+"\tName:"+name+"\tGender:"+gender+"\tAge:"+age);

	}
}

class StudentLinkedList{
	Snode root;
	
	
}
public class StudentManagementSystem {
	 public static void main(String[] args)
	    {

			LinkedList<Snode> StudentList=new LinkedList<>();
			Scanner sc = new Scanner(System.in);
		    //adding record
		
		    Snode s=new Snode(1,"abcde","male",26);
		    StudentList.add(s);
		    Snode s1=new Snode(2,"appu","male",16);
		    StudentList.add(s1);
		    Snode s2=new Snode(3,"appi","female",6);
		    StudentList.add(s2);
		    Snode s3=new Snode(4,"appa","male",56);
		    StudentList.add(s3);
		    
		    
		    //print all
		    for(Snode item: StudentList) {
		    	item.print_Snode();
		    }
		    
		    
		    //searching
		    System.out.println("\nEnter rollno to search");
		    int roll=sc.nextInt();
		    boolean flag=false;
		    
		    for(Snode item: StudentList) {
		    	System.out.println("\nFound");
		    	item.print_Snode();
		    	flag=true;
		    }
		    if(flag==false)//not found
	            System.out.print("\n"+roll+" not found");
		   
		    
	    }
		
		
		
		
	

	

}
