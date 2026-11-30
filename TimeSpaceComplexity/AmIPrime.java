
import java.util.Scanner;

public class AmIPrime {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();

        int count = 0;
        for (long i = 1; i <= n / i; i++) {
            if (n % i == 0) {
                long j = n / i;
                if (i != j) {
                    count += 2;
                } else {
                    count++;
                }
            }
        }

        if (count == 2) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
