package ProblemSolving.Pattern.additional;

//1 2 3 4  17 18 19 20
//  5 6 7  14 15 16
//    8 9  12 13
//      10 11

public class a4doubt {
    //    public static void main(String[] args) {
//        int n = 4;
//
//        int x = 1;
//
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= (i - 1); j++) System.out.print("  ");
//            for(int j =(i-1);j<n;j++) {
//                System.out.print(x+" ");
//                x++;
//            }
////            for(int j =1;j<(i-1);j++) {
////                System.out.print(x+" ");
////                x++;
////            }
//            System.out.println();
//        }
////        for (int i = 1; i <= n; i++) {
////
////            System.out.println();
////        }
//    }
    public static void main(String[] args) {
        int rows = 4; // Number of rows in the pattern
        int num = 1;  // Starting number for the left side

        // Calculate the starting numbers for the right side
        int rightStart = (rows * (rows + 1)) / 2 + 1;

        for (int i = 0; i < rows; i++) {
            // Print leading spaces for alignment
            for (int j = 0; j < 2 * i; j++) {
                System.out.print(" ");
            }

            // Print numbers on the left side
            for (int j = 0; j < rows - i; j++) {
                System.out.print(num++ + " ");
            }

            // Print numbers on the right side
            int temp = rightStart;
            for (int j = 0; j < rows - i; j++) {
                System.out.print(temp++ + (j < rows - i - 1 ? " " : ""));
            }

            // Update the starting number for the right side
            rightStart -= rows - i - 1;

            System.out.println(); // Move to the next row
        }
    }
}
