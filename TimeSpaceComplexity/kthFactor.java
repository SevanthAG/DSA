
import java.util.Scanner;

public class kthFactor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        long k = sc.nextLong();

        for (long i = 1; i <= n / i; i++) {
            if (n % i == 0) {
                long j = n / i;
                System.out.print(i + " " + j);
            }
        }
    }
}
