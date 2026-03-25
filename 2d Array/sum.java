import java.util.Scanner;

public class sum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of Rows: ");
        int r = sc.nextInt();
        System.out.print("Enter number of Cols: ");
        int c = sc.nextInt();

        int arr[][] = new int[r][c];

        for (int i = 0; i < r; i++) {

            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int sum = 0;

        for (int i = 0; i < r; i++) {

            for (int j = 0; j < c; j++) {
                sum += arr[i][j];
            }
        }

        System.out.println("Sum of all elements are : " + sum);
    }

}
