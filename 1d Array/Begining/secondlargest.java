import java.util.Scanner;

public class secondlargest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Array Length : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter the array: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int max = arr[0];
        int second = arr[0];

        for (int i = 1; i < arr.length; i++) {

            if (arr[i] > max) {

                second = max;
                max = arr[i];

            } else if (arr[i] > second && arr[i] != max) {
                second = arr[i];
            }

        }

        System.out.println("Second Largest Number is : " + second);
    }

}
