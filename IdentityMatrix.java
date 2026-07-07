import java.util.Scanner;

public class IdentityMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the order of matrix:");
        int m = sc.nextInt();
        int n = sc.nextInt();

        int[][] matrix = new int[m][n];

        System.out.println("Entered Matrix is:");

        // Read and print the matrix
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        boolean identity = true;

        // Identity matrix must be square
        if (m != n) {
            identity = false;
        } else {
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    if (i == j) {
                        if (matrix[i][j] != 1) {
                            identity = false;
                        }
                    } else {
                        if (matrix[i][j] != 0) {
                            identity = false;
                        }
                    }
                }
            }
        }

        if (identity)
            System.out.println("Identity matrix");
        else
            System.out.println("Not an Identity matrix");

        sc.close();
    }
}