package DSA.Search.Binary;

public class searchRange_34 {
    public static void main(String[] args) {
        int[] arr = {5,7,7,8,8,10};
        int target = 8;
        System.out.println();
    }

    public int[] searchRange(int[] arr, int target){
        int[] result = {-1,-1};
        int start = search(arr, target, true);
        int end = search(arr, target, false);

        result[0] = start;
        result[1] = end;

        return result;
    }
    public int search(int[] arr, int target, boolean firstOccurnce){

        int ans = -1;
        int start = 0;
        int end = arr.length -1;
        while(start<end){
            int mid = start + (end-start)/2 ;
            if(target < mid){
                end = mid -1;
            } else if (target > mid) {
                start = mid + 1;
            }
            else{
                // potential ans found
                ans = mid;
                if(firstOccurnce){
                    end = mid -1;
                }
                else{
                    start = mid +1;
                }
            }
        }
        return ans;
    }


}
