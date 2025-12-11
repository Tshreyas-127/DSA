package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Bin_to_dec {

	public static void main(String[] args) {
		Queue<Integer> obj=new LinkedList<>();
        //Is an interface which gets implemented via linked list class.
        Scanner in=new Scanner(System.in);
        String binary = in.next();
        
        for(char c: binary.toCharArray()) {
        	obj.add(c -'0');
        }	
        
        int sum =0 ;
        while(!obj.isEmpty()) {
        	int bit = obj.remove();
        	sum+=bit*Math.pow(2, obj.size());
    	}
        
        System.out.println("\nDecimal is: " +  sum);
        

	}

}
