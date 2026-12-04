import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

class Solution {
    public int countSCC(ArrayList<ArrayList<Integer>> adj) {
        int V = adj.size();
        boolean[] visited = new boolean[V];
        Stack<Integer> stack = new Stack<>();

        // Step 1: Fill stack with vertices in order of finishing times
        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                dfs1(i, adj, visited, stack);
            }
        }

        // Step 2: Build the transposed (reversed) graph
        ArrayList<ArrayList<Integer>> revAdj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            revAdj.add(new ArrayList<>());
        }
        for (int u = 0; u < V; u++) {
            for (int v : adj.get(u)) {
                revAdj.get(v).add(u);
            }
        }

        // Step 3: Process vertices in order defined by the stack on the reversed graph
        Arrays.fill(visited, false);
        int sccCount = 0;

        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (!visited[node]) {
                dfs2(node, revAdj, visited);
                sccCount++;
            }
        }

        return sccCount;
    }

    private void dfs1(int u, ArrayList<ArrayList<Integer>> adj, boolean[] visited, Stack<Integer> stack) {
        visited[u] = true;
        for (int v : adj.get(u)) {
            if (!visited[v]) {
                dfs1(v, adj, visited, stack);
            }
        }
        stack.push(u);
    }

    private void dfs2(int u, ArrayList<ArrayList<Integer>> revAdj, boolean[] visited) {
        visited[u] = true;
        for (int v : revAdj.get(u)) {
            if (!visited[v]) {
                dfs2(v, revAdj, visited);
            }
        }
    }
}