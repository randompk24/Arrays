import java.util.Scanner;

public class suffix {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array Length : ");
        int n = sc.nextInt();

        int arr[] = new int[n + 1];

        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter a number for Suffix : ");
        int s = sc.nextInt();

        arr[arr.length - 1] = s;

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }

}
