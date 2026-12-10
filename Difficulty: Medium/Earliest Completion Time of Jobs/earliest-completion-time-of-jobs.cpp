#include <bits/stdc++.h>
using namespace std;

class Solution {
  public:
    vector<int> minTime(int V, vector<vector<int>>& edges) {
        vector<vector<int>> adj(V + 1);
        vector<int> inDegree(V + 1, 0);
        vector<int> completion(V + 1, 1);

        for (const auto& edge : edges) {
            int u = edge[0];
            int v = edge[1];
            adj[u].push_back(v);
            inDegree[v]++;
        }

        queue<int> q;
        for (int i = 1; i <= V; ++i) {
            if (inDegree[i] == 0) {
                q.push(i);
            }
        }

        while (!q.empty()) {
            int u = q.front();
            q.pop();

            for (int v : adj[u]) {
                completion[v] = max(completion[v], completion[u] + 1);
                if (--inDegree[v] == 0) {
                    q.push(v);
                }
            }
        }

        vector<int> ans(V);
        for (int i = 1; i <= V; ++i) {
            ans[i - 1] = completion[i];
        }
        return ans;
    }
};