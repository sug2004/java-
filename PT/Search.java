package PT;

import java.util.*;

public class Search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {3,23,12,21,4};
        System.out.println("Enter Target:");
        int target = sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == target) {
                System.out.println(target + " Found");
                break;
            }
        }
    }
}
