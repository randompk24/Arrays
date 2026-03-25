import java.util.Scanner;

public class pivot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array Length : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            int e = i;
            int suml = 0;
            int sumr = 0;

            for (int l = 0; l < e; l++) {
                suml += arr[l];
            }

            for (int r = i + 1; r < arr.length; r++) {
                sumr += arr[r];
            }

            if (suml == sumr) {
                System.out.println(i);
                break;
            }
        }
    }

}
