import java.util.Scanner;

public class palindrome {

    static int palin(int n, int rev) {

        if (n == 0) {
            return rev;
        }

        rev = rev * 10 + (n % 10);

        return palin(n / 10, rev);
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int org = n;

        int r = palin(n, 0);

        if (r == org) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
    
}
