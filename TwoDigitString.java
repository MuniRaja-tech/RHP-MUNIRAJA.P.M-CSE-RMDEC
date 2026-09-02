import java.io.*;


public class TwoDigitString{

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());

        while (t-- > 0) {
            String a = br.readLine().trim();
            String b = br.readLine().trim();

            int n = a.length();
            int m = b.length();

            // Prefix sums modulo 10
            int[] pa = new int[n + 1];
            int[] pb = new int[m + 1];

            for (int i = 0; i < n; i++) {
                pa[i + 1] = (pa[i] + (a.charAt(i) - '0')) % 10;
            }

            for (int i = 0; i < m; i++) {
                pb[i + 1] = (pb[i] + (b.charAt(i) - '0')) % 10;
            }

            // Total sums must be equal modulo 10
            if (pa[n] != pb[m]) {
                System.out.println(-1);
                continue;
            }

            /*
             * dp[i][j] = maximum number of equal blocks
             * using first i characters of a and first j characters of b.
             */
            int[][] dp = new int[n + 1][m + 1];

            for (int i = 0; i <= n; i++) {
                for (int j = 0; j <= m; j++) {

                    // Skip a character from a
                    if (i < n) {
                        dp[i + 1][j] = Math.max(
                            dp[i + 1][j],
                            dp[i][j]
                        );
                    }

                    // Skip a character from b
                    if (j < m) {
                        dp[i][j + 1] = Math.max(
                            dp[i][j + 1],
                            dp[i][j]
                        );
                    }

                    // Make a new equal block
                    if (i < n && j < m && pa[i] == pb[j]) {
                        dp[i + 1][j + 1] = Math.max(
                            dp[i + 1][j + 1],
                            dp[i][j] + 1
                        );
                    }
                }
            }

            // The initial (0,0) match is counted, so subtract 1
            System.out.println(dp[n][m] - 1);
            
    }
}
}