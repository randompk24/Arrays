import java.util.Scanner;

public class coloursort {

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

        int i = 0;
        while (countred > 0) {
            arr[i] = 0;
            i++;
            countred--;
        }

        while (countgreen > 0) {
            arr[i] = 1;
            i++;
            countgreen--;
        }

        while (countblue > 0) {
            arr[i] = 2;
            i++;
            countblue--;
        }

        for (int j = 0; j < arr.length; j++) {
            System.out.print(arr[j] + " ");
        }
    }

}
