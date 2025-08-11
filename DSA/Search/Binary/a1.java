package DSA.Search.Binary;

import java.util.Arrays;

public class a1 {
    public static void main(String[] args) {
        // Array should be sorted
        int[] arr = {5, 7, 7, 8, 8, 10};
        int target = 8;
        System.out.println(Arrays.toString(findFirstAndLastPosition(arr, target)));
    }

    // Function to return the first and last index of the target
    static int[] findFirstAndLastPosition(int[] arr, int target) {
        int[] result = {-1, -1};

        // Find first occurrence
        result[0] = binarySearch(arr, target, true);
        // Find last occurrence
        result[1] = binarySearch(arr, target, false);

        return result;
    }

    // Modified binary search to find first or last occurrence
    static int binarySearch(int[] arr, int target, boolean findFirst) {
        int start = 0;
        int end = arr.length - 1;
        int index = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                index = mid; // Potential answer found
                if (findFirst) {
                    end = mid - 1; // Move left to find the first occurrence
                } else {
                    start = mid + 1; // Move right to find the last occurrence
                }
            }
        }
        return index;
    }
}
