package DSA.Search.Binary;

import java.util.Arrays;
import java.util.Scanner;

public class SplitArrayLargestSum {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int k = sc.nextInt();
//        int[] arr1 = new int[n]
//        for (int i = 0; i < n; i++) {
//            arr1[i] = sc.nextInt();
//        }
        int arr[] = {7,2,5,8,10};
        int m = 2;
        System.out.println(splitArray(arr,m));
    }
    static int splitArray(int[] arr, int m){
        int start = 0;
        int end = 0;
        for (int i = 0; i < arr.length; i++) {
            start = Math.max(start,arr[i]);
            end += arr[i];
        }

        while(start<end){
            int mid = start+(end-start)/2;
            int sum = 0;
            int pieces = 1;
            for(int num: arr){
                if((sum + num) > mid){
                    sum = num;
                    pieces++;
                }
                else {
                    sum += num;
                }
            }

            if(pieces>m){
                start = mid+1;
            }else{
                end = mid;
            }
        }

        return end;
    }
}
