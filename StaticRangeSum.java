
import java.util.*;
public class StaticRangeSum {
  


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int q = sc.nextInt();

        long[] prefix = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            long x = sc.nextLong();
            prefix[i] = prefix[i - 1] + x;
        }

        StringBuilder ans = new StringBuilder();

        while (q-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            long sum = prefix[b] - prefix[a - 1];

            ans.append(sum).append('\n');
        }

        System.out.print(ans);
        sc.close();
    }

    
}
