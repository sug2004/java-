package ProblemSolving.Pattern.adv;

public class l10 {

        public static void main(String[] arg) {
        int n = 5; // number of rows in Pascal's Triangle

        for (int i = 0; i < n; i++) {
            // Print leading spaces for alignment
            for (int j = 0; j < n - i; j++) {
                System.out.print(" ");
            }

            int number = 1;
            for (int j = 0; j <= i; j++) {
                System.out.print(number + " ");
                number = number * (i - j) / (j + 1);
            }

            System.out.println();
        }
    }
}