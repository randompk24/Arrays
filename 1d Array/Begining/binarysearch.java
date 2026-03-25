import java.util.Scanner;

public class binarysearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter The Array : ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        
        for (int i = 0; i < arr.length - 1; i++) {
            
            if (arr[i] > arr[i + 1]) {
                System.out.println("Array Not Sorted");
                return;
            }
        }
        
        System.out.println("Enter the Number to be searched: ");
        int num = sc.nextInt();
        
        int low = 0;
        int high = arr.length - 1;

        
        for (; low <= high; ) {
            int mid = (low + high) / 2;

            if (arr[mid] == num) {
                System.out.println("Found at index " + mid);
                return;
            }

            if (arr[mid] > num) {
                high = mid - 1;
            }  else {
                low = mid + 1;
            }
        }

        System.out.println("Not Found");
        
    }

}
