import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][n];

        // Reading the 2D array
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // Summing the corner elements
        int sum = 0;
        if (n > 0) {
            sum += arr[0][0]; // Top-left corner
            sum += arr[0][n - 1]; // Top-right corner
            sum += arr[n - 1][0]; // Bottom-left corner
            sum += arr[n - 1][n - 1]; // Bottom-right corner
        }

        System.out.println(sum);
    }
}
