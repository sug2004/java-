package DSA.Search.Binary;

public class RotatedArray {
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
        int target = 3;
        System.out.println("Pivot : " +peakElement(arr));
        System.out.println("No. of rotation : "+(peakElement(arr)+1));
        System.out.println("target "+target+" found at: "+ mountainSearch(arr,target));
    }

    static int peakElement(int[] arr) {
        int max = arr[0];
        int peakIndex = 0;  // Store the index of max element
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
                peakIndex = i;  // Update peak index
            }
        }
       if(peakIndex ==arr.length-1){
           return -1;// Return index of peak element
       }
       return peakIndex;
    }
    static int mountainSearch(int[] arr,int target){
        int end = peakElement(arr);
        int search = binarySearch(arr,target,0,end);
        if(search !=-1){
            return search;
        }
        return binarySearch(arr,target, end+1, arr.length-1);
    }
    static  int binarySearch(int[] arr,int target,int start, int end){
        while (start<=end){
            //find the middle element
            //int mid = (start+end)/2; this can might exceed the range fo int in java
            int mid = start + (end-start) /2;

            if(target < arr[mid]){
                end = mid-1;
            }
            else if (target > arr[mid]){
                start = mid+1;
            } else {
                return mid;
            }
        }
        return -1;
    }



}
