package DSA.Search.Linear;

public class main {
    public static void main(String[] args) {

        int[] nums = {23, 45, 1, 2, 8, 19, -3, 16, -11, 28};
        int target = 199;

        int result = linearSearch(nums,target);
        System.out.println(result);

    }

    //search in the array : return the index if item found
    //otherwise: return -1

    static int linearSearch(int[] arr, int target){
        if (arr.length == 0){
            return -1;
        }
        // run a for loop
        for (int i = 0; i < arr.length; i++) {
            // check for the target in every index
            int element = arr[i];
            if (element == target){
                return i;
            }
        }
        // if the target is not found then return -1
        return -1;
    }
}
