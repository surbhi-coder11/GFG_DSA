import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> findAncestors(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        ArrayList<ArrayList<Integer>> ancestors = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            ancestors.add(new ArrayList<>());
        }

        // Run DFS from each vertex u (0 to V - 1)
        // Because we iterate in ascending order, ancestors are added sorted
        for (int u = 0; u < V; u++) {
            boolean[] visited = new boolean[V];
            dfs(u, u, adj, ancestors, visited);
        }

        return ancestors;
    }

    private void dfs(int ancestor, int curr, ArrayList<ArrayList<Integer>> adj, 
                     ArrayList<ArrayList<Integer>> ancestors, boolean[] visited) {
        visited[curr] = true;

        for (int neighbor : adj.get(curr)) {
            if (!visited[neighbor]) {
                ancestors.get(neighbor).add(ancestor);
                dfs(ancestor, neighbor, adj, ancestors, visited);
            }
        }
    }
}