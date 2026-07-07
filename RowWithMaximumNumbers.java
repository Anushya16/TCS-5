import java.util.Scanner;

public class RowWithMaximumNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        int maxCount = -1;
        int rowIndex = 0;

        for (int i = 0; i < r; i++) {
            int count = 0;
            for (int j = 0; j < c; j++) {
                int num = sc.nextInt();
                if (num == 1) {
                    count++;
                }
            }

            if (count > maxCount) {
                maxCount = count;
                rowIndex = i;
            }
        }

        System.out.println(rowIndex);

        sc.close();
    }
}