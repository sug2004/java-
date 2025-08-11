package PT;

import java.util.Scanner;

public class dIndex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();
        int [] arr = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter the element at index "+i+":");
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the index: ");
        int target = sc.nextInt();
        System.out.print("Enter the element: ");
        int element = sc.nextInt();

        for (int i = 0; i < size; i++) {
            if(i > target )
            {
                for (int j = target; j < size; j++) {
                    System.out.print(arr[j]+" ");
                }
                size = size+1;
                break;
            } else if ((i<target) ) {
                System.out.print(arr[i]+" ");
            }
            else {
                System.out.print(element+" ");
            }
        }
        System.out.print("\nSize of the array: "+size);
    }
}
