package DSA.Array_ArrayList;

public class Max {
    public static void main(String[] args) {
        int[] arr = {1,3,23,9,18};
        System.out.println(max(arr));
        System.out.println(maxRang(arr,0,2));
    }
    static int max(int[] arr){
        int maxElem = Integer.MIN_VALUE;
        for (int num : arr){
            if (num>maxElem){
                maxElem = num;
            }
        }
        return maxElem;
    }

    static int maxRang(int[] arr,int start,int end) {
        int maxElem = Integer.MIN_VALUE;
        for (int i = start; i < end; i++) {
            if (arr[i] > maxElem) {
                maxElem = arr[i];
            }
        }
        return maxElem;
    }
}
