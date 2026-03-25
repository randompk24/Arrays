import java.util.Scanner;

public class swap {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

            int a = arr[0];
            int b = arr[1];

            int temp = a;
            a = b;
            b = temp;

            System.out.println("Final result : ");
            System.out.print(a + " ");
            System.out.println(b);
        }
    }

}
