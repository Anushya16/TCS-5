import java.util.Scanner;

public class DiagonalMatrixOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[][] matrix = new int[n][n];

        // Read the matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        boolean diagonal = true;

        // Check all non-diagonal elements
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j && matrix[i][j] != 0) {
                    diagonal = false;
                }
            }
        }

        if (diagonal)
            System.out.println("yes");
        else
            System.out.println("no");

        sc.close();
    }
}