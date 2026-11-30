
import java.util.Scanner;

public class CountFactor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();

        long count = 0;
        for (long i = 1; i <= n / i; i++) {
            if (n % i == 0) {
                long j = n / i;
                if (i == j) {
                    count++;
                } else {
                    count += 2;
                }
            }
        }

        System.out.println(count);
        sc.close();
    }
}
