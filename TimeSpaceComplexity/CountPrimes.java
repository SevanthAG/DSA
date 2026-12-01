
import java.util.Scanner;

public class CountPrimes {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();

        int factorCount = 0;
        for (long i = 1; i <= n; i++) {
            int count = 0;
            for (long j = 1; j <= i / j; j++) {
                if (i % j == 0) {
                    long k = i / j;
                    if (j != k) {
                        count += 2;
                    } else {
                        count++;
                    }
                }
            }

            if (count == 2) {
                factorCount++;
            }
        }

        System.out.println(factorCount);
        sc.close();
    }
}
