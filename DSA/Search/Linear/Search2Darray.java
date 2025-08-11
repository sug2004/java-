package DSA.Search.Linear;

import java.util.Arrays;

public class Search2Darray {

    public static void main(String[] args) {
        int[][] arr  = {
                {23,4,1},
                {18,12,3,9},
                {78,99,34,56},
                {18,12}
        };
        int target = 34;

        int[] ans = search(arr,target);
        System.out.println(Arrays.toString(ans));

        System.out.println("Max Value of the arr");
        System.out.println(maxval(arr));
    }

    static int[] search(int[][]arr, int target){
        for (int row = 0; row < arr.length ;row++){
            for(int col = 0;col < arr[row].length; col++){
                if (target == arr[row][col]){
                    return new int[]{row, col};
                }
            }
        }
        return new int[]{-1};
    }

    static int maxval(int[][] arr){
        int max = Integer.MIN_VALUE;
        for(int[] row : arr){
            for (int col : row){
                if(col>max){
                    max = col;
                }
            }
        }
        return max;
    }
}
