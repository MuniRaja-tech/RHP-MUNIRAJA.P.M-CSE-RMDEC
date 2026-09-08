import java.util.*;

public class Carrotchopstick {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();

            int arr[] = new int[n];

            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            System.out.println(chop(n, m, arr));
        }

        sc.close();
    }

    public static int chop(int n, int m, int arr[]) {

        int freq[] = new int[m + 1];

        for (int i = 0; i < arr.length; i++) {
            freq[arr[i]]++;
        }

       
        int prefix[] = new int[m + 1];

        for (int i = 1; i <= m; i++) {
            prefix[i] = prefix[i - 1] + freq[i];
        }

        int ans = 0;

        for (int x = 1; x <= m; x++) {

            int count = n - prefix[x - 1];

            
            if (2 * x <= m) {
                count += freq[2 * x];
            }

            ans = Math.max(ans, count);
        }

        return ans;
    }
}