import java.util.Scanner;

public class rotate90 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Rows : ");
        int r = sc.nextInt();
        System.out.print("Enter Number of Cols : ");
        int c = sc.nextInt();

        int arr[][] = new int[r][c];

        for (int i = 0; i < r; i++) {

            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int tp[][] = new int[c][r];

        for (int j = 0; j < c; j++) {
            for (int i = 0; i < r; i++) {
                tp[j][i] = arr[i][j];
            }
        }

        // for (int i = 0; i < r; i++) {
        // for (int j = 0; j < c; j++) {
        // System.out.print(transpose[i][j] + " ");
        // }
        // System.out.println();
        // }

        for (int i = 0; i < r; i++) {

            int k = c - 1;
            for (int l = 0; l < k; l++, k--) {
                int temp = tp[i][l];
                tp[i][l] = tp[i][k];
                tp[i][k] = temp;
            }
        }

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(tp[i][j] + " ");
            }
            System.out.println();
        }

    }

}
