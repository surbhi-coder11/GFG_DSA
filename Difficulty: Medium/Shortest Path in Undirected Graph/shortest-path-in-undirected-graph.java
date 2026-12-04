import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.PriorityQueue;

class Solution {
    public ArrayList<Integer> shortestPath(int V, int[][] edges, int src, int dest) {
        // Build adjacency list: each entry is [neighbor, weight]
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();
        for (int i = 0; i <= V; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];
            adj.get(u).add(new int[]{v, w});
            adj.get(v).add(new int[]{u, w});
        }

        // Step 1: Run Dijkstra starting from dest to find shortest distance from every node to dest
        long[] dist = new long[V + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        dist[dest] = 0;

        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
        pq.offer(new long[]{0, dest});

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();
            long d = curr[0];
            int u = (int) curr[1];

            if (d > dist[u]) continue;

            for (int[] edge : adj.get(u)) {
                int v = edge[0];
                int w = edge[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new long[]{dist[v], v});
                }
            }
        }

        // If src is unreachable from dest
        ArrayList<Integer> path = new ArrayList<>();
        if (dist[src] == Long.MAX_VALUE) {
            path.add(-1);
            return path;
        }

        // Step 2: Reconstruct lexicographically smallest shortest path from src to dest
        int curr = src;
        path.add(curr);

        while (curr != dest) {
            int bestNext = Integer.MAX_VALUE;
            for (int[] edge : adj.get(curr)) {
                int nxt = edge[0];
                int w = edge[1];
                // Check if nxt lies on a valid shortest path to dest
                if (dist[nxt] != Long.MAX_VALUE && dist[nxt] + w == dist[curr]) {
                    if (nxt < bestNext) {
                        bestNext = nxt;
                    }
                }
            }
            curr = bestNext;
            path.add(curr);
        }

        return path;
    }
}