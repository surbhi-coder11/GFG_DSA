class Solution {
  public:
    int maxEdgesToAdd(int V, vector<vector<int>>& edges) {
        int maxPossibleEdges = (V * (V - 1)) / 2;
        return maxPossibleEdges - (int)edges.size();
    }
};