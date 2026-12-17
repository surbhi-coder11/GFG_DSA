import java.util.*;

class Solution {
    public boolean isTree(int V, int[][] edges) {
        int E = edges.length;

        // A tree with V vertices must have exactly V - 1 edges
        if (E != V - 1) {
            return false;
        }

        // Build adjacency list and reject self-loops immediately
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            if (u == v) {
                return false; // Self-loop forms a cycle
            }
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        // BFS from node 0 to verify there are no cycles and all V nodes are reachable
        boolean[] visited = new boolean[V];
        Queue<Integer> queue = new LinkedList<>();
        visited[0] = true;
        queue.offer(0);
        int visitedCount = 1;

        int[] parent = new int[V];
        Arrays.fill(parent, -1);

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int neighbor : adj.get(curr)) {
                if (neighbor == parent[curr]) {
                    continue;
                }
                if (visited[neighbor]) {
                    return false; // Cycle detected
                }
                visited[neighbor] = true;
                parent[neighbor] = curr;
                visitedCount++;
                queue.offer(neighbor);
            }
        }

        return visitedCount == V;
    }
}