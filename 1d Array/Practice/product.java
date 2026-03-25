import java.util.Scanner;

public class product {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array Length : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        int product[] = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {

            int m = i;
            int pl = 1;
            int pr = 1;

            for (int j = 0; j < m; j++) {
                pl *= arr[j];
            }

            for (int k = m + 1; k < arr.length; k++) {
                pr *= arr[k];
            }

            product[i] = pl * pr;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(product[i] + " ");
        }
    }

}
