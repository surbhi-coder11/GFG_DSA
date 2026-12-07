import java.util.Arrays;

class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {
        if (src == dst) {
            return 0;
        }

        final int INF = 1_000_000_000;
        int[] cost = new int[V];
        Arrays.fill(cost, INF);
        cost[src] = 0;

        // At most k intermediate nodes => at most k + 1 edges
        for (int step = 0; step <= k; step++) {
            int[] temp = Arrays.copyOf(cost, V);
            boolean updated = false;

            for (int[] edge : edges) {
                int u = edge[0];
                int v = edge[1];
                int w = edge[2];

                if (cost[u] != INF && cost[u] + w < temp[v]) {
                    temp[v] = cost[u] + w;
                    updated = true;
                }
            }

            cost = temp;
            if (!updated) {
                break;
            }
        }

        return cost[dst] == INF ? -1 : cost[dst];
    }
}