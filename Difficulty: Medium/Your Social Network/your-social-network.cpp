class Solution {
public:
    vector<vector<int>> socialNetwork(vector<int>& arr) {
        vector<vector<int>> result;
        int n = arr.size() + 1; // Number of users is (size of arr) + 1

        // Process users i from 2 to n
        for (int i = 2; i <= n; ++i) {
            int curr = i;
            int dist = 0;

            // Collect reachable users and their distances along the path
            vector<pair<int, int>> reachable;
            while (curr > 1) {
                int parent = arr[curr - 2]; // Direct friend of user `curr`
                dist++;
                reachable.push_back({parent, dist});
                curr = parent;
            }

            // Sort by target user j in increasing order (1 to i - 1)
            sort(reachable.begin(), reachable.end());

            // Add to the final result
            for (auto& p : reachable) {
                result.push_back({i, p.first, p.second});
            }
        }

        return result;
    }
};