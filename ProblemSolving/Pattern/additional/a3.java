package ProblemSolving.Pattern.additional;

//    *       *
//   * *     * *
//  *   *   *   *
// *     * *     *
//*       *       *

public class a3 {
    public static void main(String[] args) {

        int n = 5;

        for (int i = 1; i <= n; i++) {
            for(int j = 1;j<=(n-i);j++){
                System.out.print(" ");
            }
            for (int j=1;j<=i;j++){
                if(j==1){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }

            for (int j=2;j<=i;j++){
                if(j==i){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            for(int j = 1;j<=2*(n-i)-1;j++){
                System.out.print(" ");
            }
            for (int j=1;j<=i;j++){
                if(j==1){
                    if(i!=n){
                        System.out.print("*");
                    }
                }
                else {
                    System.out.print(" ");
                }
            }
            for (int j=2;j<=i;j++){
                if(j==i){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }

    }
}
