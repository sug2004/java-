package PT.Stack.Array;

import java.util.Scanner;

public class arrMain {
    int arr[];
    int top;
    int capacity;

    // Constructor
    arrMain(int size) {
        capacity = size;
        arr = new int[capacity];
        top = -1;
    }

    // Push method
    public void push(int val) {
        if (top == capacity - 1) {
            System.out.println("Stack is full");
            return;
        }
        arr[++top] = val;
    }


    // Check if stack is empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Display stack elements
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Stack elements:");

        for (int i = top; i >= 0; i--) {
            System.out.print(arr[i]+" ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter stack size: ");
        int s = sc.nextInt();

        arrMain sa = new arrMain(s);

        System.out.println("Enter stack elements:");
        for (int i = 0; i < s; i++) {
            int n = sc.nextInt();
            sa.push(n);
        }

        // Display the stack
        sa.display();

        sc.close();
    }
}
