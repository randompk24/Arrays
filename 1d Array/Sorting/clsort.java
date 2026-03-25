import java.util.Scanner;

public class clsort {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        int countred = 0;
        int countgreen = 0;
        int countblue = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                countred++;
            } else if (arr[i] == 1) {
                countgreen++;
            } else {
                countblue++;
            }
        }

        for (int i = 0; i < arr.length; i++) {
            if (countred != 0) {
                arr[i] = 0;
                countred--;
            } else if (countgreen != 0) {
                arr[i] = 1;
                countgreen--;
            } else if (countblue != 0) {
                arr[i] = 2;
                countblue--;
            }
        }

        for (int j = 0; j < arr.length; j++) {
            System.out.print(arr[j] + " ");
        }
    }

}
