
import java.util.Scanner;

public class IntervalSUm {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            long L = sc.nextLong();
            long R = sc.nextLong();

            // sum = count * Average
            long count = (R - L) + 1;

            long sum = count * (L + R) / 2;

            // long sum = 0;
            // while(L <= R){
            //     if(L<R){
            //         sum += L+ R;
            //     } else {
            //         sum += L;
            //     }
            //     L++;
            //     R--;
            // }
            // int sum = 0;
            // while(L <= R){
            //     sum += L;
            //     L++;
            // }
            System.out.println(sum);
        }
        sc.close();
    }
}
