import java.util.Scanner;

public class largest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number of Rows : ");
        int r = sc.nextInt();
        System.out.print("Enter the Number of Cols : ");
        int c = sc.nextInt();

        int arr[][] = new int[r][c];

        for (int i = 0; i < r; i++) {

            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int max = arr[0][0];

        for (int i = 0; i < r; i++) {

            for (int j = 0; j < c; j++) {

                if (arr[i][j] > max) {
                    max = arr[i][j];
                }
            }
        }

        System.out.println("Largest Element is : " + max);
    }

}
