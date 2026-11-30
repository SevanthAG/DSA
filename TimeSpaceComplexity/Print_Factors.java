
import java.util.ArrayList;
import java.util.Scanner;

public class Print_Factors {

    public static void main(String[] args) {
        ArrayList<Long> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();

        StringBuilder sb1 = new StringBuilder();
        for (long i = 1; i <= n / i; i++) {
            if (n % i == 0) {
                long j = n / i;
                sb1.append(i).append(" ");
                if (i != j) {
                    list.add(j);
                }
            }
        }
        System.out.print(sb1);
        for (int i = list.size() - 1; i >= 0; i--) {
            System.out.print(list.get(i)+ " ");
        }
    }
}