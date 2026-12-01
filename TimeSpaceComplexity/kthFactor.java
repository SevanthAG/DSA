
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class kthFactor {

    public static void main(String[] args) {
        ArrayList<Long> list1 = new ArrayList<>();
        ArrayList<Long> list2 = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        long k = sc.nextLong();

        for (long i = 1; i <= n / i; i++) {
            if (n % i == 0) {
                long j = n / i;
                list1.add(i);
                if (i != j) {
                    list2.add(j);
                }
            }
        }
        list1.addAll(list2);
        Collections.sort(list1);
        System.out.println(list1);
    }
}
