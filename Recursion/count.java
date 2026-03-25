import java.util.Scanner;

public class count {

    static int count(int n) {

        if (n == 0) {
            return 0;
        }

        return 1 + count(n / 10);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int r = count(n);

        if (n == 0) {
            System.out.println(1);
        } else {
            System.out.println(r);
        }

    }

}
