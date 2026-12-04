import java.util.ArrayList;

class Solution {
    // 0 = unvisited, 1 = visiting (on current recursion stack), 2 = visited (done)
    public boolean isCyclic(ArrayList<ArrayList<Integer>> adj) {
        int vCount = adj.size();
        int[] state = new int[vCount];

        for (int i = 0; i < vCount; i++) {
            if (state[i] == 0) {
                if (dfs(i, adj, state)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(int node, ArrayList<ArrayList<Integer>> adj, int[] state) {
        state[node] = 1; // Mark as currently visiting

        for (int neighbor : adj.get(node)) {
            if (state[neighbor] == 1) {
                // Back-edge to an active ancestor on the recursion stack -> cycle found
                return true;
            }
            if (state[neighbor] == 0) {
                if (dfs(neighbor, adj, state)) {
                    return true;
                }
            }
        }

        state[node] = 2; // Finished exploring this node and all its descendants
        return false;
    }
}