import java.util.Scanner;

public class MonoCarpProjects {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            long x = sc.nextLong();
            long y = sc.nextLong();
            long k = sc.nextLong();

            long count = 0;
            long ans = 0;
            long rem = 0;

            for (long i = 1; i <= k; i++) {

                rem = (y + count) % (x + count);

                if (rem == y - x) {
                    ans += (k - count) * (y - x);
                    break;
                }

                ans += rem;
                count++;
            }

            System.out.println(ans);
        }

        sc.close();
    }
}