import java.util.*;

public class StaticRangeMin {

    static int[] arr;
    static int[] tree;

    static void build(int node, int start, int end) {

        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        build(2 * node, start, mid);
        build(2 * node + 1, mid + 1, end);

        tree[node] = Math.min(
            tree[2 * node],
            tree[2 * node + 1]
        );
    }

   
    static int find(int node, int start, int end, int a, int b) {

       
        if (b < start || end < a) {
            return Integer.MAX_VALUE;
        }

        
        if (a <= start && end <= b) {
            return tree[node];
        }

        
        int mid = (start + end) / 2;

        int left = find(2 * node,start,mid,a,b);

        int right = find(2 * node + 1,mid + 1,end,a,b);

        return Math.min(left, right);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int q = sc.nextInt();

        arr = new int[n + 1];

        
        for (int i = 1; i <= n; i++) {
            arr[i] = sc.nextInt();
        }

        tree = new int[4 * (n + 1)];

        
        build(1, 1, n);

        while (q-- > 0) {

            int a = sc.nextInt();
            int b = sc.nextInt();

           
            int ans = find(1, 1, n, a, b);

            System.out.println(ans);
        }

        sc.close();
    }
}