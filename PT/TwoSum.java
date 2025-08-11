package PT;

import java.util.Arrays;
import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter the element at index " + i + ": ");
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the target sum (n): ");
        int n = sc.nextInt();
        int add[] = new int[2];
        for (int i = 0; i < arr.length-1; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if ((arr[i]+arr[j]) == n) {
                    add[0] = i;
                    add[1] = j;
                    System.out.println(Arrays.toString(add));
                }
            }
        }

    }
}
