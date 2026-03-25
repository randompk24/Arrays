import java.util.Scanner;

public class power {

    static int power(int n, int p) {

        if (p == 0) {
            return 1;
        }

        return n * power(n, (p - 1));
    }

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int p = sc.nextInt();

        int r = power(n, p);

        System.out.println(r);
    }
    
}
