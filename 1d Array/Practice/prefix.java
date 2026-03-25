import java.util.Scanner;

public class prefix {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array Length : ");
        int n = sc.nextInt();

        int arr[] = new int[n + 1];

        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter a number to add on prefix : ");
        int p = sc.nextInt();

        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];

        }
        
        arr[0] = p;

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }

}
