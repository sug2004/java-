package DSA.Search.Binary;

public class FindTargetInInfiniteArray {
    public static void main(String[] args) {
        int arr[] = {3,5,7,9,10,90,100,130,140,160,170};
        int target = 10;
        System.out.println(FinDResult(arr,target));
    }

    static int FinDResult(int[] arr, int target){
        //first find the range of the array in the infinite length
        // first let the range start with 2 and exponentially increase the range
        int start  = 0;
        int end = 1;

        //condition for the finding the range will be until the end will be greater than target.

        while(target > arr[end]){
            int newStart = end +1;
            end = end + (end - start +1) *2;
            start = newStart;
        }
        return binarySearch(arr,target,start,end);
    }

    static  int binarySearch(int[] arr,int target, int start, int end){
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
