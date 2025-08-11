package DSA.Search.Binary;

public class SearchInMountain {
    public static void main(String[] args){
        int arr[] = {1,2,3,1};
        System.out.println( "peak position of the array is: "+peakElement(arr));

        // find in a mountain
        int target = 2;
        System.out.println("target "+target+" found at: "+ mountainSearch(arr,target));

    }

    static int peakElement(int[] arr){
        int start = 0;
        int end = arr.length-1;
        while(start<end){
            int mid = start+(end-start)/2;
            if(arr[mid]>arr[mid+1]){
                end = mid;
            }
            else{
                start = mid+1;
            }
        }
        return start;
    }

    static int mountainSearch(int[] arr,int target){
        int end = peakElement(arr);
        int search = OrderAgnostics(arr,target,0,end);
        if(search !=-1){
            return search;
        }
        return OrderAgnostics(arr,target, end+1, arr.length-1);
    }
    static  int OrderAgnostics(int[] arr,int target, int start, int end){

        //find if the array is sorted in asce or decend order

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
