#include <bits/stdc++.h>
using namespace std;

class Solution {
  private:
    bool canActivateAll(int u, int parent, long long signal,
                        const vector<vector<int>>& adj,
                        const vector<int>& cap) {
        long long need = cap[u - 1];
        if (signal < need) {
            return false;
        }

        long long remaining = signal - need;
        int children = 0;
        for (int v : adj[u]) {
            if (v != parent) {
                ++children;
            }
        }

        if (children == 0) {
            return true;
        }

        long long share = remaining / children;
        for (int v : adj[u]) {
            if (v != parent) {
                if (!canActivateAll(v, u, share, adj, cap)) {
                    return false;
                }
            }
        }

        return true;
    }

  public:
    int minimumAmount(int n, int s, vector<int>& cap, vector<vector<int>>& edges) {
        if (n == 0) {
            return 0;
        }

        vector<vector<int>> adj(n + 1);
        for (const auto& e : edges) {
            adj[e[0]].push_back(e[1]);
            adj[e[1]].push_back(e[0]);
        }

        long long totalCap = 0;
        for (int c : cap) {
            totalCap += c;
        }

        long long low = cap[s - 1];
        long long high = max<long long>(low, totalCap * (1LL << min(n, 38)));
        long long ans = -1;

        while (low <= high) {
            long long mid = low + (high - low) / 2;
            if (canActivateAll(s, -1, mid, adj, cap)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        if (ans < 0 || ans > INT_MAX) {
            return -1;
        }
        return static_cast<int>(ans);
    }
};