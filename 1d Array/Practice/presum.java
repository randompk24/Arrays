import java.util.Scanner;

public class presum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array Length : ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        int presum[] = new int[n];

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            presum[i] = sum;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(presum[i] + " ");
        }

    }

}
