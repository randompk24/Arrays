import java.util.Scanner;

public class linear {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the arry Length : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the number to be searched : ");
        int num = sc.nextInt();

        for (int i = 0; i < arr.length; i++) {
            
            if (arr[i] == num) {
                System.out.println("Found at index : " + i);
                System.out.println("Position : " + (i + 1));
                return;
            }

        }

        System.out.println("Not Found");
    }

}
