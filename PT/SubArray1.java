package PT;

import java.util.Scanner;

public class SubArray1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();
        int [] arr = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Enter the element at index "+i+":");
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the Count: ");
        int n = sc.nextInt();
        int max = 0;
        for(int i = 0;i<arr.length-n;i++){
            int s = 0;
            for(int j = i;j<i+n;j++){
                s += arr[j];
            }
            if(max<s){
                max = s;
            }
        }
        System.out.println("Maximum value: "+max);


    }
}
