import java.util.Scanner;

public class evodc {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr[] = new int[n];
        int odd = 0;
        int even = 0;

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] % 2 == 0) {
                even++;
            } else {
                odd++;
            }

        }

        System.out.println("Total Even Numbers : " + even);
        System.out.println("Total Odd Numbers : " + odd);
    }

}
