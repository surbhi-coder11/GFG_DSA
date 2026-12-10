import java.util.*;

class Solution {
    public ArrayList<ArrayList<Integer>> minimumCut(int[][] a, int s, int t) {
        int n = a.length;
        int[][] res = new int[n][n];
        for (int i = 0; i < n; i++) {
            System.arraycopy(a[i], 0, res[i], 0, n);
        }

        int[] parent = new int[n];

        // Edmonds-Karp: augment along shortest residual paths until t is unreachable
        while (bfs(res, s, t, parent)) {
            int bottleneck = Integer.MAX_VALUE;
            for (int v = t; v != s; v = parent[v]) {
                int u = parent[v];
                bottleneck = Math.min(bottleneck, res[u][v]);
            }

            for (int v = t; v != s; v = parent[v]) {
                int u = parent[v];
                res[u][v] -= bottleneck;
                res[v][u] += bottleneck;
            }
        }

        // Partition V into S (reachable from s in final residual graph) and T
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new ArrayDeque<>();
        visited[s] = true;
        q.offer(s);

        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v = 0; v < n; v++) {
                if (!visited[v] && res[u][v] > 0) {
                    visited[v] = true;
                    q.offer(v);
                }
            }
        }

        // Collect original directed edges going from S to T
        ArrayList<ArrayList<Integer>> cutEdges = new ArrayList<>();
        for (int u = 0; u < n; u++) {
            if (!visited[u]) {
                continue;
            }
            for (int v = 0; v < n; v++) {
                if (!visited[v] && a[u][v] > 0) {
                    ArrayList<Integer> edge = new ArrayList<>(2);
                    edge.add(u);
                    edge.add(v);
                    cutEdges.add(edge);
                }
            }
        }

        return cutEdges;
    }

    private boolean bfs(int[][] res, int s, int t, int[] parent) {
        int n = res.length;
        Arrays.fill(parent, -1);
        parent[s] = s;

        Queue<Integer> q = new ArrayDeque<>();
        q.offer(s);

        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v = 0; v < n; v++) {
                if (parent[v] == -1 && res[u][v] > 0) {
                    parent[v] = u;
                    if (v == t) {
                        return true;
                    }
                    q.offer(v);
                }
            }
        }
        return false;
    }
}