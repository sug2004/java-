package DSA.Search.Binary.D2Array;

import java.util.Arrays;

public class search {
    public static void main(String[] args) {
        int [][] arr = {{10,20,30,40},{15,25,35,45},{28,29,37,49},{33,34,38,50}};
        int target = 37;
        System.out.println(Arrays.toString(position(arr,target)));

        int[][] arr1 = {
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}
        };
        int newTarget = 12;
        System.out.println(Arrays.toString(SortedMatrix(arr1,newTarget)));
    }
    static int[] position(int[][] arr, int target){
        int r = 0;
        int c = arr.length-1;
        while (r<arr.length && c>=0){
            if(arr[r][c] == target) return new int[]{r,c};
            else if (arr[r][c] < target) {
                r++;
            }
            else c--;
        }
        return new int[]{-1,-1};
    } 
    static int[] SortedMatrix(int[][] arr, int target){
        int r = 0;
        int c = arr.length-1;
        while (r<arr.length && c>=0){
            if(arr[r][c] == target) return new int[]{r,c};
            else if (arr[r][c] < target) {
                c--;
            }
            else r++;
        }
        return new int[]{-1,-1};
    }
}
