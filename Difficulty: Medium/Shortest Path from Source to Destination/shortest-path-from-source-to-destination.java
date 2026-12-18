import java.util.*;

class Solution {
    private static class Pair {
        int vertex;
        long dist;

        Pair(int vertex, long dist) {
            this.vertex = vertex;
            this.dist = dist;
        }
    }

    public ArrayList<Integer> shortestPath(
            ArrayList<ArrayList<ArrayList<Integer>>> adj, int src, int dest) {
        int n = adj.size(); // adj is 0-indexed for vertices 1..n
        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);

        // 1. Reverse Dijkstra from dest
        PriorityQueue<Pair> pq = new PriorityQueue<>(
                (a, b) -> Long.compare(a.dist, b.dist));
        dist[dest] = 0;
        pq.offer(new Pair(dest, 0));

        while (!pq.isEmpty()) {
            Pair curr = pq.poll();
            int u = curr.vertex;

            if (curr.dist > dist[u]) continue;

            for (ArrayList<Integer> edge : adj.get(u - 1)) {
                int v = edge.get(0);
                long w = edge.get(1);
                if (curr.dist + w < dist[v]) {
                    dist[v] = curr.dist + w;
                    pq.offer(new Pair(v, dist[v]));
                }
            }
        }

        // Unreachable
        ArrayList<Integer> path = new ArrayList<>();
        if (dist[src] == Long.MAX_VALUE) {
            path.add(-1);
            return path;
        }

        // 2. Greedy walk from src picking the smallest valid next vertex
        int u = src;
        path.add(u);
        while (u != dest) {
            int nextVertex = Integer.MAX_VALUE;
            for (ArrayList<Integer> edge : adj.get(u - 1)) {
                int v = edge.get(0);
                long w = edge.get(1);
                if (dist[v] != Long.MAX_VALUE && w + dist[v] == dist[u]) {
                    if (v < nextVertex) {
                        nextVertex = v;
                    }
                }
            }
            u = nextVertex;
            path.add(u);
        }

        return path;
    }
}