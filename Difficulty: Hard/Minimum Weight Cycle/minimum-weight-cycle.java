import java.util.*;

class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {
        int V = adj.size();
        int ans = Integer.MAX_VALUE;

        // Try removing every edge (u, v) of weight w and finding shortest path u -> v
        for (int u = 0; u < V; u++) {
            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);

                // Avoid duplicate work on undirected edges (process once per pair)
                if (u > v) continue;

                int dist = shortestPathExcludingEdge(V, adj, u, v, w);
                if (dist != Integer.MAX_VALUE) {
                    ans = Math.min(ans, dist + w);
                }
            }
        }

        return (ans == Integer.MAX_VALUE) ? -1 : ans;
    }

    private int shortestPathExcludingEdge(
            int V,
            ArrayList<ArrayList<ArrayList<Integer>>> adj,
            int src,
            int target,
            int removedWeight) {
        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        // Min-heap storing {distance, node}
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, src});

        boolean skippedOnce = false;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int d = curr[0];
            int u = curr[1];

            if (d > dist[u]) continue;
            if (u == target) return d;

            for (ArrayList<Integer> edge : adj.get(u)) {
                int v = edge.get(0);
                int w = edge.get(1);

                // Skip the single target edge (src <-> target) with matching weight
                if (!skippedOnce &&
                    ((u == src && v == target && w == removedWeight) ||
                     (u == target && v == src && w == removedWeight))) {
                    skippedOnce = true;
                    continue;
                }

                if (d != Integer.MAX_VALUE && d + w < dist[v]) {
                    dist[v] = d + w;
                    pq.offer(new int[]{dist[v], v});
                }
            }
        }

        return dist[target];
    }
}