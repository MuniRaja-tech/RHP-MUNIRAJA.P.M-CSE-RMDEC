#include <bits/stdc++.h>
using namespace std;

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int T;
    cin >> T;

    const int MAXV = 100000;

    for (int tc = 1; tc <= T; tc++) {
        int n, q;
        cin >> n >> q;

        vector<int> A(n + 1);

        // mp[v] = current value represented by v
        vector<int> mp(MAXV + 1);

        for (int i = 1; i <= MAXV; i++)
            mp[i] = i;

        for (int i = 1; i <= n; i++) {
            cin >> A[i];
        }

        cout << "Case " << tc << ":\n";

        while (q--) {
            int type;
            cin >> type;

            if (type == 1) {
                int x, y;
                cin >> x >> y;

                for (int i = 1; i <= MAXV; i++) {
                    if (mp[i] == x)
                        mp[i] = y;
                }

            } else {
                int idx;
                cin >> idx;

                cout << mp[A[idx]] << '\n';
            }
        }
    }

    return 0;
}