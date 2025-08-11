package PT;

import java.util.Scanner;

public class SubArray2 {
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
        sc.close();

        int count = 0;

        // Iterate through each starting point
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;

            // Check subarrays starting from i
            for (int j = i; j < arr.length; j++) {
                sum += arr[j];  // Add current element

                if (sum == n) {  // If subarray sum matches n
                    count++;

                }
            }
        }

        System.out.println("Number of subarrays with sum equal to " + count);
    }
}
