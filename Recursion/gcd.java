import java.util.Scanner;

public class gcd {

    static int gcd(int a, int b) {

        if (b == 0) {
            return a;
        }

        return gcd(b, a % b);
        /*
         * Euclid method
         * a = b;
         * b = a % b;
         */
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        int r = gcd(a, b);

        System.out.println(r);
    }

}
