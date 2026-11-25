
import java.util.Scanner;

public class NaturalSum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        // Approch 3
        long sum = (n * (n + 1)) / 2;

        // Approch 1:
        // for (int i = 1; i <= n; i++) {
        //     sum += i;
        // }
        
        // Approch 2: 
        // int i = 1;
        // int j = n;
        // while (i <= j) {
        //     if (i < j) {
        //         sum += i + j;
        //     } else {
        //         sum += i;
        //     }
        //     i++;
        //     j--;
        // }
        System.out.println(sum);
        sc.close();
    }
}
