package ProblemSolving.Pattern.additional;

import java.util.Scanner;

public class s1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        int n = str.length()-1;
        for(int i = n;i>=0;i--){

            for(int j =0;j<=n;j++){
                if(j==(n-i)) System.out.print(str.charAt(j));
                else if (j==i) System.out.print(str.charAt(j));
                else System.out.print(" ");
            }
            System.out.println();
        }


    }

}
