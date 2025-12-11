import java.util.Scanner;

public class Two_Stacks {
	
        int arr[];
        int top1, top2, size;

        // Constructor
        Two_Stacks(int n) {
            size = n;
            arr = new int[n];
            top1 = -1;      // Stack1 starts from left
            top2 = n;       // Stack2 starts from right
        }

        // Push into Stack 1
        void push1(int x) {
            if (top1 < top2 - 1) {      // Space available
                arr[++top1] = x;
            }
            // else ignore push (overflow)
        }

        // Push into Stack 2
        void push2(int x) {
            if (top1 < top2 - 1) {
                arr[--top2] = x;
            }
            // else ignore
        }

        // Pop from Stack 1
        int pop1() {
            if (top1 == -1)
                return -1;             // Empty
            return arr[top1--];
        }

        // Pop from Stack 2
        int pop2() {
            if (top2 == size)
                return -1;             // Empty
            return arr[top2++];
        }
    
}
