import java.util.Scanner;

public class sumdigit {

    static int sumdig(int n) {

        if (n == 0) {
            return 0;
        }

        return (n % 10) + sumdig(n / 10);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int r = sumdig(n);

        System.out.println(r);
    }

}
