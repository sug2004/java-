package DSA.Search.Binary;

// Ceiling Problem : Find the number in a array that is either equal to or greater than the target element
// Floor problem : Find the number in a array that is either equal to or grater smaller than the target element

public class CeilingAndFlooring {
    public static void main(String[] args) {
        int[] arr = {2,3,5,9,14,16,18};
        int target = 15;
        int Ceiling = findCeiling(arr,target);

        int Flooring = findFloor(arr,target);
        System.out.println("Ceiling - index :"+Ceiling+" Elements is: "+arr[Ceiling]);
        System.out.println("Flooring - index :"+Flooring+" Elements is: "+arr[Flooring]);
    }
    static int findCeiling(int[] arr,int target){
        int start = 0;
        int end = arr.length - 1;

        if(arr[arr.length-1] < target){
            return -1;
        }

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
        return start;
    }

    static int findFloor(int[] arr,int target){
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
        return end % arr.length;
    }
}
