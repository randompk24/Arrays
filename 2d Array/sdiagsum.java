import java.util.Scanner;

public class sdiagsum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number of Rows : ");
        int r = sc.nextInt();
        System.out.print("Enter Number of Cols : ");
        int c = sc.nextInt();

        int arr[][] = new int[r][c];

        if (r != c) {
            System.out.println("Please Enter the square matrix.");
            return;
        }

        int n = r;

        for (int i = 0; i < r; i++) {

            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int sum = 0;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (i + j == n - 1) {
                    sum += arr[i][j];
                }
            }
        }

        System.out.print("Sum of second diagonal : " + sum);

    }

}
