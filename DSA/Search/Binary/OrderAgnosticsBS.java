package DSA.Search.Binary;

import java.util.Arrays;

public class OrderAgnosticsBS {
    public static void main(String[] args) {
        int[] arr = {89,45,22,18,16,15,4,3,2,0,-4,-12,-18};
        int target = 15;
        System.out.println(OrderAgnostics(arr,target));
    }

    static  int OrderAgnostics(int[] arr,int target){
        int start = 0;
        int end = arr.length - 1;

        //find if the array is sorted in asce or decend order

//        boolean isAsc;
//        if (arr[start]<arr[end]){
//            isAsc = true;
//        }else {
//            isAsc = false;
//        }

        boolean isAsc = arr[start] < arr[end];


        while (start<=end){
            //find the middle element
            //int mid = (start+end)/2; this can might exceed the range fo int in java
            int mid = start + (end-start) /2;

            if(target == arr[mid]){
                return mid;
            }

            if (isAsc){
                if(target < arr[mid]){
                end = mid-1;
                }
                else{
                    start = mid+1;
                }
            }
            else {
                if(target > arr[mid]){
                    end = mid-1;
                }
                else{
                    start = mid+1;
                }
            }
        }
        return -1;
    }
}
