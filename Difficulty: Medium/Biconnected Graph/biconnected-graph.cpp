#include <bits/stdc++.h>
using namespace std;

class Solution {
  private:
    bool dfs(int u, int parent, int& timer,
             vector<int>& disc, vector<int>& low,
             const vector<vector<int>>& adj) {
        disc[u] = low[u] = ++timer;
        int children = 0;

        for (int v : adj[u]) {
            if (v == parent) {
                continue;
            }

            if (disc[v] == 0) {
                ++children;
                if (!dfs(v, u, timer, disc, low, adj)) {
                    return false;
                }

                low[u] = min(low[u], low[v]);

                // Non-root articulation point condition
                if (parent != -1 && low[v] >= disc[u]) {
                    return false;
                }
            } else {
                // Back-edge to an already discovered ancestor/descendant
                low[u] = min(low[u], disc[v]);
            }
        }

        // Root articulation point condition
        if (parent == -1 && children > 1) {
            return false;
        }

        return true;
    }

  public:
    bool isBiconnected(vector<vector<int>>& adj) {
        int n = static_cast<int>(adj.size());
        if (n <= 1) {
            return true;
        }
        if (n == 2) {
            return !adj[0].empty() && !adj[1].empty();
        }

        vector<int> disc(n, 0), low(n, 0);
        int timer = 0;

        // If no articulation point is found from 0, check that all vertices were visited
        if (!dfs(0, -1, timer, disc, low, adj)) {
            return false;
        }

        for (int i = 0; i < n; ++i) {
            if (disc[i] == 0) {
                return false;
            }
        }

        return true;
    }
};