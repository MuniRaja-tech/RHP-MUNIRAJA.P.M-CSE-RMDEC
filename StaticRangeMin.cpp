#include <bits/stdc++.h>
using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int n, q;
    cin >> n >> q;

    vector<int> a(n);
    for (int &x : a) cin >> x;

    // log[i] = floor(log2(i))
    vector<int> lg(n + 1);
    for (int i = 2; i <= n; i++) {
        lg[i] = lg[i / 2] + 1;
    }

    int K = lg[n] + 1;

    // st[k][i] = minimum in range [i, i + 2^k - 1]
    vector<vector<int>> st(K, vector<int>(n));

    st[0] = a;

    for (int k = 1; k < K; k++) {
        int len = 1 << k;
        int half = len >> 1;

        for (int i = 0; i + len <= n; i++) {
            st[k][i] = min(st[k - 1][i],
                           st[k - 1][i + half]);
        }
    }

    while (q--) {
        int l, r;
        cin >> l >> r;

        // Convert to 0-based
        l--;
        r--;

        int len = r - l + 1;
        int k = lg[len];

        cout << min(st[k][l],
                    st[k][r - (1 << k) + 1])
             << '\n';
    }

    return 0;
}