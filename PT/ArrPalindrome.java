package PT;

import java.util.Arrays;

public class ArrPalindrome {
    static int reverse(int n){
        int rem,s=0 ;
        while(n>0){
            rem = n%10;
            s =(s*10)+rem;
            n=n/10;
        }
        return s;
    }
    static boolean palindrome(int n){
        if(n == reverse(n)){
            return true;
        }else {
            return false;
        }
    }

    public static void main(String[] args) {
        int[] arr = {11,13,22,45,121};
        Boolean[] result = new Boolean[arr.length];
        for (int i = 0; i < arr.length; i++) {
            if(palindrome(arr[i])) result[i] = true;
            else result[i] = false;
        }
        System.out.println(Arrays.toString(result));
    }
}
