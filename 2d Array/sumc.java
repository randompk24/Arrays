import java.util.Scanner;

public class sumc {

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

        for (int j = 0; j < c; j++) {

            int sum = 0;
            for (int i = 0; i < r; i++) {
                sum += arr[i][j];
            }

            System.out.println("Sum of all elements of column " + j + " is : " + sum);
        }
    }

}
