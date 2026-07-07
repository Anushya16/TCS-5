import java.util.*;

public class HorizontalFlip {
    public static void main(String[] args) {
        int arr[][] = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };
        // 3 2 1    02 01 00
        // 6 5 4    12 11 10
        // 9 8 7    22 21 20
        int n = arr.length;
        for(int i=0;i<n;i++){
            for(int j=n-1;j>=0;j--){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}